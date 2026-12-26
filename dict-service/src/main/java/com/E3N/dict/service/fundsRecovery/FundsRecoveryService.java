package com.E3N.dict.service.fundsRecovery;

import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;

public class FundsRecoveryService {

    public static FundsRecovery create(final FundsRecoveryDto dto) {
        return FundsRecovery.getInstance(
                dto.contactInformationDto().email(),
                dto.flowType(),
                dto.contactInformationDto().phone(),
                dto.rootTransactionId(),
                dto.situationType(),
                dto.reportDetails()
        );
    }
}
