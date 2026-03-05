package com.app.talentflow.Services.Requisition;

import com.app.talentflow.dtos.requisition.RequisitionDto;
import com.app.talentflow.dtos.requisition.RequisitionResponseDto;

import java.util.UUID;

public interface RequisitionService {
    RequisitionResponseDto createRequisition(RequisitionDto requisitionDto);
    RequisitionResponseDto updateRequisition(UUID requisitionId, RequisitionDto requisitionDto);
    RequisitionResponseDto getRequisitionById(UUID requisitionId);
    void deleteRequisition(UUID requisitionId);
}
