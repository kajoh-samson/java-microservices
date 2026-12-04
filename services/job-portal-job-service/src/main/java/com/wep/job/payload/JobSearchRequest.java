package com.wep.job.payload;


import com.wep.job.domain.ExperienceLevel;
import com.wep.job.domain.JobStatus;
import com.wep.job.domain.JobType;
import com.wep.job.domain.WorkMode;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class JobSearchRequest {

    private String keyword;
    private Long categoryId;
    private List<Long> skillIds;
    private List<Long> tagIds;
    private Long companyId;
    private String location;


    private BigDecimal minSalary;
    private BigDecimal maxSalary;
    private JobType jobType;
    private WorkMode workMode;
    private ExperienceLevel experienceLevel;
    private JobStatus status;

    private BigDecimal minOpenings;
    private BigDecimal maxOpenings;
}
