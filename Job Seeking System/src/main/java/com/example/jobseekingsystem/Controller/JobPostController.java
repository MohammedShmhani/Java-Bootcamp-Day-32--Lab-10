package com.example.jobseekingsystem.Controller;

import com.example.jobseekingsystem.Api.ApiResponse;
import com.example.jobseekingsystem.Model.JobPost;
import com.example.jobseekingsystem.Service.JobPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jobPost")
@RequiredArgsConstructor
public class JobPostController {
    private final JobPostService jobPostService;

    @GetMapping("/get")
    public ResponseEntity<?> getJobPost() {
        return ResponseEntity.status(HttpStatus.OK).body(jobPostService.getJobPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addJobPost(@Valid @RequestBody JobPost jobPost, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        jobPostService.addJobPost(jobPost);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("JobPost added successfully"));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateJobPost( @PathVariable Integer id,@Valid @RequestBody JobPost jobPost, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if (jobPostService.updateJobPost(id, jobPost))
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("JobPost updated successfully"));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("JobPost not found"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJobPost(@PathVariable Integer id) {
        if (jobPostService.deleteJobPost(id))
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("JobPost deleted successfully"));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("JobPost not found"));
    }
}
