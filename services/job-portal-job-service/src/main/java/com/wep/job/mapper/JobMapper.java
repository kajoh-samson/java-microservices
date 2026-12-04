package com.wep.job.mapper;

import com.wep.job.dto.response.CompanyResponse;
import com.wep.job.dto.response.JobResponse;
import com.wep.job.dto.response.JobSkillResponse;
import com.wep.job.dto.response.JobTagResponse;
import com.wep.job.model.Job;
import com.wep.job.model.JobTag;
import com.wep.job.model.embedable.JobLocation;
import com.wep.job.model.embedable.SalaryRange;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class JobMapper {

    public static JobResponse toJobResponse(Job job, CompanyResponse companyResponse) {

        JobLocation loc = job.getLocation();
        SalaryRange sal = job.getSalaryRange();

        Set<JobSkillResponse> skills = job.getSkills() == null ?
                Collections.emptySet() : job.getSkills().stream()
                .map(JobSkillMapper::toJobSkillResponse)
                .collect(Collectors.toSet());

        Set<JobTagResponse> tags = job.getTags() == null ?
                Collections.emptySet() : job.getTags().stream()
                .map(JobTagMapper::toTagResponse)
                .collect(Collectors.toSet());



        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .requirements(job.getRequirements())
                .responsibilities(job.getResponsibilities())
                .benefits(job.getBenefits())
                .company(companyResponse)
                .category(JobCategoryMapper.toJobCategoryResponse(job.getCategory(), false))
                .skills(skills)
                .tags(tags)
                .address(loc != null ? loc.getAddress() : null)
                .city(loc != null ? loc.getCity() : null)
                .state(loc != null ? loc.getState() : null)
                .country(loc != null ? loc.getCountry() : null)
                .zipcode(loc != null ? loc.getZipCode() : null)

                .minSalary(sal != null ? sal.getMinSalary() : null)
                .maxSalary(sal != null ? sal.getMaxSalary() : null)

                .jobType(job.getJobType())
                .workmode(job.getWorkmode())
                .experienceLevel(job.getExperienceLevel())
                .status(job.getStatus())

                .openings(job.getOpenings())
                .applicationDeadline(job.getApplicationDeadline())
                .expiresAt(job.getExpiresAt())
                .active(job.getActive())
                .createdAt(job.getCreatedAt())
                .updatedAt(job.getUpdatedAt())
                .publishedAt(job.getPublishedAt())
                .closedAt(job.getClosedAt())
                .build();
    }


}
