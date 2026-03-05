package com.app.talentflow.Services.Requisition;

import com.app.talentflow.Repositories.RequisitionRepository;
import com.app.talentflow.dtos.requisition.RequisitionDto;
import com.app.talentflow.dtos.requisition.RequisitionResponseDto;
import com.app.talentflow.entities.Requisition;
import com.app.talentflow.mappers.RequisitionMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RequisitionServiceImpl implements RequisitionService {

    private final RequisitionRepository requisitionRepository;
    private final RequisitionMapper requisitionMapper;

    public RequisitionServiceImpl(RequisitionRepository requisitionRepository, RequisitionMapper requisitionMapper) {
        this.requisitionRepository = requisitionRepository;
        this.requisitionMapper = requisitionMapper;
    }

    @Override
    public RequisitionResponseDto createRequisition(RequisitionDto requisitionDto) {

        Requisition requisition = requisitionMapper.toEntity(requisitionDto);

        requisitionRepository.save(requisition);

        return requisitionMapper.toResponseDto(requisition);
    }

    @Override
    public RequisitionResponseDto updateRequisition(UUID requisitionId, RequisitionDto requisitionDto) {
        Requisition requisition = requisitionRepository.findById(requisitionId)
                .orElseThrow(() -> new RuntimeException("Requisition not found"));

        requisitionMapper.updateRequisitionFromDto(requisitionDto, requisition);

        requisitionRepository.save(requisition);

        return requisitionMapper.toResponseDto(requisition);
    }

    @Override
    public RequisitionResponseDto getRequisitionById(UUID requisitionId) {

        Requisition requisition = requisitionRepository.findById(requisitionId)
                .orElseThrow(() -> new RuntimeException("Requisition not found"));

        return requisitionMapper.toResponseDto(requisition);
    }

    @Override
    public void deleteRequisition(UUID requisitionId) {
        if (!requisitionRepository.existsById(requisitionId)){
            throw new RuntimeException("Requisition not found");
        }

        requisitionRepository.deleteById(requisitionId);
    }
}
