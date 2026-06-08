package ru.study.msdemo.educationservice.service;

import ru.study.msdemo.educationservice.model.dto.AllocationResponseDTO;
import ru.study.msdemo.educationservice.model.dto.EducationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.EducationResponseDTO;
import ru.study.msdemo.educationservice.model.dto.AllocationRequestDTO;

public interface EducationService {

    EducationResponseDTO createEducationRequest(EducationRequestDTO educationRequestDTO);

}
