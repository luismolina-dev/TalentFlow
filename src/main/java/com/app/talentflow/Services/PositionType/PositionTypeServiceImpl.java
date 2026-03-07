package com.app.talentflow.Services.PositionType;

import com.app.talentflow.Repositories.PositionTypeRepository;
import com.app.talentflow.dtos.PositionType.PositionTypeDto;
import com.app.talentflow.dtos.PositionType.PositionTypeResponseDto;
import com.app.talentflow.entities.PositionType;
import com.app.talentflow.exceptions.ResourceNotFound;
import com.app.talentflow.mappers.PositionTypeMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PositionTypeServiceImpl implements PositionTypeService{

    private final PositionTypeRepository positionTypeRepository;
    private final PositionTypeMapper positionTypeMapper;

    public PositionTypeServiceImpl(PositionTypeRepository positionTypeRepository, PositionTypeMapper positionTypeMapper) {
        this.positionTypeRepository = positionTypeRepository;
        this.positionTypeMapper = positionTypeMapper;
    }

    @Override
    public PositionTypeResponseDto createPositionType(PositionTypeDto positionTypeDto) {

        PositionType position = positionTypeMapper.toEntity(positionTypeDto);

        PositionType createdPosition = positionTypeRepository.save(position);

        return positionTypeMapper.toResponseDto(createdPosition);
    }

    @Override
    public PositionTypeResponseDto updatePositionType(UUID id, PositionTypeDto positionTypeDto) {

        PositionType positionType = positionTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Position type with id " + id + " not found"));

        positionTypeMapper.updatePositionTypeFromDto(positionTypeDto, positionType);

        PositionType updatedPosition = positionTypeRepository.save(positionType);

        return positionTypeMapper.toResponseDto(updatedPosition);
    }

    @Override
    public PositionTypeResponseDto getPositionTypeById(UUID id) {
        PositionType positionType = positionTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Position type with id " + id + " not found"));

        return positionTypeMapper.toResponseDto(positionType);
    }

    @Override
    public List<PositionTypeResponseDto> getAllPositionTypes() {
        return positionTypeRepository.findAll().stream().map(positionTypeMapper::toResponseDto).toList();
    }

    @Override
    public void deletePositionType(UUID id) {
        if (!positionTypeRepository.existsById(id)){
            throw new ResourceNotFound("Position type with id " + id + " not found");
        }

        positionTypeRepository.deleteById(id);
    }
}
