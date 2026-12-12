package com.E3N.pix.service.fundsRecovery;

public record TrackingGraphParametersDto(
        Integer minTransactionAmount,
        Integer maxTransactions,
        String hopWindow,
        Integer maxHops
) {
}
