package com.app.talentflow.controllers;

import com.app.talentflow.Services.Requisition.RequisitionService;
import com.app.talentflow.dtos.Requisition.RequisitionDto;
import com.app.talentflow.dtos.Requisition.RequisitionResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/requisitions")
public class RequisitionController {

    private final RequisitionService requisitionService;
    public RequisitionController(RequisitionService requisitionService) {
        this.requisitionService = requisitionService;
    }

    @PostMapping("/")
    public ResponseEntity<RequisitionResponseDto> createRequisition(@RequestBody RequisitionDto requisitionDto) {
        return new ResponseEntity<>(requisitionService.createRequisition(requisitionDto), HttpStatus.CREATED);
    }

    @PatchMapping("/{requisitionId}")
    public ResponseEntity<RequisitionResponseDto> updateRequisition(@PathVariable UUID requisitionId, @RequestBody RequisitionDto requisitionDto) {
        return ResponseEntity.ok(requisitionService.updateRequisition(requisitionId, requisitionDto));
    }

    @GetMapping("/{requisitionId}")
    public ResponseEntity<RequisitionResponseDto> getRequisitionById(@PathVariable UUID requisitionId) {
        return ResponseEntity.ok(requisitionService.getRequisitionById(requisitionId));
    }

    @DeleteMapping("/{requisitionId}")
    public ResponseEntity<Void> deleteRequisition(@PathVariable UUID requisitionId) {
        requisitionService.deleteRequisition(requisitionId);
        return ResponseEntity.noContent().build();
    }

}
