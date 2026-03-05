package com.app.talentflow.mappers;

import com.app.talentflow.dtos.Requisition.RequisitionDto;
import com.app.talentflow.dtos.Requisition.RequisitionResponseDto;
import com.app.talentflow.entities.Requisition;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface RequisitionMapper {
    @Mapping(target = "id", ignore = true)
    Requisition toEntity(RequisitionDto requisitionDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateRequisitionFromDto(RequisitionDto dto, @MappingTarget Requisition requisition);

    RequisitionResponseDto toResponseDto(Requisition requisition);
}
