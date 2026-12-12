package com.E3N.pix.application.fundsRecovery.dto;

import com.E3N.pix.domain.modules.fundsRecovery.SituationType;
import com.E3N.pix.domain.modules.fundsRecovery.FlowType;
import com.E3N.pix.service.fundsRecovery.ContactInformationDto;
import com.E3N.pix.service.fundsRecovery.FundsRecoveryDto;
import com.E3N.pix.service.fundsRecovery.TrackingGraphParametersDto;

public record CreateFundsRecoveryDto(
        String participant,
        FlowType flowType,
        String rootTransactionId,
        SituationType situationType,
        String reportDetails,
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
