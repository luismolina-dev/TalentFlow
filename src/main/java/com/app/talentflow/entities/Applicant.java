package com.app.talentflow.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private Requisition requisition;

    private Boolean hrInterview;

    private String hrObservations;

    private Boolean requesterInterview;

    private String requesterObservations;

    private Boolean status;

    private String resume;
}
