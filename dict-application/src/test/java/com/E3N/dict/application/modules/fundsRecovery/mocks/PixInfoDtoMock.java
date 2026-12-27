package com.E3N.dict.application.modules.fundsRecovery.mocks;

import com.E3N.dict.application.gateway.pix.PixInfoDto;
import com.E3N.test.Owner.RandomAccountMock;
import com.E3N.test.Owner.RandomCNPJMock;
import com.E3N.test.Owner.RandomCpfMock;
import com.E3N.test.fundsRecovery.ValidE2E;

import java.math.BigDecimal;

public final class PixInfoDtoMock {

    public static PixInfoDto getPixInfo(
            String creditorDocument,
            String debtorDocument,
            String creditorAccountNumber,
            String debtorAccountNumber,
            String e2e
    ){
        return new PixInfoDto(
                creditorDocument,
                debtorDocument,
                creditorAccountNumber,
                debtorAccountNumber,
                BigDecimal.TEN,
                new BigDecimal("9"),
                e2e
        );
    }
}
