package ru.study.msdemo.educationservice.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.study.msdemo.educationservice.config.ExternalServicesConfig;
import ru.study.msdemo.educationservice.model.dto.ResourcesRequestDTO;
import ru.study.msdemo.educationservice.model.dto.ResourcesResponseDTO;
import ru.study.msdemo.educationservice.service.ResourcesService;

@Service
public class ResourcesServiceImpl implements ResourcesService {

    private final RestTemplate client;
    private final ExternalServicesConfig externalServicesConfig;

    public ResourcesServiceImpl(RestTemplate client, ExternalServicesConfig externalServicesConfig) {
        this.client = client;
        this.externalServicesConfig = externalServicesConfig;
    }

    @Override
    public ResourcesResponseDTO checkResouces(ResourcesRequestDTO request) {
        var resourceserviceUrl = externalServicesConfig.getResources();

        return client.postForObject(resourceserviceUrl, request, ResourcesResponseDTO.class);
    }

}
