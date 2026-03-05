package com.app.talentflow.mappers;

import com.app.talentflow.dtos.Credential.CredentialDto;
import com.app.talentflow.dtos.Credential.CredentialResponseDto;
import com.app.talentflow.entities.Credential;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CredentialMapper {

    //Create an entity from the DTO
    @Mapping(target = "id", ignore = true)
    Credential toEntity(CredentialDto credential);

    //Update an entity from the DTO
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCredentialFromDto(CredentialDto dto, @MappingTarget Credential credential);

    //Create a DTO from the entity
    CredentialResponseDto toResponseDto(Credential credential);

}
