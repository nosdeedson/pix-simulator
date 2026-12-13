package com.E3N.pix.domain.modules.trackingGraphParameter;

import java.math.BigDecimal;
import java.time.Instant;

public class Transaction {
    private final String id;
    private final String debitorAccountId;
    private final String creditorAccountId;
    private final BigDecimal amount;
    private BigDecimal refundableAmount;
    private final Instant settlementTime;

    private Transaction(
            String id,
            String debitorAccountId,
            String creditorAccountId,
            BigDecimal amount,
            Instant settlementTime
    ) {
        this.id = id;
        this.debitorAccountId = debitorAccountId;
        this.creditorAccountId = creditorAccountId;
        this.amount = amount;
        this.settlementTime = settlementTime;
    }

    public static Transaction getInstance(
            String id,
            String debitorAccountId,
            String creditorAccountId,
            BigDecimal amount,
            Instant settlementTime
    ){
        return new Transaction(id, debitorAccountId, creditorAccountId, amount, settlementTime);
    }

    public void setRefundableAmount(BigDecimal refundableAmount){
        this.refundableAmount = refundableAmount;
    }

    public String getId() {
        return id;
    }

    public String getDebitorAccountId() {
        return debitorAccountId;
    }

    public String getCreditorAccountId() {
        return creditorAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getRefundableAmount() {
        return refundableAmount;
    }

    public Instant getSettlementTime() {
        return settlementTime;
    }
}
