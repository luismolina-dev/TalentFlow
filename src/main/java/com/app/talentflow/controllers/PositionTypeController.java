package com.app.talentflow.controllers;

import com.app.talentflow.Services.PositionType.PositionTypeService;
import com.app.talentflow.dtos.PositionType.PositionTypeDto;
import com.app.talentflow.dtos.PositionType.PositionTypeResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/position-type")
public class PositionTypeController {

    private final PositionTypeService positionTypeService;
    public PositionTypeController(PositionTypeService positionTypeService) {
        this.positionTypeService = positionTypeService;
    }

    @PostMapping("/")
    public ResponseEntity<PositionTypeResponseDto> createPositionType(@Valid @RequestBody PositionTypeDto positionTypeDto) {
        return new ResponseEntity<>(positionTypeService.createPositionType(positionTypeDto), HttpStatus.CREATED);
    }

    @PatchMapping("/{positionTypeId}")
    public ResponseEntity<PositionTypeResponseDto> updatePositionType(@Valid @PathVariable UUID positionTypeId, @RequestBody PositionTypeDto positionTypeDto) {
        return ResponseEntity.ok(positionTypeService.updatePositionType(positionTypeId, positionTypeDto));
    }

    @GetMapping("/{positionTypeId}")
    public ResponseEntity<PositionTypeResponseDto> getPositionTypeById(@PathVariable UUID positionTypeId) {
        return ResponseEntity.ok(positionTypeService.getPositionTypeById(positionTypeId));
    }

    @GetMapping("/")
    public ResponseEntity<List<PositionTypeResponseDto>> getAllPositionTypes() {
        return ResponseEntity.ok(positionTypeService.getAllPositionTypes());
    }

    @DeleteMapping("/{positionTypeId}")
    public ResponseEntity<Void> deletePositionType(@PathVariable UUID positionTypeId) {
        positionTypeService.deletePositionType(positionTypeId);
        return ResponseEntity.noContent().build();
    }
}
