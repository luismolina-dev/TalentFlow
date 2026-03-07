package com.app.talentflow.Services.Applicant;

import com.app.talentflow.dtos.Applicant.ApplicantDto;
import com.app.talentflow.dtos.Applicant.ApplicantResponseDto;

import java.util.UUID;

public interface ApplicantService {
    ApplicantResponseDto createApplicant(ApplicantDto applicantDto);
    ApplicantResponseDto updateApplicant(UUID id, ApplicantDto applicantDto);
    ApplicantResponseDto getApplicantById(UUID id);
    void deleteApplicant(UUID id);
}
