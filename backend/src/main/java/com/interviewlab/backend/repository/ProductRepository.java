package com.interviewlab.backend.repository;

import com.interviewlab.backend.document.ProductDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<ProductDocument, String> {
}
