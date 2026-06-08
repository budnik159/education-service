package ru.study.msdemo.educationservice.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record EducationRequestDTO(

        @NotBlank(message = "name не может быть пустым")
        @Size(max = 100, message = "name не может быть длиннее 100 символов")
        String name,

        @NotBlank(message = "surname не может быть пустым")
        @Size(max = 100, message = "surname не может быть длиннее 100 символов")
        String surname,

        @NotNull(message = "periodFrom не может быть null")
        LocalDate periodFrom,

        @NotNull(message = "periodFrom не может быть null")
        LocalDate periodTo,

        @NotNull(message = "cvUuid не может быть null")
        UUID cvUuid,

        @PositiveOrZero(message = "budget должен быть положительным числом или нулем")
        BigDecimal budget,

        @NotBlank(message = "school не может быть пустым")
        String school,

        @NotBlank(message = "courseName не может быть пустым")
        String courseName,

        String description,

        @Pattern(regexp = "^(http|https)://.*$")
        String certificateUrl
) {

}
