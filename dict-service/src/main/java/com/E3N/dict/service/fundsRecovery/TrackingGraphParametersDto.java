package com.E3N.dict.service.fundsRecovery;

public record TrackingGraphParametersDto(
        Integer minTransactionAmount,
        Integer maxTransactions,
        String hopWindow,
        Integer maxHops
) {
}
