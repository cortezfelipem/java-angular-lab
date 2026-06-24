package com.interviewlab.backend.document;

import java.math.BigDecimal;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Este objeto e salvo na collection "products" do MongoDB.
// Ele nao e DTO: DTO fica em dto/ e controla o que entra/sai pela API.
@Document(collection = "products")
public class ProductDocument {
    @Id
    private String id;
    private String name;
    private BigDecimal price;
    private int stock;

    public ProductDocument() {
    }

    public ProductDocument(String name, BigDecimal price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void decreaseStock(int quantity) {
        this.stock -= quantity;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
