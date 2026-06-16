package ru.study.msdemo.educationservice.config;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "external-app")
@Getter
@Setter
public class ExternalServicesConfig {

    @URL
    private String accounting;

    @URL
    private String resources;

}
