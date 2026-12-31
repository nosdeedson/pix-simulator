package com.E3N.dict.domain.mocks.fundsRecovery;

import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.test.Owner.RandomParticipant;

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
            String reportDetails
    ) {
       return FundsRecovery.getInstance(
               email, flowType, phone, e2e, situationType, reportDetails, RandomParticipant.getParticipant()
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
