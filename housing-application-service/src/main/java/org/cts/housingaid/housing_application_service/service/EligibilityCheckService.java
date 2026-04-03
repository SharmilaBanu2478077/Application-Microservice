package org.cts.housingaid.housing_application_service.service;



import org.cts.housingaid.housing_application_service.dto.EligibilityCheckDTO;
import java.util.List;

public interface EligibilityCheckService {
    void createEligibilityCheck(EligibilityCheckDTO dto);
    EligibilityCheckDTO getEligibilityCheckById(Long id);
    List<EligibilityCheckDTO> getAllEligibilityChecks();
}