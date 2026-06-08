package ru.study.msdemo.educationservice.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import ru.study.msdemo.educationservice.enums.Status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record EducationResponseDTO(

        Long id,

        @NotNull(message = "cvUuid не может быть null")
        UUID cvUuid,

        @NotNull(message = "periodFrom не может быть null")
        LocalDate periodFrom,

        @NotNull(message = "periodTo не может быть null")
        LocalDate periodTo,

        @PositiveOrZero(message = "budget должен быть положительным числом или нулем")
        BigDecimal budget,

        @NotBlank(message = "school не может быть пустым")
        String school,

        @NotBlank(message = "courseName не может быть пустым")
        String courseName,

        String description,

        @Pattern(regexp = "^(http|https)://.*$",
                message = "certificateUrl должен быть валидным HTTP/HTTPS URL")
        String certificateUrl,

        @NotBlank(message = "status не может быть пустым")
        @Pattern(regexp = "^(APPROVED|REJECTED|PENDING)$",
                message = "status должен быть APPROVED, REJECTED или PENDING")
        Status status
) {

}
