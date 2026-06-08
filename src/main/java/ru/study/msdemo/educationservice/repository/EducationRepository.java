package ru.study.msdemo.educationservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.study.msdemo.educationservice.model.entity.EducationRequest;

public interface EducationRepository extends JpaRepository<EducationRequest, Long> {
}
