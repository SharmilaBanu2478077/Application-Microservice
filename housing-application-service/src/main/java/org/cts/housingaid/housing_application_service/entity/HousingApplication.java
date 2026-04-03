package org.cts.housingaid.housing_application_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cts.housingaid.housing_application_service.enums.HousingApplicationStatus;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class HousingApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long housingApplicationId;

    private Long housingProjectId;
    private Long citizenId; // Replaced Citizen entity with Long
    private String housingApplicantName;
    private String housingSchemeName;
    private LocalDateTime housingApplicationSubmittedDate = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    private HousingApplicationStatus housingApplicationStatus = HousingApplicationStatus.PENDING;

    @OneToMany(mappedBy = "housingApplication", cascade = CascadeType.ALL)
    private Set<EligibilityCheck> eligibilityCheck = new HashSet<>();
}
