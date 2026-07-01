package ru.study.msdemo.educationservice.annotation;

import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.autoconfigure.context.PropertyPlaceholderAutoConfiguration;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import ru.study.msdemo.educationservice.config.TestConfig;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@ContextConfiguration(
        classes = {
                TestConfig.class,
                PropertyPlaceholderAutoConfiguration.class
        },
        initializers = {ConfigDataApplicationContextInitializer.class})
@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
public @interface RemoteClientTest {}