package com.interviewlab.backend.document;

import com.interviewlab.backend.domain.OrderItem;
import com.interviewlab.backend.domain.OrderStatus;
import com.interviewlab.backend.domain.PaymentMethod;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Pedido persistido no MongoDB. Repare que "items" fica embutido no proprio documento,
// uma modelagem comum em Mongo quando os itens pertencem ao pedido.
// Para acompanhar o fluxo completo: OrderController -> OrderService -> OrderRepository -> Kafka.
@Document(collection = "orders")
public class OrderDocument {
    @Id
    private String id;
    private String userId;
    private List<OrderItem> items = new ArrayList<>();
    private BigDecimal total;
    private PaymentMethod paymentMethod;
    private OrderStatus status;
    private Instant createdAt;

    public OrderDocument() {
    }

    public OrderDocument(String userId, List<OrderItem> items, PaymentMethod paymentMethod) {
        this.userId = userId;
        this.items = items;
        this.paymentMethod = paymentMethod;
        this.status = OrderStatus.CREATED;
        this.createdAt = Instant.now();
        this.total = items.stream()
                .map(OrderItem::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
