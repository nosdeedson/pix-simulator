package com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphInformation;

import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.domain.modules.trackingGraphParameter.Transaction;
import com.E3N.dict.infrastructure.GenericEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;

@Entity(name = "Transaction")
@Table(name = "transaction")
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

    public static TransactionJPAEntity from(Transaction transaction){
        var entity = new TransactionJPAEntity();
        entity.setId(transaction.getId().toString());
        entity.setCreatedAt(transaction.getCreatedAt());
        entity.setUpdatedAt(transaction.getUpdatedAt());
        entity.setDeletedAt(transaction.getDeletedAt());
        entity.rootTransactionId = transaction.getE2e();
        entity.amount = transaction.getAmount();
        entity.creditorAccountId = transaction.getCreditorAccountId();
        entity.debitorAccountId = transaction.getDebitorAccountId();
        entity.refundableAmount = transaction.getRefundableAmount();
        entity.settlementTime = transaction.getSettlementTime();
        return entity;
    }

    public static Transaction from(TransactionJPAEntity jpaEntity){
        return Transaction.getInstance(
                jpaEntity.getId(),
                jpaEntity.getDebitorAccountId(),
                jpaEntity.getCreditorAccountId(),
                jpaEntity.getAmount(),
                jpaEntity.settlementTime
        );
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
