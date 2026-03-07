package com.app.talentflow.controllers;

import com.app.talentflow.Services.Applicant.ApplicantService;
import com.app.talentflow.dtos.Applicant.ApplicantDto;
import com.app.talentflow.dtos.Applicant.ApplicantResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/applicant")
public class ApplicantController {

    private final ApplicantService applicantService;
    public ApplicantController(ApplicantService applicantService) {
        this.applicantService = applicantService;
    }

    @PostMapping("/")
    public ResponseEntity<ApplicantResponseDto> createApplicant(@Valid @RequestBody ApplicantDto applicantDto){
        return new ResponseEntity<>(applicantService.createApplicant(applicantDto), HttpStatus.CREATED);
    }

    @PatchMapping("/{applicantId}")
    public ResponseEntity<ApplicantResponseDto> updateApplicant(@Valid @PathVariable UUID applicantId, @RequestBody ApplicantDto applicantDto){
        return ResponseEntity.ok(applicantService.updateApplicant(applicantId, applicantDto));
    }

    @GetMapping("/{applicantId}")
    public ResponseEntity<ApplicantResponseDto> getApplicantById(@PathVariable UUID applicantId){
        return ResponseEntity.ok(applicantService.getApplicantById(applicantId));
    }

    @DeleteMapping("/{applicantId}")
    public ResponseEntity<Void> deleteApplicant(@PathVariable UUID applicantId){
        applicantService.deleteApplicant(applicantId);
        return ResponseEntity.noContent().build();
    }
}
