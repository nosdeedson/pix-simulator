package com.E3N.dict.application.modules.fundsRecovery.mocks;

import com.E3N.dict.application.gateway.pix.PixInfoDto;
import com.E3N.dict.domain.modules.ownership.owner.Owner;
import com.E3N.dict.domain.modules.trackingGraphParameter.Account;
import com.E3N.dict.domain.modules.trackingGraphParameter.Person;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.domain.modules.trackingGraphParameter.Transaction;
import com.E3N.dict.service.fundsRecovery.FundsRecoveryDto;
import com.E3N.dict.service.fundsRecovery.TrackingGraphParametersDto;

import java.math.BigDecimal;
import java.time.Instant;

public final class TrackingGraphParametersMock {

    public static TrackingGraphParametersDto getTrackingParameterDto() {
        return new TrackingGraphParametersDto(
                200,
                5,
                "PT24H",
                2
        );
    }

    public static TrackingGraphParameter getTrackingGraphParameter(
            TrackingGraphParametersDto dto,
            PixInfoDto pix,
            Owner creditor,
            Owner debtor,
            String fundsRecoveryId
    ) {
        var t = TrackingGraphParameter.getInstance(
                new BigDecimal(dto.minTransactionAmount()),
                dto.maxTransactions(),
                dto.hopWindow(),
                dto.maxHops(),
                fundsRecoveryId
        );
        t.addTransaction(getTransaction(pix, debtor, creditor));
        t.addAccount(getAccount(debtor));
        t.addPerson(getPerson(debtor));
        return t;
    }

    private static Person getPerson(Owner owner){
        return Person.getInstance(owner.getId().toString(), owner.getType());
    }

    private static Account getAccount(Owner owner){
        return Account.getInstance(
          owner.getAccounts().getFirst().getId().toString(),
          owner.getId().toString(),
          owner.getAccounts().getFirst().getParticipant().getParticipant(),
          owner.getAccounts().getFirst().getOpeningDate()
        );
    }

    private static Transaction getTransaction(PixInfoDto pix, Owner debtor, Owner creditor ){
        return Transaction.getInstance(
                pix.e2e(),
                debtor.getAccounts().getFirst().getId().toString(),
                creditor.getAccounts().getFirst().getId().toString(),
                pix.amount(),
                Instant.now()
        );
    }
}
