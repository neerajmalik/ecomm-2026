package com.nm.ecomm.backend.dtos;

import java.time.LocalDateTime;

public record UserResponse(
                Long id,
                String name,
                String email,
                LocalDateTime joinedAt) {
}
