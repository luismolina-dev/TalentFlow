package com.app.talentflow.Services.PositionType;

import com.app.talentflow.dtos.PositionType.PositionTypeDto;
import com.app.talentflow.dtos.PositionType.PositionTypeResponseDto;

import java.util.List;
import java.util.UUID;

public interface PositionTypeService {
    PositionTypeResponseDto createPositionType(PositionTypeDto positionTypeDto);
    PositionTypeResponseDto updatePositionType(UUID id, PositionTypeDto positionTypeDto);
    PositionTypeResponseDto getPositionTypeById(UUID id);
    List<PositionTypeResponseDto> getAllPositionTypes();
    void deletePositionType(UUID id);
}
