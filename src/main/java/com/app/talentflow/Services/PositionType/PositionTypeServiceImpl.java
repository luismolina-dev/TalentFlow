package com.app.talentflow.Services.PositionType;

import com.app.talentflow.Repositories.PositionTypeRepository;
import com.app.talentflow.dtos.PositionType.PositionTypeDto;
import com.app.talentflow.dtos.PositionType.PositionTypeResponseDto;
import com.app.talentflow.entities.position_type;
import com.app.talentflow.mappers.PositionTypeMapper;
import org.springframework.stereotype.Service;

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
        position_type position = positionTypeMapper.toEntity(positionTypeDto);

        position_type createdPosition = positionTypeRepository.save(position);

        return positionTypeMapper.toResponseDto(createdPosition);
    }

    @Override
    public PositionTypeResponseDto updatePositionType(UUID id, PositionTypeDto positionTypeDto) {

        position_type positionType = positionTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Position type not found"));

        positionTypeMapper.updatePositionTypeFromDto(positionTypeDto, positionType);

        position_type updatedPosition = positionTypeRepository.save(positionType);

        return positionTypeMapper.toResponseDto(updatedPosition);
    }

    @Override
    public PositionTypeResponseDto getPositionTypeById(UUID id) {
        position_type positionType = positionTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Position type not found"));

        return positionTypeMapper.toResponseDto(positionType);
    }

    @Override
    public void deletePositionType(UUID id) {
        if (!positionTypeRepository.existsById(id)){
            throw new RuntimeException("Position type not found");
        }

        positionTypeRepository.deleteById(id);
    }
}
