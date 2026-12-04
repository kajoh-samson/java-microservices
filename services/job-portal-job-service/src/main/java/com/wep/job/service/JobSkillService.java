package com.wep.job.service;

import com.wep.job.model.JobSkill;
import com.wep.job.payload.JobSkillRequest;
import com.wep.job.dto.response.JobSkillResponse;

import java.util.List;
import java.util.Set;

public interface JobSkillService {

    JobSkillResponse createSkill(JobSkillRequest req) throws Exception;
    List<JobSkillResponse> getAllSkills();

    JobSkillResponse getSkillById(Long skillId) throws Exception;

    JobSkillResponse updateSkill(Long id, JobSkillRequest req) throws Exception;
    void deleteSkill(Long skillId) throws Exception;

    Set<JobSkill> getSkillsByIds(Set<Long> skillIds);

}
