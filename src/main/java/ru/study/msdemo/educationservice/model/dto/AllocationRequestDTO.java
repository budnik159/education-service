package ru.study.msdemo.educationservice.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;

import java.math.BigDecimal;

public record AllocationRequestDTO(

    @NotNull(message = "requestId не может быть null")
    Long requestId,

    @NotBlank(message = "type не может быть пустым")
    String type,

    @PositiveOrZero(message = "budget должен быть положительным числом или нулем")
    BigDecimal budget
)
{ }
