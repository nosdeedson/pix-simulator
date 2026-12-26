package com.E3N.dict.domain.modules.ownership.entryKey;

import com.E3N.dict.domain.Entity;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.domain.valueObject.key.Key;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.shared.utils.ValidateUUID;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class EntryKey extends Entity {

    private Instant creationDate;
    private Key key;
    private Reason reason;
    private UUID requestId;
    private final String correlationId;
    private final Instant responseTime;
    private final Instant keyOwnershipDate;

    private Notification notification;

    private EntryKey(
            final String key,
            final TypeKey type,
            final Reason reason,
            final String requestId
    ) {
        super();
        this.key = Key.getInstance(key, type);
        this.creationDate = Instant.now();
        this.reason = reason;
        this.requestId = ValidateUUID.isValid(requestId) ? UUID.fromString(requestId) : null;
        this.correlationId = UUID.randomUUID().toString().replace("-", "");
        this.responseTime = Instant.now();
        this.keyOwnershipDate = Instant.now();
        validate();
    }

    private EntryKey(
            final UUID id,
            final Instant createdAt,
            final Instant updatedAt,
            final Instant deletedAt,
            final String key,
            final TypeKey type,
            final Instant creationDate,
            final Reason reason,
            final String requestId,
            final String correlationId,
            final Instant responseTime,
            final Instant keyOwnershipDate
    ) {
        super(id, createdAt, updatedAt, deletedAt);
        this.key = Key.getInstance(key, type);
        this.creationDate = creationDate;
        this.reason = reason;
        this.requestId = UUID.fromString(requestId);
        this.correlationId = correlationId;
        this.responseTime = responseTime;
        this.keyOwnershipDate = keyOwnershipDate;
    }

    public static EntryKey getInstance(
            final String key,
            final TypeKey type,
            final Reason reason,
            final String requestId
    ) {
        return new EntryKey(key, type, reason, requestId);
    }

    public static EntryKey getInstance(
            final UUID id,
            final Instant createdAt,
            final Instant updatedAt,
            final Instant deletedAt,
            final String key,
            final TypeKey type,
            final Instant creationDate,
            final Reason reason,
            final String requestId,
            final String correlationId,
            final Instant responseTime,
            final Instant keyOwnershipDate
    ) {
        return new EntryKey(id, createdAt, updatedAt, deletedAt, key, type, creationDate, reason, requestId, correlationId, responseTime, keyOwnershipDate);
    }

    public boolean isEqual(String key) {
        return this.getKey().getKey().equals(key);
    }

    public boolean isInvalidUpdate(Reason reason) {
        if (this.getKey().getType().equals(TypeKey.EVP)
                && !(Reason.BRANCH_TRANSFER.equals(reason) || Reason.RECONCILIATION.equals(reason) || Reason.RFB_VALIDATION.equals(reason))
        ) {
            return true;
        }
        if (this.getKey().getType().equals(TypeKey.EVP)) return false;
        return !(!TypeKey.EVP.equals(this.getKey().getType()) &&
                (Reason.RFB_VALIDATION.equals(reason) || Reason.RECONCILIATION.equals(reason) || Reason.BRANCH_TRANSFER.equals(reason)
                        || Reason.USER_REQUESTED.equals(reason))
        );
    }

    public void delete(Reason reason) {
        this.setDeletedAt();
        this.reason = reason;
    }

    @Override
    protected void validate() {
        this.notification = Notification.create();
        this.notification = (Notification) new EntryKeyValidator(this).validate();
        if (this.notification.hasError()) {
            this.key = null;
            this.creationDate = null;
            this.reason = null;
            this.requestId = null;
        }
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public Key getKey() {
        return key;
    }

    public Reason getReason() {
        return reason;
    }

    public UUID getRequestId() {
        return requestId;
    }

    public Notification getNotification() {
        return notification;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public Instant getResponseTime() {
        return responseTime;
    }

    public Instant getKeyOwnershipDate() {
        return keyOwnershipDate;
    }
}
