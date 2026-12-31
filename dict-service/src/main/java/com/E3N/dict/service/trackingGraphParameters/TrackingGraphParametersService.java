package com.E3N.dict.service.trackingGraphParameters;

import com.E3N.dict.domain.modules.ownership.owner.Owner;
import com.E3N.dict.domain.modules.trackingGraphParameter.FundsRecoveryAccount;
import com.E3N.dict.domain.modules.trackingGraphParameter.Person;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.domain.modules.trackingGraphParameter.Transaction;
import com.E3N.dict.service.fundsRecovery.TrackingGraphParametersDto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class TrackingGraphParametersService {

    public static TrackingGraphParameter create(TrackingGraphParametersDto dto, String fundsRecoveryId){
        return TrackingGraphParameter.getInstance(
                BigDecimal.valueOf(dto.minTransactionAmount()),
                dto.maxTransactions(),
                dto.hopWindow(),
                dto.maxHops(),
                fundsRecoveryId
        );
    }

    public static FundsRecoveryAccount createAccount(Owner owner, final String accountNumber){
        var acc = owner.getAccounts().stream().filter(it -> it.getNumber().getNumber().equals(accountNumber))
                    .findFirst();
        return acc.map(account -> FundsRecoveryAccount.getInstance(account.getId().toString(), owner.getId().toString(),
                account.getParticipant().getParticipant(), account.getOpeningDate())).orElse(null);
    }

    public static Person createPerson(Owner owner){
        return Person.getInstance(owner.getId().toString(), owner.getType());
    }

    public static Transaction createTransaction(
            Owner debitor,
            Owner creditor,
            String e2e,
            BigDecimal amount,
            BigDecimal refundableAmount,
            String pixAccountNumberDebtor,
            String pixAccountNumberCreditor
    ){
        return Transaction.getInstance(
                e2e,
                getAccountId(debitor, pixAccountNumberDebtor),
                getAccountId(creditor, pixAccountNumberCreditor),
                amount,
                Instant.now().plus(7, ChronoUnit.DAYS)
        );
    }

    private static String getAccountId(Owner owner, String accountNumber){
        var account =  owner.getAccounts()
                .stream()
                .filter(it -> it.getNumber().getNumber().equals(accountNumber))
                .findFirst().orElse(null);
        return account == null ? null : account.getNumber().getNumber();
    }
}
