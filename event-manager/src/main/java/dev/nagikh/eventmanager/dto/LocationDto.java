package dev.nagikh.eventmanager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LocationDto(
        @NotBlank
        String name,
        @NotBlank
        String address,
        @Min(5)
        @NotNull
        Integer capacity,
        String description
) {
}