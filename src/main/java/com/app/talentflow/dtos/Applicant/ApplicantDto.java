package com.app.talentflow.dtos.Applicant;

import lombok.Data;

import java.util.UUID;

@Data
public class ApplicantDto {
    private UUID requisitionId;
    private Boolean hrInterview;
    private String hrObservations;
    private Boolean requesterInterview;
    private String requesterObservations;
    private Boolean status;
    private String resume;
}
