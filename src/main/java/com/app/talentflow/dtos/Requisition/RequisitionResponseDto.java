package com.app.talentflow.dtos.Requisition;

import com.app.talentflow.entities.Status;
import lombok.Data;

@Data
public class RequisitionResponseDto {
    private String requirements;
    private Status status;
}
