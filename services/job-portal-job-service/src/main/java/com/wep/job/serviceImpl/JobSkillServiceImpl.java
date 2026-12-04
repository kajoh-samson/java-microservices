package com.wep.job.serviceImpl;

import com.wep.job.dto.response.JobSkillResponse;
import com.wep.job.mapper.JobSkillMapper;
import com.wep.job.model.JobSkill;
import com.wep.job.payload.JobSkillRequest;
import com.wep.job.repository.JobSkillRepository;
import com.wep.job.service.JobSkillService;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobSkillServiceImpl implements JobSkillService {

    private final JobSkillRepository jobSkillRepository;

    @Override
    public JobSkillResponse createSkill(JobSkillRequest req) throws Exception {
        if (jobSkillRepository.existsByName(req.getName())) {
            throw new Exception("Skill Name already exist");
        }
        String slug = generateUniqueSlug(req.getName());
        JobSkill skill = JobSkill.builder()
                .name(req.getName())
                .slug(slug)
                .category(req.getCategory())
                .active(true)
                .build();
        return JobSkillMapper.toJobSkillResponse(jobSkillRepository.save(skill));
    }
    @Override
    public List<JobSkillResponse> getAllSkills() {
        return jobSkillRepository.findByActiveTrue().stream()
                .map(JobSkillMapper::toJobSkillResponse)
                .collect(Collectors.toList());
    }
    @Override
    public JobSkillResponse getSkillById(Long skillId) throws Exception {
        JobSkill jobSkill = jobSkillRepository.findById(skillId)
                .orElseThrow(
                        ()-> new Exception("Skill not found")
                );
        return JobSkillMapper.toJobSkillResponse(jobSkill);
    }

    @Override
    public JobSkillResponse updateSkill(Long id, JobSkillRequest req) throws Exception {
        JobSkill jobSkill = jobSkillRepository.findById(id)
                .orElseThrow(
                        ()-> new Exception("Skill not found")
                );
        if (!jobSkill.getName().equals(req.getName()) &&
        jobSkillRepository.existsByName(jobSkill.getName())) {
            throw new Exception("Skill name does not match");
        }

        jobSkill.setName(req.getName());
        jobSkill.setCategory(req.getCategory());

        JobSkill updatedSkill = jobSkillRepository.save(jobSkill);
        return JobSkillMapper.toJobSkillResponse(updatedSkill);
    }

    @Override
    public void deleteSkill(Long skillId) throws Exception {
        JobSkill jobSkill = jobSkillRepository.findById(skillId)
                .orElseThrow(
                        ()-> new Exception("Skill not found")
                );
        jobSkill.setActive(false);
        jobSkillRepository.save(jobSkill);

    }

    @Override
    public Set<JobSkill> getSkillsByIds(Set<Long> skillIds) {
        Set<JobSkill> jobSkills = new HashSet<>(jobSkillRepository.findAllById(skillIds));
        return jobSkills;
    }

    private String generateUniqueSlug(
            @NotBlank(message = "company Name is Required") String name) {
        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim().replaceAll("[\\s-]", "-");

        if (!jobSkillRepository.existsBySlug(base)) {
            return base;
        }
        int counter = 1;

        while (jobSkillRepository.existsBySlug(base + "-" + counter)) {
            counter++;
        }
        return base + "-" + counter;
    }
}
