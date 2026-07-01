package ru.study.msdemo.educationservice.client;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import ru.study.msdemo.educationservice.annotation.RemoteClientTest;
import ru.study.msdemo.educationservice.config.ExternalServicesConfig;
import ru.study.msdemo.educationservice.model.dto.AllocationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.AllocationResponseDTO;
import ru.study.msdemo.educationservice.service.AccountingService;

import java.math.BigDecimal;

import static au.com.dius.pact.consumer.dsl.LambdaDsl.newJsonBody;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@RemoteClientTest
@PactTestFor(providerName = "msdemo.accounting-service")
@ExtendWith(PactConsumerTestExt.class)
public class AccountingClientPactTest {

    public static final String CONSUMER_NAME = "msdemo.education.service";

    @Autowired
    private AccountingService accountingService;

    @Autowired
    private ExternalServicesConfig externalServicesConfig;

    @BeforeEach
    void setup(@NonNull MockServer mockServer) {
        externalServicesConfig.setAccounting(mockServer.getUrl() + "/api/v1/accounting/allocation");
    }

    @Pact(consumer = CONSUMER_NAME)
    public V4Pact allocateBudgetSuccess(@NonNull PactDslWithProvider builder) {
        return builder.given("Provider is ready to allocate budget")
                .uponReceiving("A valid request to allocate budget")
                .path("/api/v1/accounting/allocation")
                .method(HttpMethod.POST.name())
                .headers("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(newJsonBody((body) -> body
                        .numberType("requestId", 1)
                        .stringType("type", "education")
                        .numberType("budget", new BigDecimal(1000)))
                        .build())
                .willRespondWith()
                .status(HttpStatus.CREATED.value())
                .body(newJsonBody((body) -> body
                        .numberType("id", 1)
                        .numberType("requestId", 1)
                        .booleanType("allocated", true))
                        .build())
                .toPact(V4Pact.class);
    }

    @Pact(consumer = CONSUMER_NAME)
    public V4Pact allocateBudgetFailed(@NonNull PactDslWithProvider builder) {
        return builder.given("Provider is not ready to allocate budget")
                .uponReceiving("A valid request to allocate budget")
                .path("/api/v1/accounting/allocation")
                .method(HttpMethod.POST.name())
                .headers("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(newJsonBody((body) -> body
                        .numberType("requestId", 1)
                        .stringType("type", "education")
                        .numberType("budget", new BigDecimal(1000)))
                        .build())
                .willRespondWith()
                .status(HttpStatus.CREATED.value())
                .body(newJsonBody((body) -> body
                        .numberType("id", 1)
                        .numberType("requestId", 1)
                        .booleanType("allocated", false))
                        .build())
                .toPact(V4Pact.class);
    }

    @Test
    @PactTestFor(pactMethod = "allocateBudgetSuccess")
    void shouldAllocateBudgetSuccessfully() {

        // Given
        AllocationRequestDTO request = new AllocationRequestDTO(1L, "education", new BigDecimal(1000));

        // When
        AllocationResponseDTO actualResponse = accountingService.allocateBudget(request);

        // Then
        AllocationResponseDTO expectedResponse = new AllocationResponseDTO(1L, 1L, true);

        assertThat(actualResponse).isEqualTo(expectedResponse);
    }

    @Test
    @PactTestFor(pactMethod = "allocateBudgetFailed")
    void shouldAllocateBudgetFailed() {

        // Given
        AllocationRequestDTO request = new AllocationRequestDTO(1L, "education", new BigDecimal(1000000));

        // When
        AllocationResponseDTO actualResponse = accountingService.allocateBudget(request);

        // Then
        AllocationResponseDTO expectedResponse = new AllocationResponseDTO(1L, 1L, false);

        assertThat(actualResponse).isEqualTo(expectedResponse);
    }

}

