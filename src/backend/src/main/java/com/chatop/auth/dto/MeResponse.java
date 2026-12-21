package com.chatop.auth.dto;

import java.time.LocalDateTime;

import com.chatop.user.entity.User;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public record MeResponse(
        Integer id,
        String name,
        String email,
        @JsonProperty("created_at")
        @JsonFormat(pattern = "yyyy/MM/dd")
        LocalDateTime createdAt,
        @JsonProperty("updated_at")
        @JsonFormat(pattern = "yyyy/MM/dd")
        LocalDateTime updatedAt
        ) {

    public static MeResponse from(User user) {
        return new MeResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
