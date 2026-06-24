package com.interviewlab.backend.service;

import com.interviewlab.backend.document.UserDocument;
import com.interviewlab.backend.dto.CreateUserRequest;
import com.interviewlab.backend.dto.UserResponse;
import com.interviewlab.backend.exception.BusinessException;
import com.interviewlab.backend.exception.ResourceNotFoundException;
import com.interviewlab.backend.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repository;

    // Dependency Injection: o Spring entrega a dependencia pelo construtor.
    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<UserResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public UserResponse findById(String id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    public UserResponse create(CreateUserRequest request) {
        repository.findByEmail(request.email()).ifPresent(user -> {
            throw new BusinessException("Email already registered: " + request.email());
        });
        return toResponse(repository.save(new UserDocument(request.name(), request.email(), request.role())));
    }

    public UserResponse update(String id, CreateUserRequest request) {
        UserDocument user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        user.setName(request.name());
        user.setEmail(request.email());
        user.setRole(request.role());
        return toResponse(repository.save(user));
    }

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("User not found: " + id);
        }
        repository.deleteById(id);
    }

    private UserResponse toResponse(UserDocument user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }
}
