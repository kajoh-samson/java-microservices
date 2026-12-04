package com.wep.job.serviceImpl;


import com.wep.job.domain.JobStatus;
import com.wep.job.dto.request.JobRequest;
import com.wep.job.dto.response.CompanyResponse;
import com.wep.job.dto.response.JobResponse;
import com.wep.job.mapper.JobMapper;
import com.wep.job.model.Job;
import com.wep.job.model.JobCategory;
import com.wep.job.model.JobSkill;
import com.wep.job.model.JobTag;
import com.wep.job.model.embedable.JobLocation;
import com.wep.job.model.embedable.SalaryRange;
import com.wep.job.payload.JobSearchRequest;
import com.wep.job.repository.JobRepository;
import com.wep.job.repository.JobSpecification;
import com.wep.job.service.JobCategoryService;
import com.wep.job.service.JobService;
import com.wep.job.service.JobSkillService;
import com.wep.job.service.JobTagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final JobCategoryService jobCategoryService;
    private final JobSkillService skillService;
    private final JobTagService tagService;

    @Override
    public JobResponse createJob(Long employerId, JobRequest req) throws Exception {

        JobCategory category = jobCategoryService
                .getCategoryEntityById(req.getCategoryId());

        Set<JobSkill> skills = req.getSkillIds() != null ?
                skillService.getSkillsByIds(req.getSkillIds()) :
                Collections.emptySet();

        Set<JobTag> tags = req.getTagIds() != null ?
                tagService.getTagsByIds(req.getTagIds()) : Collections.emptySet();

        // to do : Fetch company by employer Id
        Long companyId = 1L;

        Job job = Job.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .requirements(req.getRequirements())
                .responsibilities(req.getResponsibilities())
                .benefits(req.getBenefits())
                .companyId(companyId)
                .employerId(employerId)
                .category(category)
                .skills(skills)
                .tags(tags)
                .location(buildLocation(req))
                .salaryRange(buildSalaryRange(req))
                .jobType(req.getJobType())
                .workmode(req.getWorkmode())
                .experienceLevel(req.getExperienceLevel())
                .openings(req.getOpenings() != null ? req.getOpenings() : 1)
                .applicationDeadline(req.getApplicationDeadline())
                .expiresAt(req.getExpiresAt())
                .active(true)
                .status(JobStatus.DRAFT)
                .build();

        Job savedJob = jobRepository.save(job);
        return convertToResponse(savedJob);
    }


    @Override
    public JobResponse getJobById(Long id) throws Exception {
        Job job = jobRepository.findById(id)
                .orElseThrow(
                        ()-> new Exception("Job not found ")
                );
        return convertToResponse(job);
    }

    @Override
    public List<JobResponse> getJobs(JobSearchRequest request) {
        List<Job> jobs = jobRepository.findAll(
                JobSpecification.build(request)
        );
        return jobs.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<JobResponse> getJobsByCompany(Long companyId) {
        List<Job> jobs = jobRepository.findByCompanyId(companyId);
        return jobs.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public JobResponse updateJob(Long jobId, Long employerId, JobRequest req) throws Exception {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(
                        ()-> new Exception("Job not found ")
                );

        assertEmployer(job, employerId);

        JobCategory category = jobCategoryService
                .getCategoryEntityById(req.getCategoryId());

        Set<JobSkill> skills = req.getSkillIds() != null ?
                skillService.getSkillsByIds(req.getSkillIds()) :
                Collections.emptySet();

        Set<JobTag> tags = req.getTagIds() != null ?
                tagService.getTagsByIds(req.getTagIds()) : Collections.emptySet();

        job.setTitle(req.getTitle());
        job.setDescription(req.getDescription());
        job.setRequirements(req.getRequirements());
        job.setResponsibilities(req.getResponsibilities());
        job.setBenefits(req.getBenefits());
        job.setCategory(category);
        job.setSkills(skills);
        job.setTags(tags);
        job.setWorkmode(req.getWorkmode());
        job.setLocation(buildLocation(req));
        job.setSalaryRange(buildSalaryRange(req));
        job.setJobType(req.getJobType());
        job.setExperienceLevel(req.getExperienceLevel());
        job.setOpenings(req.getOpenings() != null ? req.getOpenings() : job.getOpenings());
        job.setApplicationDeadline(req.getApplicationDeadline());
        job.setExpiresAt(req.getExpiresAt());

        return convertToResponse(jobRepository.save(job));
    }

    @Override
    public JobResponse publishJob(Long jobId, Long employerId) throws Exception {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(
                        ()-> new Exception("Job not found ")
                );
        assertEmployer(job, employerId);
        if (job.getStatus() == JobStatus.CLOSE ||  job.getStatus() == JobStatus.EXPIRED) {
            throw new Exception("Job is already expired");
        }
        job.setStatus(JobStatus.OPEN);
        job.setPublishedAt(LocalDateTime.now());
        job.setActive(true);
        return convertToResponse(jobRepository.save(job));
    }


    @Override
    public JobResponse closeJob(Long jobId, Long employerId) throws Exception {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(
                        ()-> new Exception("Job not found ")
                );
        assertEmployer(job, employerId);
        job.setStatus(JobStatus.CLOSE);
        job.setClosedAt(LocalDateTime.now());
        job.setActive(false);
        return convertToResponse(jobRepository.save(job));
    }

    @Override
    public void deleteJob(Long jobId, Long employerId) throws Exception {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(
                        ()-> new Exception("Job not found ")
                );
        jobRepository.delete(job);
    }

    @Override
    public List<JobResponse> getAllJobsAdmin() {
        return jobRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Helper Methods
    private JobResponse convertToResponse(Job savedJob) {
        // to do fetch company Response
        CompanyResponse companyResponse = CompanyResponse.builder()
                .id(savedJob.getCompanyId())
                .build();
        return JobMapper.toJobResponse(savedJob, companyResponse);
        
    }

    private SalaryRange buildSalaryRange(JobRequest req) {

        return SalaryRange.builder()
                .minSalary(req.getMinSalary())
                .maxSalary(req.getMaxSalary())
                .build();
    }

    private JobLocation buildLocation(JobRequest req) {
        return JobLocation.builder()
                .address(req.getAddress())
                .city(req.getCity())
                .state(req.getState())
                .country(req.getCountry())
                .zipCode(req.getZipcode())
                .build();
    }

    private void assertEmployer(Job job, Long employerId) throws Exception {

        if (!job.getEmployerId().equals(employerId)) {
            throw new Exception("You are not the employer who posted this job");
        }
    }

}
