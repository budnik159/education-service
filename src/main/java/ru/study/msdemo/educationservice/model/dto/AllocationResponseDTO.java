package ru.study.msdemo.educationservice.model.dto;

public record AllocationResponseDTO(

        Long id,

        Long requestId,

        Boolean allocated
) {
}
