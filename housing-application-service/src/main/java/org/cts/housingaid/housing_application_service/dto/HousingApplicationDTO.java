package org.cts.housingaid.housing_application_service.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cts.housingaid.housing_application_service.enums.HousingApplicationStatus;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HousingApplicationDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long housingApplicationId;

    @NotNull(message = "Citizen ID is required")
    private Long citizenId;

    @NotNull(message = "Project ID is required")
    private Long housingProjectId;

    private String housingApplicantName;
    private String housingSchemeName;

    private LocalDateTime housingApplicationSubmittedDate;
    private HousingApplicationStatus housingApplicationStatus;
}