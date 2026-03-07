package com.app.talentflow.mappers;

import com.app.talentflow.dtos.Applicant.ApplicantDto;
import com.app.talentflow.dtos.Applicant.ApplicantResponseDto;
import com.app.talentflow.entities.Applicant;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ApplicantMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "requisition", ignore = true)
    Applicant toEntity(ApplicantDto applicantDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "requisition", ignore = true)
    void updateApplicantFromDto(ApplicantDto applicantDto, @MappingTarget Applicant applicant);

    @Mapping(source = "requisition.id", target = "requisitionId")
    ApplicantResponseDto toRespondDto(Applicant applicant);
}
