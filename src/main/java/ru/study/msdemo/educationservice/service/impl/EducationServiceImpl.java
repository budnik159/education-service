package ru.study.msdemo.educationservice.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.study.msdemo.educationservice.enums.Status;
import ru.study.msdemo.educationservice.mapper.EducationMapper;
import ru.study.msdemo.educationservice.model.dto.AllocationResponseDTO;
import ru.study.msdemo.educationservice.model.dto.EducationRequestDTO;
import ru.study.msdemo.educationservice.model.dto.EducationResponseDTO;
import ru.study.msdemo.educationservice.model.dto.ResourcesResponseDTO;
import ru.study.msdemo.educationservice.model.entity.EducationRequest;
import ru.study.msdemo.educationservice.repository.EducationRepository;
import ru.study.msdemo.educationservice.service.AccountingService;
import ru.study.msdemo.educationservice.service.EducationService;
import ru.study.msdemo.educationservice.service.ResourcesService;

@Slf4j
@Service
public class EducationServiceImpl implements EducationService {

    private final EducationRepository educationRepository;
    private final EducationMapper educationMapper;
    private final AccountingService accountingService;
    private final ResourcesService resourcesService;

    public EducationServiceImpl(EducationRepository educationRepository,
                                EducationMapper educationMapper,
                                AccountingService accountingService,
                                ResourcesService resourcesService) {
        this.educationRepository = educationRepository;
        this.educationMapper = educationMapper;
        this.accountingService = accountingService;
        this.resourcesService = resourcesService;
    }


    @Override
    public EducationResponseDTO createEducationRequest(EducationRequestDTO educationRequestDTO) {

        EducationRequest educationRequest = educationMapper.toEducationRequest(educationRequestDTO);
        educationRepository.save(educationRequest);

        log.info("Отправлен запрос на выделение бюджета, для заявки c id: {}", educationRequest.getId());
        AllocationResponseDTO allocationResponseDTO = null;
        try {
            allocationResponseDTO = allocateBudget(educationRequest);
        } catch (Exception e) {
            log.info("При выделения бюджета, произошла ошибка, для заявки c id: {}." +
                    " Статус заявки в БД изменен на {}", educationRequest.getId(), Status.BUDGET_FAILED.name());
            educationRequest.setStatus(Status.BUDGET_FAILED.name());
            educationRepository.save(educationRequest);

            return educationMapper.toEducationResponseDTO(educationRequest);
        }

        if (allocationResponseDTO.allocated()) {
            log.info("Бюджет выделен, для заявки c id: {}. Отправлена заявка на проверку доступности сотрудника c {}, по {} ",
                    educationRequest.getId(),
                    educationRequest.getPeriodFrom(),
                    educationRequest.getPeriodTo());

            ResourcesResponseDTO resourcesResponseDTO = null;
            try {
                resourcesResponseDTO = checkResources(educationRequest);
            } catch (Exception e) {
                log.info("При проверке времени сотрудника, произошла ошибка, для заявки c id: {}." +
                        " Статус заявки в БД изменен на {}", educationRequest.getId(), Status.RESOURCES_FAILED.name());
                educationRequest.setStatus(Status.RESOURCES_FAILED.name());
                educationRepository.save(educationRequest);

                return educationMapper.toEducationResponseDTO(educationRequest);
            }

            if (resourcesResponseDTO.passed()) {
                log.info("Сотрудник доступен с {}, по {}. Заявка, на выделение времени сотрудника, согласована, id: {}",
                        educationRequestDTO.periodFrom(),
                        educationRequest.getPeriodTo(),
                        educationRequest.getId());

                educationRequest.setStatus(Status.APPROVED.name());
                log.info("Статус заявки, id: {},  в БД изменен на {}",
                        educationRequest.getId(),
                        educationRequest.getStatus());
            } else {
                log.info("Сотрудник не доступен с {}, по {}. Заявка, на выделение времени сотрудника, отклонена, id: {}",
                        educationRequestDTO.periodFrom(),
                        educationRequest.getPeriodTo(),
                        educationRequest.getId());

                educationRequest.setStatus(Status.RESOURCES_PASSED.name());
            }


        } else {
            log.info("Бюджет не выделен (отказ), для заявки c id: {}, ", educationRequest.getId());
            educationRequest.setStatus(Status.BUDGET_FAILED.name());

        }

        educationRepository.save(educationRequest);
        return educationMapper.toEducationResponseDTO(educationRequest);
    }


    private AllocationResponseDTO allocateBudget(EducationRequest educationRequest) {
        var allocationRequest = educationMapper.toAllocationRequestDTO(educationRequest);

        return accountingService.allocateBudget(allocationRequest);
    }

    private ResourcesResponseDTO checkResources(EducationRequest educationRequest) {
        var resourcesRequest = educationMapper.toResourcesRequestDTO(educationRequest);

        return resourcesService.checkResouces(resourcesRequest);
    }

}