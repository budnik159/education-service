package ru.study.msdemo.educationservice.service.impl;

import org.springframework.stereotype.Service;
import ru.study.msdemo.educationservice.mapper.EducationMapper;
import ru.study.msdemo.educationservice.model.dto.AllocationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.AllocationResponseDTO;
import ru.study.msdemo.educationservice.model.dto.EducationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.EducationResponseDTO;
import ru.study.msdemo.educationservice.model.entity.EducationRequest;
import ru.study.msdemo.educationservice.repository.EducationRepository;
import ru.study.msdemo.educationservice.service.AccountingService;
import ru.study.msdemo.educationservice.service.EducationService;

@Service
public class EducationServiceImpl implements EducationService {

    private final EducationRepository educationRepository;
    private final EducationMapper educationMapper;
    private final AccountingService accountingService;

    public EducationServiceImpl(EducationRepository educationRepository,
                                EducationMapper educationMapper,
                                AccountingService accountingService) {
        this.educationRepository = educationRepository;
        this.educationMapper = educationMapper;
        this.accountingService = accountingService;
    }

    @Override
    public EducationResponseDTO createEducationRequest(EducationRequestDTO educationRequestDTO) {

        EducationRequest educationRequest = educationMapper.toEducationRequest(educationRequestDTO);
        educationRepository.save(educationRequest);

        return null;
    }


    private AllocationResponseDTO allocateBudget(EducationRequestDTO educationRequestDTO) {

        accountingService.allocateBudget(allocationRequestDTO);

        return null;
    }
}
