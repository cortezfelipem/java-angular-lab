package com.interviewlab.backend.service;

import com.interviewlab.backend.document.ProductDocument;
import com.interviewlab.backend.dto.CreateProductRequest;
import com.interviewlab.backend.dto.ProductResponse;
import com.interviewlab.backend.exception.ResourceNotFoundException;
import com.interviewlab.backend.repository.ProductRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<ProductResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public ProductDocument findDocumentById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
    }

    public ProductResponse findById(String id) {
        return toResponse(findDocumentById(id));
    }

    public ProductResponse create(CreateProductRequest request) {
        return toResponse(repository.save(new ProductDocument(request.name(), request.price(), request.stock())));
    }

    public ProductResponse update(String id, CreateProductRequest request) {
        ProductDocument product = findDocumentById(id);
        product.setName(request.name());
        product.setPrice(request.price());
        product.setStock(request.stock());
        return toResponse(repository.save(product));
    }

    public void save(ProductDocument product) {
        repository.save(product);
    }

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found: " + id);
        }
        repository.deleteById(id);
    }

    private ProductResponse toResponse(ProductDocument product) {
        return new ProductResponse(product.getId(), product.getName(), product.getPrice(), product.getStock());
    }
}
