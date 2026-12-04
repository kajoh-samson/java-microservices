package com.wep.job.service;

import com.wep.job.dto.response.JobTagResponse;
import com.wep.job.model.JobTag;
import com.wep.job.payload.JobTagRequest;

import java.util.List;
import java.util.Set;

public interface JobTagService {
    JobTagResponse createTag(JobTagRequest req) throws Exception;
    List<JobTagResponse> getAllTags();
    JobTagResponse getTagById(Long id) throws Exception;
    JobTagResponse updateTag(Long id,  JobTagRequest req) throws Exception;
    void deleteTag(Long id) throws Exception;
    JobTag getTagEntityById(Long id) throws Exception;
    Set<JobTag> getTagsByIds(Set<Long> ids) throws Exception;
}
