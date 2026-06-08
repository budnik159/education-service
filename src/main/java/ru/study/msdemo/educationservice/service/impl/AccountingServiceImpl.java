package ru.study.msdemo.educationservice.service.impl;

import org.springframework.stereotype.Service;
import ru.study.msdemo.educationservice.model.dto.AllocationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.AllocationResponseDTO;
import ru.study.msdemo.educationservice.service.AccountingService;

@Service
public class AccountingServiceImpl implements AccountingService {

    @Override
    public AllocationResponseDTO allocateBudget(AllocationRequestDTO allocationRequestDTO) {
        return null;
    }

}
