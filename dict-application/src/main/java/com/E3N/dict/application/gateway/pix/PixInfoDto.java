package com.E3N.dict.application.gateway.pix;

import java.math.BigDecimal;

public record PixInfoDto(
        String creditorDocument,
        String debtorDocument,
        String creditorAccountNumber,
        String debitorAccountNumber,
        BigDecimal amount,
        BigDecimal refundableAmount,
        String e2e
) {
}
