package ru.study.msdemo.educationservice.service;

import ru.study.msdemo.educationservice.model.dto.EducationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.EducationResponseDTO;

public interface EducationService {

    EducationResponseDTO createEducationRequest(EducationRequestDTO request);

}
