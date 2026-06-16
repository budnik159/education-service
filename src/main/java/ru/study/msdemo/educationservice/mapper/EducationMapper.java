package ru.study.msdemo.educationservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import ru.study.msdemo.educationservice.model.dto.AllocationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.EducationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.EducationResponseDTO;
import ru.study.msdemo.educationservice.model.dto.ResourcesRequestDTO;
import ru.study.msdemo.educationservice.model.entity.EducationRequest;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EducationMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "CREATED")
    EducationRequest toEducationRequest(EducationRequestDTO educationRequestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "CREATED")
    EducationResponseDTO toEducationResponseDTO(EducationRequest educationRequest);

    @Mapping(target = "requestId", source = "id")
    @Mapping(target = "type", constant = "education")
    AllocationRequestDTO toAllocationRequestDTO(EducationRequest educationRequest);


    @Mapping(target = "requestId", source = "id")
    @Mapping(target = "type", constant = "education")
    ResourcesRequestDTO toResourcesRequestDTO(EducationRequest educationRequest);

}
