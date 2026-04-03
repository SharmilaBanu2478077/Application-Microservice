package org.cts.housingaid.housing_application_service.serviceimpl;



import lombok.AllArgsConstructor;
import org.cts.housingaid.housing_application_service.dao.HousingApplicationRepository;
import org.cts.housingaid.housing_application_service.dto.HousingApplicationDTO;
import org.cts.housingaid.housing_application_service.entity.HousingApplication;
import org.cts.housingaid.housing_application_service.enums.HousingApplicationStatus;
import org.cts.housingaid.housing_application_service.exception.HousingApplicationNotFoundException;
import org.cts.housingaid.housing_application_service.service.HousingApplicationService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class HousingApplicationServiceImpl implements HousingApplicationService {

    private final HousingApplicationRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public void createHousingApplication(HousingApplicationDTO dto) {
        HousingApplication entity = modelMapper.map(dto, HousingApplication.class);
        // Default status is PENDING from the Entity definition
        repository.save(entity);
    }

    @Override
    public HousingApplicationDTO getHousingApplicationById(Long id) {
        HousingApplication app = repository.findById(id)
                .orElseThrow(() -> new HousingApplicationNotFoundException("Application ID " + id + " not found."));
        return modelMapper.map(app, HousingApplicationDTO.class);
    }

    @Override
    public List<HousingApplicationDTO> getHousingApplicationsByStatus(HousingApplicationStatus status) {
        return repository.findByHousingApplicationStatus(status).stream()
                .map(app -> modelMapper.map(app, HousingApplicationDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<HousingApplicationDTO> getAllHousingApplications() {
        return repository.findAll().stream()
                .map(app -> modelMapper.map(app, HousingApplicationDTO.class))
                .collect(Collectors.toList());
    }
}
