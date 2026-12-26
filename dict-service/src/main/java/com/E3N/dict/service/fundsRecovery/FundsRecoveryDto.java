package com.E3N.dict.service.fundsRecovery;

import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;

public record FundsRecoveryDto(
        String participant,
        FlowType flowType,
        String rootTransactionId,
        SituationType situationType,
        String reportDetails,
        ContactInformationDto contactInformationDto,
        TrackingGraphParametersDto trackingGraph
) {
}
