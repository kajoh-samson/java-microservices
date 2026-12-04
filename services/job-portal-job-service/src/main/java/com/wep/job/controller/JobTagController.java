package com.wep.job.controller;


import com.wep.job.dto.response.ApiResponse;
import com.wep.job.dto.response.JobTagResponse;
import com.wep.job.payload.JobTagRequest;
import com.wep.job.service.JobTagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/job-tags")
@RequiredArgsConstructor
public class JobTagController {

    private final JobTagService jobTagService;


    @PostMapping
    public ResponseEntity<JobTagResponse> createTag(@RequestBody
                                                        @Valid JobTagRequest request) throws Exception {
        return ResponseEntity.ok(jobTagService.createTag(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobTagResponse> updateTag(
            @PathVariable Long id,
            @RequestBody JobTagRequest request) throws Exception {
        return ResponseEntity.ok(jobTagService.updateTag(id, request));
    }

    @GetMapping
    public ResponseEntity<List<JobTagResponse>> getAllTags() {
        return ResponseEntity.ok(jobTagService.getAllTags());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobTagResponse> getTagById(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(jobTagService.getTagById(id));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteTag(@PathVariable Long id) throws Exception {

        jobTagService.deleteTag(id);
        ApiResponse response = ApiResponse.builder()
                .message("Successfully deleted tag")
                .status(true)
                .build();

        return ResponseEntity.ok(response);
    }
}
