package com.E3N.dict.application.fundsRecovery.dto.outPut;

import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryStatus;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;

import java.time.Instant;

public record FundsRecoveryOutputDto(
        String rootTransactionId,
        SituationType situationType,
        String id,
        FundsRecoveryStatus status,
        String reporterParticipant,
        Instant createdTime,
        Instant lastModified,
        TrackingGraphOutputDto trackingGraph
) {
}
