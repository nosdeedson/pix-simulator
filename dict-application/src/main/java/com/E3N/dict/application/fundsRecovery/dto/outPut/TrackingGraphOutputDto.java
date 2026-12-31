package com.E3N.dict.application.fundsRecovery.dto.outPut;

import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;

import java.util.List;

public record TrackingGraphOutputDto(
        Integer minTransactionAmount,
        Integer maxTransactions,
        String hopWindow,
        Integer maxHops,
        List<Person> persons,
        List<FundsRecoveryAccount> accounts,
        List<Transaction> transactions
) {

    public static TrackingGraphOutputDto getTrackingGraphOutputDto(TrackingGraphParameter tgp){
        if (tgp == null) return null;
        return new TrackingGraphOutputDto(
                tgp.getMinTransactionAmount().intValue(),
                tgp.getMaxTransactions(),
                tgp.getHopWindow(),
                tgp.getMaxHops(),
                tgp.getPersons().stream().map(it -> new Person(it.getId().toString(), it.getTypePerson())).toList(),
                FundsRecoveryAccount.getAccount(tgp.getAccounts()),
                Transaction.getTransaction(tgp.getTransactions())
        );
    }
}
