package com.app.talentflow.dtos.PositionType;

import lombok.Data;

import java.util.UUID;

@Data
public class PositionTypeResponseDto {
    private UUID id;
    private String name;
    private Integer days;
}
