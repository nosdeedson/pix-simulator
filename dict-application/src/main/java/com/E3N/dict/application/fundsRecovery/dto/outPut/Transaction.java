package com.E3N.dict.application.fundsRecovery.dto.outPut;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public record Transaction(
        String id,
        String debtorAccountId,
        String creditorAccountId,
        BigDecimal amount,
        BigDecimal refundableAmount,
        Instant settlementTime
) {

    public static List<Transaction> getTransaction(List<com.E3N.dict.domain.modules.trackingGraphParameter.Transaction> transactions){
        var list = new ArrayList<Transaction>();
        transactions.forEach(it -> {
            var t = new Transaction(it.getE2e(), it.getDebitorAccountId(), it.getCreditorAccountId(), it.getAmount(), it.getRefundableAmount(), it.getSettlementTime());
            list.add(t);
        });
        return list;
    }
}
