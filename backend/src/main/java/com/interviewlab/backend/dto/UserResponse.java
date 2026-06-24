package com.interviewlab.backend.dto;

import com.interviewlab.backend.domain.UserRole;

public record UserResponse(String id, String name, String email, UserRole role) {
}
