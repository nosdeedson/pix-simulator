package com.E3N.soap.mocks.fundsRecovery;

import com.E3N.dict.application.gateway.pix.PixInfoDto;
import com.E3N.test.fundsRecovery.ValidE2E;

import java.math.BigDecimal;

public final class SoapPixInfoMock {

    public static PixInfoDto pixInfoDtoMock(String rootTransactionId){
        return new PixInfoDto(
                "88756715838",
                "1S0B4Z6B000105",
                "123456",
                "654321",
                new BigDecimal("210"),
                new BigDecimal("199"),
                rootTransactionId
        );
    }
}
