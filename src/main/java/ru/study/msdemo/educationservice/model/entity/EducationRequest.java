package ru.study.msdemo.educationservice.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "education_request")
public class EducationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String surname;

    @Column(name = "period_from", nullable = false)
    private LocalDate periodFrom;

    @Column(name = "period_to", nullable = false)
    private LocalDate periodTo;

    @Column(name = "cv_uuid", nullable = false)
    private UUID cvUuid;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal budget;

    @Column(nullable = false, length = 200)
    private String school;

    @Column(nullable = false, length = 200)
    private String courseName;

    @Column(nullable = false, length = 500)
    private String description;

    @Column(name = "certificate_url", nullable = false, length = 200)
    private String certificateUrl;

    @Column(nullable = false, length = 20)
    private String status;

}
