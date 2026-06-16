package ru.study.msdemo.educationservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.study.msdemo.educationservice.model.dto.EducationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.EducationResponseDTO;
import ru.study.msdemo.educationservice.service.EducationService;

@RestController
@RequestMapping("/api/v1/education")
public class EducationController {

    private final EducationService educationService;

    @Autowired
    public EducationController(EducationService educationService) {
        this.educationService = educationService;
    }

    @Operation(summary = "Создание запроса на обучение")
    @PostMapping("/request")
    public ResponseEntity<EducationResponseDTO> createEducationRequest(@RequestBody EducationRequestDTO educationRequestDTO) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(educationService.createEducationRequest(educationRequestDTO));
    }

}
