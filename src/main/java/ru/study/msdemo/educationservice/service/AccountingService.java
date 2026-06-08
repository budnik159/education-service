package ru.study.msdemo.educationservice.service;

import ru.study.msdemo.educationservice.model.dto.AllocationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.AllocationResponseDTO;

public interface AccountingService {

    AllocationResponseDTO allocateBudget(AllocationRequestDTO allocationRequestDTO);

}
