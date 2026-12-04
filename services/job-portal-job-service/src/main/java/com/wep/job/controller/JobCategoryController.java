package com.wep.job.controller;

import com.wep.job.dto.response.ApiResponse;
import com.wep.job.dto.response.JobCategoryResponse;
import com.wep.job.payload.JobCategoryRequest;
import com.wep.job.service.JobCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/job-categories")
@RequiredArgsConstructor
public class JobCategoryController {

    private final JobCategoryService jobCategoryService;

    @PostMapping
    public ResponseEntity<JobCategoryResponse> createJobCategory(@RequestBody @Valid
                      JobCategoryRequest jobCategoryRequest) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(jobCategoryService.createCategory(jobCategoryRequest));
    }

    @GetMapping
    public ResponseEntity<List<JobCategoryResponse>> getAllJobCategories() {
        return ResponseEntity.ok(jobCategoryService.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobCategoryResponse> getCategoryById(@PathVariable Long id)
            throws Exception {
        return ResponseEntity.ok(jobCategoryService.getCategoryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobCategoryResponse> updateJobCategory(
            @PathVariable Long id,
            @RequestBody @Valid
            JobCategoryRequest jobCategoryRequest)
            throws Exception {
        return ResponseEntity.ok(jobCategoryService.updateCategory(id, jobCategoryRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteJobCategory(
            @PathVariable Long id)
            throws Exception {
        jobCategoryService.deleteCategory(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Success");
        apiResponse.setStatus(true);
        return ResponseEntity.ok(apiResponse);
    }
}
