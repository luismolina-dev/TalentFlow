package com.app.talentflow.Services.Applicant;

import com.app.talentflow.Repositories.ApplicantRepository;
import com.app.talentflow.Repositories.RequisitionRepository;
import com.app.talentflow.dtos.Applicant.ApplicantDto;
import com.app.talentflow.dtos.Applicant.ApplicantResponseDto;
import com.app.talentflow.entities.Applicant;
import com.app.talentflow.entities.Requisition;
import com.app.talentflow.exceptions.ResourceNotFound;
import com.app.talentflow.mappers.ApplicantMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ApplicantServiceImpl  implements ApplicantService{

    private final ApplicantRepository applicantRepository;
    private final RequisitionRepository requisitionRepository;
    private final ApplicantMapper applicantMapper;

    public ApplicantServiceImpl(ApplicantRepository applicantRepository, RequisitionRepository requisitionRepository, ApplicantMapper applicantMapper) {
        this.applicantRepository = applicantRepository;
        this.requisitionRepository = requisitionRepository;
        this.applicantMapper = applicantMapper;
    }

    @Override
    public ApplicantResponseDto createApplicant(ApplicantDto applicantDto) {
        Requisition requisition = requisitionRepository.findById(applicantDto.getRequisitionId())
                .orElseThrow(() -> new ResourceNotFound("Requisition with id " + applicantDto.getRequisitionId() + "not found"));

        Applicant applicant = applicantMapper.toEntity(applicantDto);
        applicant.setRequisition(requisition);
        Applicant createdApplicant = applicantRepository.save(applicant);
        return applicantMapper.toRespondDto(createdApplicant);
    }

    @Override
    public ApplicantResponseDto updateApplicant(UUID id, ApplicantDto applicantDto) {
        Applicant applicant = applicantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Applicant with id " + id + " not found"));

        if (applicantDto.getRequisitionId() != null) {
            Requisition requisition = requisitionRepository.findById(applicantDto.getRequisitionId())
                    .orElseThrow(() -> new ResourceNotFound("Requisition with id " + applicantDto.getRequisitionId() + "not found"));
            applicant.setRequisition(requisition);
        }

        applicantMapper.updateApplicantFromDto(applicantDto, applicant);

        Applicant updatedApplicant = applicantRepository.save(applicant);

        return applicantMapper.toRespondDto(updatedApplicant);
    }

    @Override
    public ApplicantResponseDto getApplicantById(UUID id) {
        Applicant applicant = applicantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Applicant with id " + id + " not found"));

        return applicantMapper.toRespondDto(applicant);
    }

    @Override
    public void deleteApplicant(UUID id) {
        if (!applicantRepository.existsById(id)){
            throw new ResourceNotFound("Applicant with id " + id + " not found");
        }

        applicantRepository.deleteById(id);
    }
}
