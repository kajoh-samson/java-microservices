package com.wep.job.controller;


import com.wep.job.dto.response.ApiResponse;
import com.wep.job.dto.response.JobSkillResponse;
import com.wep.job.payload.JobSkillRequest;
import com.wep.job.service.JobSkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/job-skills")
@RequiredArgsConstructor
public class JobSkillController {

    private final JobSkillService jobSkillService;


    @PostMapping
    public ResponseEntity<JobSkillResponse> createSkill(@RequestBody @Valid JobSkillRequest jobSkillRequest) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(jobSkillService.createSkill(jobSkillRequest));
    }

    @GetMapping()
    public ResponseEntity<List<JobSkillResponse>> getAllSkills() throws Exception {
        return ResponseEntity.ok(jobSkillService.getAllSkills());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobSkillResponse> getAllSkillById(
            @PathVariable Long id
    ) throws Exception {
        return ResponseEntity.ok(jobSkillService.getSkillById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobSkillResponse> updateSkill(
            @PathVariable Long id, @RequestBody @Valid JobSkillRequest jobSkillRequest
    ) throws Exception {
        return ResponseEntity.ok(jobSkillService.updateSkill(id, jobSkillRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteSkill(
            @PathVariable Long id
    ) throws Exception {
        jobSkillService.deleteSkill(id);
        ApiResponse response = ApiResponse.builder()
                .message("Skill Deleted Successfully")
                .status(true)
                .build();
        return ResponseEntity.ok(response);
    }

}
