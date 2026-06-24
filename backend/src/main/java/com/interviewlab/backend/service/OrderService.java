package com.interviewlab.backend.service;

import com.interviewlab.backend.document.OrderDocument;
import com.interviewlab.backend.document.ProductDocument;
import com.interviewlab.backend.domain.OrderItem;
import com.interviewlab.backend.dto.CreateOrderRequest;
import com.interviewlab.backend.dto.OrderItemRequest;
import com.interviewlab.backend.dto.OrderResponse;
import com.interviewlab.backend.exception.BusinessException;
import com.interviewlab.backend.exception.ResourceNotFoundException;
import com.interviewlab.backend.kafka.OrderCreatedEvent;
import com.interviewlab.backend.kafka.OrderEventProducer;
import com.interviewlab.backend.patterns.PaymentStrategyFactory;
import com.interviewlab.backend.repository.OrderRepository;
import com.interviewlab.backend.repository.UserRepository;
import java.time.Instant;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductService productService;
    private final OrderEventProducer producer;
    private final PaymentStrategyFactory paymentStrategyFactory;

    public OrderService(
            OrderRepository orderRepository,
            UserRepository userRepository,
            ProductService productService,
            OrderEventProducer producer,
            PaymentStrategyFactory paymentStrategyFactory
    ) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productService = productService;
        this.producer = producer;
        this.paymentStrategyFactory = paymentStrategyFactory;
    }

    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream().map(this::toResponse).toList();
    }

    public OrderResponse findById(String id) {
        return orderRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
    }

    public OrderResponse create(CreateOrderRequest request) {
        if (!userRepository.existsById(request.userId())) {
            throw new ResourceNotFoundException("User not found: " + request.userId());
        }

        // 1) Monta itens a partir dos produtos existentes e ja baixa o estoque.
        List<OrderItem> items = request.items().stream().map(this::toOrderItem).toList();

        // 2) Persiste o pedido no MongoDB.
        OrderDocument saved = orderRepository.save(new OrderDocument(request.userId(), items, request.paymentMethod()));

        // 3) Factory escolhe a Strategy de pagamento pelo enum recebido na request.
        // Aqui e uma simulacao didatica; em sistemas reais haveria gateway, autorizacao e estados.
        String paymentResult = paymentStrategyFactory.create(saved.getPaymentMethod()).pay(saved.getTotal());
        log.info("Pagamento simulado para pedido {}: {}", saved.getId(), paymentResult);

        // 4) Publica evento no Kafka para outras partes do sistema reagirem sem acoplar no pedido.
        producer.publish(new OrderCreatedEvent(saved.getId(), saved.getUserId(), saved.getTotal(), Instant.now()));
        return toResponse(saved);
    }

    public void delete(String id) {
        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Order not found: " + id);
        }
        orderRepository.deleteById(id);
    }

    private OrderItem toOrderItem(OrderItemRequest itemRequest) {
        ProductDocument product = productService.findDocumentById(itemRequest.productId());
        if (product.getStock() < itemRequest.quantity()) {
            throw new BusinessException("Insufficient stock for product: " + product.getName());
        }
        product.decreaseStock(itemRequest.quantity());
        productService.save(product);
        return new OrderItem(product.getId(), product.getName(), itemRequest.quantity(), product.getPrice());
    }

    private OrderResponse toResponse(OrderDocument order) {
        return new OrderResponse(
                order.getId(),
                order.getUserId(),
                order.getItems(),
                order.getTotal(),
                order.getPaymentMethod(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }
}
