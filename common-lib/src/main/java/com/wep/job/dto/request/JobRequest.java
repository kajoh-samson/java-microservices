package com.wep.job.dto.request;

import com.wep.job.domain.ExperienceLevel;
import com.wep.job.domain.JobType;
import com.wep.job.domain.WorkMode;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class JobRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "description is required")
    private String description;

    private String requirements;
    private String responsibilities;
    private String benefits;


    @NotNull(message = "Category is required")
    private Long categoryId;

    private Set<Long> skillIds;
    private Set<Long> tagIds;

    private String address;
    private String city;
    private String state;
    private String country;
    private String zipcode;

    @DecimalMin(value = "0.0", inclusive = true, message = "Min Salary must not be Negative")
    private BigDecimal minSalary;
    @DecimalMin(value = "0.0", inclusive = true, message = "Max Salary must not be Negative")
    private BigDecimal maxSalary;

    @NotNull(message = "JobType is required")
    private JobType jobType;
    @NotNull(message = "WorkMode is required")
    private WorkMode workmode;
    @NotNull(message = "ExperienceLevel is required")
    private ExperienceLevel experienceLevel;
    @Min(value = 1, message = "Openings must be at least 1")
    private Integer openings = 1;

    private LocalDate applicationDeadline;
    private LocalDate expiresAt;


}
