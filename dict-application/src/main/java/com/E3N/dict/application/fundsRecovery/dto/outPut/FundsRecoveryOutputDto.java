package com.E3N.dict.application.fundsRecovery.dto.outPut;

import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryStatus;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;

import java.time.Instant;

public record FundsRecoveryOutputDto(
        String rootTransactionId,
        SituationType situationType,
        String id,
        FundsRecoveryStatus status,
        String reporterParticipant,
        Instant createdTime,
        Instant lastModified,
        TrackingGraphOutputDto trackingGraph,
        String email,
        String phone
) {

    public static FundsRecoveryOutputDto getOutput(FundsRecovery fundsRecovery, TrackingGraphParameter graphParameter){
        return new FundsRecoveryOutputDto(
                fundsRecovery.getRootTransactionId(),
                fundsRecovery.getSituationType(),
                fundsRecovery.getId().toString(),
                fundsRecovery.getStatus(),
                fundsRecovery.getReporterParticipant(),
                fundsRecovery.getCreatedAt(),
                fundsRecovery.getUpdatedAt(),
                TrackingGraphOutputDto.getTrackingGraphOutputDto(graphParameter),
                fundsRecovery.getEmail(),
                fundsRecovery.getPhone()
        );
    }
}
