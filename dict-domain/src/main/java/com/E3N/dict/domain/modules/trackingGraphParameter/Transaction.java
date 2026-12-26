package com.E3N.dict.domain.modules.trackingGraphParameter;

import com.E3N.dict.domain.Entity;

import java.math.BigDecimal;
import java.time.Instant;

public class Transaction extends Entity {
    private final String e2e; // endToEndId
    private final String debitorAccountId;
    private final String creditorAccountId;
    private final BigDecimal amount;
    private BigDecimal refundableAmount;
    private final Instant settlementTime;

    private Transaction(
            String e2e,
            String debitorAccountId,
            String creditorAccountId,
            BigDecimal amount,
            Instant settlementTime
    ) {
        super();
        this.e2e = e2e;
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

    @Override
    protected void validate() {
        throw new RuntimeException("Not implemented.");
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

    public String getE2e() {
        return e2e;
    }
}
