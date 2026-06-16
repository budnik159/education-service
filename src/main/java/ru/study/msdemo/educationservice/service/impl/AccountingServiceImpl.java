package ru.study.msdemo.educationservice.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.study.msdemo.educationservice.config.ExternalServicesConfig;
import ru.study.msdemo.educationservice.model.dto.AllocationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.AllocationResponseDTO;
import ru.study.msdemo.educationservice.service.AccountingService;

@Service
public class AccountingServiceImpl implements AccountingService {

    private final RestTemplate client;
    private final ExternalServicesConfig externalServicesConfig;

    public AccountingServiceImpl(RestTemplate client, ExternalServicesConfig externalServicesConfig) {
        this.client = client;
        this.externalServicesConfig = externalServicesConfig;
    }

    @Override
    public AllocationResponseDTO allocateBudget(AllocationRequestDTO allocationRequestDTO) {
        var accountingServiceUrl = externalServicesConfig.getAccounting();

        return client.postForObject(accountingServiceUrl, allocationRequestDTO, AllocationResponseDTO.class);
    }

}
