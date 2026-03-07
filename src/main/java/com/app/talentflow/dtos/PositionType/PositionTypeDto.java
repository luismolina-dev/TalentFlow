package com.app.talentflow.dtos.PositionType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class PositionTypeDto {

    @NotBlank(message = "The name is required")
    private String name;

    @NotEmpty(message = "The days are required")
    private Integer days;
}
