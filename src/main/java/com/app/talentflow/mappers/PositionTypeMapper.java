package com.app.talentflow.mappers;

import com.app.talentflow.dtos.PositionType.PositionTypeResponseDto;
import com.app.talentflow.entities.PositionType;
import com.app.talentflow.dtos.PositionType.PositionTypeDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PositionTypeMapper {

    @Mapping(target = "id", ignore = true)
    PositionType toEntity(PositionTypeDto positionTypeDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updatePositionTypeFromDto(PositionTypeDto dto, @MappingTarget PositionType positionType);

    PositionTypeResponseDto toResponseDto(PositionType positionType);
}
