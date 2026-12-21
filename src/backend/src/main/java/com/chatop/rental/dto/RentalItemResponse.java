package com.chatop.rental.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.chatop.rental.entity.Rental;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public record RentalItemResponse(
        Integer id,
        String name,
        BigDecimal surface,
        BigDecimal price,
        String picture,
        String description,
        @JsonProperty("owner_id")
        Integer ownerId,
        @JsonProperty("created_at")
        @JsonFormat(pattern = "yyyy/MM/dd")
        LocalDateTime createdAt,
        @JsonProperty("updated_at")
        @JsonFormat(pattern = "yyyy/MM/dd")
        LocalDateTime updatedAt
        ) {

    public static RentalItemResponse from(Rental rental) {
        return new RentalItemResponse(
                rental.getId(),
                rental.getName(),
                rental.getSurface(),
                rental.getPrice(),
                rental.getPicture(),
                rental.getDescription(),
                rental.getOwner().getId(),
                rental.getCreatedAt(),
                rental.getUpdatedAt()
        );
    }
}
