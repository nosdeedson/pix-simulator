package com.E3N.pix.service.fundsRecovery;

import com.E3N.pix.domain.modules.fundsRecovery.FundsRecovery;

public class FundsRecoveryService {

    public static FundsRecovery create(final FundsRecoveryDto dto, final String trackingGraphParametersId) {
        return FundsRecovery.getInstance(
                dto.contactInformationDto().email(),
                dto.flowType(),
                dto.contactInformationDto().phone(),
                dto.rootTransactionId(),
                dto.situationType(),
                dto.reportDetails(),
                trackingGraphParametersId
        );
    }
}
