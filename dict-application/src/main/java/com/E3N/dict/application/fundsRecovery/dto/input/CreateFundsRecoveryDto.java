package com.E3N.dict.application.fundsRecovery.dto.input;

import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.service.fundsRecovery.FundsRecoveryDto;

public record CreateFundsRecoveryDto(
        String participant,
        FlowType flowType,
        String rootTransactionId,
        SituationType situationType,
        String reportDetails,
        String hopWindow,
        CreateContactInformationDto contactInformationDto,
        CreateTrackingGraphParametersDto trackingGraph
) {

    public FundsRecoveryDto toFundsRecoveryDto() {
        return new  FundsRecoveryDto(
                this.participant,
                this.flowType,
                this.rootTransactionId,
                this.situationType,
                this.reportDetails,
                this.contactInformationDto.toDto(),
                this.trackingGraph.toDto()
        );
    }
}
