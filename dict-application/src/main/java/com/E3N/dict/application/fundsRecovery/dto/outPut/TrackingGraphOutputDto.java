package com.E3N.dict.application.fundsRecovery.dto.outPut;

import java.util.List;

public record TrackingGraphOutputDto(
        Integer minTransactionAmount,
        Integer maxTransactions,
        String hopWindow,
        Integer maxHops,
        List<Person> persons,
        List<Account> accounts,
        List<Transaction> transactions
) {
}
