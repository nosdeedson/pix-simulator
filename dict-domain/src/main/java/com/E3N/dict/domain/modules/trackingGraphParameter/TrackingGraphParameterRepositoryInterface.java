package com.E3N.dict.domain.modules.trackingGraphParameter;

import com.E3N.dict.domain.repository.CRUDRepositoryInterface;

import java.util.Optional;

public interface TrackingGraphParameterRepositoryInterface extends CRUDRepositoryInterface<TrackingGraphParameter> {
    TrackingGraphParameter findByFundsRecoveryId(String fundsRecoveryId);
}
