package org.cts.housingaid.housing_application_service.serviceimpl;



import lombok.AllArgsConstructor;
import org.cts.housingaid.housing_application_service.dao.EligibilityCheckRepository;
import org.cts.housingaid.housing_application_service.dao.HousingApplicationRepository;
import org.cts.housingaid.housing_application_service.dto.EligibilityCheckDTO;
import org.cts.housingaid.housing_application_service.entity.EligibilityCheck;
import org.cts.housingaid.housing_application_service.entity.HousingApplication;
import org.cts.housingaid.housing_application_service.enums.EligibilityCheckResult;
import org.cts.housingaid.housing_application_service.enums.HousingApplicationStatus;
import org.cts.housingaid.housing_application_service.exception.EligibilityCheckNotFoundException;
import org.cts.housingaid.housing_application_service.service.EligibilityCheckService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EligibilityCheckServiceImpl implements EligibilityCheckService {

    private final EligibilityCheckRepository checkRepo;
    private final HousingApplicationRepository appRepo;
    private final ModelMapper modelMapper;

    @Override
    @Transactional // Ensures both the check save and app update happen together
    public void createEligibilityCheck(EligibilityCheckDTO dto) {
        // 1. Fetch the parent Application
        HousingApplication app = appRepo.findById(dto.getHousingApplicationId())
                .orElseThrow(() -> new RuntimeException("Cannot check eligibility: Application not found."));

        // 2. Map DTO to Entity and Link to Application
        EligibilityCheck check = modelMapper.map(dto, EligibilityCheck.class);
        check.setHousingApplication(app);

        // 3. Save the check record
        checkRepo.save(check);

        // 4. DECOMPOSED LOGIC: Update Application Status automatically
        if (dto.getEligibilityCheckResult() == EligibilityCheckResult.ELIGIBLE) {
            app.setHousingApplicationStatus(HousingApplicationStatus.APPROVED);
        } else {
            app.setHousingApplicationStatus(HousingApplicationStatus.REJECTED);
        }

        // 5. Save the updated application
        appRepo.save(app);
    }

    @Override
    public EligibilityCheckDTO getEligibilityCheckById(Long id) {
        EligibilityCheck check = checkRepo.findById(id)
                .orElseThrow(() -> new EligibilityCheckNotFoundException("Check record not found."));
        return modelMapper.map(check, EligibilityCheckDTO.class);
    }

    @Override
    public List<EligibilityCheckDTO> getAllEligibilityChecks() {
        return checkRepo.findAll().stream()
                .map(check -> modelMapper.map(check, EligibilityCheckDTO.class))
                .collect(Collectors.toList());
    }
}
