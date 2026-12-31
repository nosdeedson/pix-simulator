package com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphInformation;

import com.E3N.dict.domain.modules.trackingGraphParameter.FundsRecoveryAccount;
import com.E3N.dict.infrastructure.GenericEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity(name = "AccountTrackingGraph")
@Table(name = "account_tracking_graph")
public class FundsRecoveryAccountJPAEntity extends GenericEntity {

    private String accountId;
    private String ownerId;
    private String participant;
    private Instant openingDate;

    public FundsRecoveryAccountJPAEntity() {
    }

    public FundsRecoveryAccountJPAEntity(String id, Instant createdAt, Instant updatedAt, Instant deletedAt, String accountId, String ownerId, String participant, Instant openingDate) {
        super(id, createdAt, updatedAt, deletedAt);
        this.accountId = accountId;
        this.ownerId = ownerId;
        this.participant = participant;
        this.openingDate = openingDate;
    }

    public static FundsRecoveryAccountJPAEntity from(FundsRecoveryAccount account){
        var entity = new FundsRecoveryAccountJPAEntity();
        entity.setId(account.getId().toString());
        entity.setCreatedAt(account.getCreatedAt());
        entity.setUpdatedAt(account.getUpdatedAt());
        entity.setDeletedAt(account.getDeletedAt());
        entity.accountId = account.getId().toString();
        entity.ownerId = account.getOwnerId();
        entity.participant = account.getParticipant();
        entity.openingDate = account.getOpeningDate();
        return entity;
    }

    public static FundsRecoveryAccount from(FundsRecoveryAccountJPAEntity jpaEntity){
        return FundsRecoveryAccount.getInstance(jpaEntity.getAccountId(), jpaEntity.getOwnerId(), jpaEntity.getParticipant(), jpaEntity.getOpeningDate());
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getParticipant() {
        return participant;
    }

    public void setParticipant(String participant) {
        this.participant = participant;
    }

    public Instant getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(Instant openingDate) {
        this.openingDate = openingDate;
    }
}
