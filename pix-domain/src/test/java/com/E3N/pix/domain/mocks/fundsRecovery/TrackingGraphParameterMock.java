package com.E3N.pix.domain.mocks.fundsRecovery;


import com.E3N.pix.domain.modules.trackingGraphParameter.FlowType;
import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;

import java.math.BigDecimal;

public class TrackingGraphParameterMock {

    public static TrackingGraphParameter getTrackingGraphParameterMock(
            int minTransactionAmount, int maxTransaction, int maxDepth, String timeResolution
    ){
        return TrackingGraphParameter.getInstance(
                FlowType.AUTOMATED,
                BigDecimal.valueOf(minTransactionAmount),
                maxTransaction,
                timeResolution,
                maxDepth
        );
    }
}
