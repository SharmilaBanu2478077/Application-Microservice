package org.cts.housingaid.housing_application_service.service;



import org.cts.housingaid.housing_application_service.dto.HousingApplicationDTO;
import org.cts.housingaid.housing_application_service.enums.HousingApplicationStatus;
import java.util.List;

public interface HousingApplicationService {
    void createHousingApplication(HousingApplicationDTO dto);
    HousingApplicationDTO getHousingApplicationById(Long id);
    List<HousingApplicationDTO> getHousingApplicationsByStatus(HousingApplicationStatus status);
    List<HousingApplicationDTO> getAllHousingApplications();
}
