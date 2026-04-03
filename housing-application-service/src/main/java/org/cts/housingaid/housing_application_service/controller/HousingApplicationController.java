package org.cts.housingaid.housing_application_service.controller;



import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.cts.housingaid.housing_application_service.dto.HousingApplicationDTO;
import org.cts.housingaid.housing_application_service.enums.HousingApplicationStatus;
import org.cts.housingaid.housing_application_service.service.HousingApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/housing-application")
@AllArgsConstructor
public class HousingApplicationController {

    private final HousingApplicationService housingApplicationService;

    // Create a new application
    @PostMapping("/create")
    public ResponseEntity<String> createHousingApplication(@Valid @RequestBody HousingApplicationDTO dto) {
        housingApplicationService.createHousingApplication(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Housing application submitted successfully");
    }

    // Get all applications (for admin/officer dashboard)
    @GetMapping("/all")
    public ResponseEntity<List<HousingApplicationDTO>> getAllApplications() {
        List<HousingApplicationDTO> list = housingApplicationService.getAllHousingApplications();
        return ResponseEntity.ok(list);
    }

    // Search for a specific application by ID
    @GetMapping("/{id}")
    public ResponseEntity<HousingApplicationDTO> getApplicationById(@PathVariable Long id) {
        HousingApplicationDTO dto = housingApplicationService.getHousingApplicationById(id);
        return ResponseEntity.ok(dto);
    }

    // Filter applications by Status (PENDING, APPROVED, etc.)
    @GetMapping("/status/{status}")
    public ResponseEntity<List<HousingApplicationDTO>> getApplicationsByStatus(@PathVariable HousingApplicationStatus status) {
        List<HousingApplicationDTO> list = housingApplicationService.getHousingApplicationsByStatus(status);
        return ResponseEntity.ok(list);
    }
}