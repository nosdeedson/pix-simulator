package com.E3N.pix.service.trackingGraphParameters;

import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.pix.service.fundsRecovery.TrackingGraphParametersDto;

import java.math.BigDecimal;
import java.util.UUID;

public class TrackingGraphParametersService {

    public static TrackingGraphParameter create(TrackingGraphParametersDto dto){
        return TrackingGraphParameter.getInstance(
                BigDecimal.valueOf(dto.minTransactionAmount()),
                dto.maxTransactions(),
                dto.hopWindow(),
                dto.maxHops(),
                UUID.randomUUID().toString()
        );
    }
}
