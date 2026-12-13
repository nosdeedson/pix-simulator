package com.E3N.pix.infrastructure.modules.fundsRecovery.trackingGraphInformation;

import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.pix.domain.modules.trackingGraphParameter.Transaction;
import com.E3N.pix.infrastructure.GenericEntity;

import java.math.BigDecimal;
import java.time.Instant;

public class TransactionJPAEntity extends GenericEntity {

    private String rootTransactionId; // e2e
    private String debitorAccountId;
    private String creditorAccountId;
    private BigDecimal amount;
    private BigDecimal refundableAmount;
    private Instant settlementTime;

    public TransactionJPAEntity() {
    }

    public TransactionJPAEntity(String id, Instant createdAt, Instant updatedAt, Instant deletedAt, String rootTransactionId, String debitorAccountId, String creditorAccountId, BigDecimal amount, BigDecimal refundableAmount, Instant settlementTime) {
        super(id, createdAt, updatedAt, deletedAt);
        this.rootTransactionId = rootTransactionId;
        this.debitorAccountId = debitorAccountId;
        this.creditorAccountId = creditorAccountId;
        this.amount = amount;
        this.refundableAmount = refundableAmount;
        this.settlementTime = settlementTime;
    }

    public static TransactionJPAEntity fron(Transaction transaction){
        var entity = new TransactionJPAEntity();
        entity.rootTransactionId = transaction.getId();
        return entity;
    }

    public String getRootTransactionId() {
        return rootTransactionId;
    }

    public void setRootTransactionId(String rootTransactionId) {
        this.rootTransactionId = rootTransactionId;
    }

    public String getDebitorAccountId() {
        return debitorAccountId;
    }

    public void setDebitorAccountId(String debitorAccountId) {
        this.debitorAccountId = debitorAccountId;
    }

    public String getCreditorAccountId() {
        return creditorAccountId;
    }

    public void setCreditorAccountId(String creditorAccountId) {
        this.creditorAccountId = creditorAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getRefundableAmount() {
        return refundableAmount;
    }

    public void setRefundableAmount(BigDecimal refundableAmount) {
        this.refundableAmount = refundableAmount;
    }

    public Instant getSettlementTime() {
        return settlementTime;
    }

    public void setSettlementTime(Instant settlementTime) {
        this.settlementTime = settlementTime;
    }
}
