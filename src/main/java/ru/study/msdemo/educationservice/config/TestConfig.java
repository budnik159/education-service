package ru.study.msdemo.educationservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestTemplate;
import ru.study.msdemo.educationservice.service.AccountingService;
import ru.study.msdemo.educationservice.service.impl.AccountingServiceImpl;

@Configuration
public class TestConfig {

    @Bean
    @Primary  // ← этот бин будет использоваться вместо @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public ExternalServicesConfig externalServicesConfig() {
        return new ExternalServicesConfig();
    }

    @Bean
    public AccountingService accountingService(RestTemplate restTemplate, ExternalServicesConfig config) {
        return new AccountingServiceImpl(restTemplate, config);
    }

}