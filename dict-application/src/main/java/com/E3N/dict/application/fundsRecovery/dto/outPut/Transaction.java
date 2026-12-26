package com.E3N.dict.application.fundsRecovery.dto.outPut;

import java.math.BigDecimal;
import java.time.Instant;

public record Transaction(
        String id,
        String debtorAccountId,
        String creditorAccountId,
        BigDecimal amount,
        BigDecimal refundableAmount,
        Instant settlementTime
) {
}
