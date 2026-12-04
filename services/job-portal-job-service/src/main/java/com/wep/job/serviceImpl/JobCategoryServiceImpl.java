package com.wep.job.serviceImpl;

import com.wep.job.dto.response.JobCategoryResponse;
import com.wep.job.mapper.JobCategoryMapper;
import com.wep.job.model.JobCategory;
import com.wep.job.payload.JobCategoryRequest;
import com.wep.job.repository.JobCategoryRepository;
import com.wep.job.service.JobCategoryService;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class JobCategoryServiceImpl implements JobCategoryService {

    private  final JobCategoryRepository jobCategoryRepository;

    @Override
    public JobCategoryResponse createCategory(JobCategoryRequest req)
            throws Exception {
        if (jobCategoryRepository.existsByName(req.getName())) {
            throw new Exception("Category name already Exist, Choose different name");
        }
        JobCategory parent = null;
        if (req.getParentId() != null) {
            parent = getCategoryEntityById(req.getParentId());
        }
        String slug = generateUniqueSlug(req.getName());
        JobCategory category = JobCategory.builder()
                .name(req.getName())
                .slug(slug)
                .description(req.getDescription())
                .iconUrl(req.getIconUrl())
                .parent(parent)
                .active(true)
                .build();

        JobCategory savedCategory = jobCategoryRepository.save(category);
        return JobCategoryMapper
                .toJobCategoryResponse(savedCategory, true);
    }

    @Override
    public List<JobCategoryResponse> getAllCategories() {
        return jobCategoryRepository.findByActiveTrue()
                .stream()
                .map(c -> JobCategoryMapper
                        .toJobCategoryResponse(c, false))
                .collect(Collectors.toList());

    }

    @Override
    public JobCategoryResponse getCategoryById(Long id) throws Exception {
        JobCategory jobCategory = getCategoryEntityById(id);
        return JobCategoryMapper.toJobCategoryResponse(jobCategory, true);
    }

    @Override
    public JobCategoryResponse updateCategory(Long id, JobCategoryRequest req) throws Exception {
        JobCategory jobCategory = getCategoryEntityById(id);

        if (!jobCategory.getName().equals(req.getName()) &&
                jobCategoryRepository.existsByName(req.getName())) {
            throw new Exception("Category name already Exist, Choose different name");
        }


        JobCategory parent = null;
        if (req.getParentId() != null) {
            if (req.getParentId().equals(id)) {
                throw new Exception("A Category can not update its own parent ");
            }
            parent = getCategoryEntityById(req.getParentId());
        }

        jobCategory.setName(req.getName());
        jobCategory.setDescription(req.getDescription());
        jobCategory.setIconUrl(req.getIconUrl());
        jobCategory.setParent(parent);

        JobCategory savedCategory = jobCategoryRepository.save(jobCategory);
        return JobCategoryMapper.toJobCategoryResponse(savedCategory, true);
    }

    @Override
    public void deleteCategory(Long id) throws Exception {
        JobCategory category = getCategoryEntityById(id);
        category.setActive(false);
        jobCategoryRepository.save(category);
    }

    @Override
    public JobCategory getCategoryEntityById(Long id) throws Exception {
        return jobCategoryRepository.findById(id)
                .orElseThrow(
                        ()->new Exception("Category not Found")
                );
    }

    private String generateUniqueSlug(
            @NotBlank(message = "company Name is Required") String name) {
        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim().replaceAll("[\\s-]", "-");

        if (!jobCategoryRepository.existsBySlug(base)) {
            return base;
        }
        int counter = 1;

        while (jobCategoryRepository.existsBySlug(base + "-" + counter)) {
            counter++;
        }
        return base + "-" + counter;
    }
}
