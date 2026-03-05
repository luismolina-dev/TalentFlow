package com.app.talentflow.mappers;

import com.app.talentflow.dtos.PositionType.PositionTypeResponseDto;
import com.app.talentflow.entities.position_type;
import com.app.talentflow.dtos.PositionType.PositionTypeDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PositionTypeMapper {

    @Mapping(target = "id", ignore = true)
    position_type toEntity(PositionTypeDto positionTypeDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updatePositionTypeFromDto(PositionTypeDto dto, @MappingTarget position_type positionType);

    PositionTypeResponseDto toResponseDto(position_type positionType);
}
