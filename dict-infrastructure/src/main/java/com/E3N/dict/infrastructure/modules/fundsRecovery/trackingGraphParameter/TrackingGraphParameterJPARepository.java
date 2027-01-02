package com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphParameter;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TrackingGraphParameterJPARepository extends JpaRepository<TrackingGraphParameterJPAEntity, String> {

    Optional<TrackingGraphParameterJPAEntity> findByFundsRecoveryId(@Param("fundsRecoveryId") String fundsRecoveryId);
}
