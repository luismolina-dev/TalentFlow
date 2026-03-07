package com.app.talentflow.dtos.Requisition;

import com.app.talentflow.entities.Status;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RequisitionDto {

    @NotBlank(message = "The requirements are required")
    private String requirements;
    private Status status;
}
