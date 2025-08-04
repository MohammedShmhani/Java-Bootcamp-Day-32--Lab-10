package com.example.jobseekingsystem.Controller;

import com.example.jobseekingsystem.Api.ApiResponse;
import com.example.jobseekingsystem.Model.JopApplication;
import com.example.jobseekingsystem.Service.JopApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jopApplication")
@RequiredArgsConstructor
public class JopApplicationController {
    private final JopApplicationService jopApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getJobApplications() {
        return ResponseEntity.status(HttpStatus.OK).body(jopApplicationService.getJopApplications());
    }

    @PostMapping("/add")
    public ResponseEntity<?> applyJobApp(@Valid @RequestBody JopApplication jopApplication, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        jopApplicationService.applyForJopApplication(jopApplication);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("JopApp added successfully"));

    }



    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> withdrawJobApp(@PathVariable Integer id) {
        if (jopApplicationService.withdrawJopApplication(id))
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("JobApp deleted successfully"));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("JobApp not found"));
    }

}
