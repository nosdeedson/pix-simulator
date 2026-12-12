package com.E3N.pix.domain.mocks.fundsRecovery;

import com.E3N.pix.domain.modules.fundsRecovery.FlowType;
import com.E3N.pix.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.pix.domain.modules.fundsRecovery.SituationType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class FundsRecoveryMock {

    final static String ISPB = "12345678";

    public static FundsRecovery fundsRecoveryMock(
            String email,
            FlowType flowType,
            String phone,
            String e2e,
            SituationType situationType,
            String reportDetails,
            String trackingGraphParametersId
    ) {
       return FundsRecovery.getInstance(
               email, flowType, phone, e2e, situationType, reportDetails, trackingGraphParametersId
       );
    }

    public static String getInvalidE2E( ) {
        return "I" + ISPB + "12345JJJJJJJJ";
    }

    public static String getEndToEndId(){
        var formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
        var time = LocalDateTime.now().format(formatter);
        return "E" + ISPB + time + randomId();
    }

    private static String randomId(){
        return UUID.randomUUID().toString().replace("-", "")
                .substring(0, 11);
    }
}
