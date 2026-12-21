package com.chatop.rental.dto;

import java.math.BigDecimal;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RentalCreateRequest(
        @NotBlank
        @Size(max = 255)
        String name,
        @NotNull
        @DecimalMin(value = "0.0", inclusive = false)
        BigDecimal surface,
        @NotNull
        @DecimalMin(value = "0.0", inclusive = false)
        BigDecimal price,
        @NotNull
        MultipartFile picture,
        @NotBlank
        @Size(max = 2000)
        String description
        ) {

}
