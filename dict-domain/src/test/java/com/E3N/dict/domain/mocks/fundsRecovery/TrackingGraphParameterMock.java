package com.E3N.dict.domain.mocks.fundsRecovery;


import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.domain.shared.TypePerson;

import java.math.BigDecimal;
import java.util.UUID;

public class TrackingGraphParameterMock {

    public static TrackingGraphParameter getTrackingGraphParameterMock(
            int minTransactionAmount, int maxTransaction, int maxDepth, String timeResolution
    ){
        return TrackingGraphParameter.getInstance(
                BigDecimal.valueOf(minTransactionAmount),
                maxTransaction,
                timeResolution,
                maxDepth,
                UUID.randomUUID().toString()
        );
    }
}
