package com.interviewlab.backend.repository;

import com.interviewlab.backend.document.OrderDocument;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<OrderDocument, String> {
    List<OrderDocument> findByUserId(String userId);
}
