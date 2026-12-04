package com.wep.job.mapper;

import com.wep.job.dto.response.JobCategoryResponse;
import com.wep.job.model.JobCategory;

import java.util.List;
import java.util.stream.Collectors;

public class JobCategoryMapper {

    public static JobCategoryResponse toJobCategoryResponse(JobCategory jobCategory,
                                                            boolean includeChildren) {

        List<JobCategoryResponse> subCategories = null;
                if (includeChildren && jobCategory.getSubcategories() != null) {
                    subCategories = jobCategory.getSubcategories()
                            .stream().map(
                                    sub -> toJobCategoryResponse(sub, false)
                            ).collect(Collectors.toList());
                }
        return JobCategoryResponse.builder()
                .id(jobCategory.getId())
                .name(jobCategory.getName())
                .slug(jobCategory.getSlug())
                .description(jobCategory.getDescription())
                .iconUrl(jobCategory.getIconUrl())
                .active(jobCategory.getActive())
                .parentId(jobCategory.getParent() != null ? jobCategory.getParent().getId() : null)
                .subCategories(subCategories)
                .createdAt(jobCategory.getCreatedAt())
                .build();
    }
}
