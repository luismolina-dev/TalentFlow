package com.app.talentflow.Repositories;

import com.app.talentflow.entities.position_type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PositionTypeRepository extends JpaRepository<position_type, UUID> {
}
