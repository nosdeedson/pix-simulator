package com.E3N.pix.domain.modules.trackingGraphParameter;

import com.E3N.pix.domain.Entity;
import com.E3N.pix.domain.modules.fundsRecovery.FlowType;
import com.E3N.pix.domain.validation.Notification;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class TrackingGraphParameter extends Entity {

    private BigDecimal minTransactionAmount;
    private Integer maxTransactions;
    private String hopWindow;
    private Integer maxHops;
    private Notification notification;

    private TrackingGraphParameter(
            UUID id,
            Instant createdAt,
            Instant updatedAt,
            Instant deletedAt,
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops
    ) {
        super(id, createdAt, updatedAt, deletedAt);
        this.minTransactionAmount = minTransactionAmount;
        this.maxTransactions = maxTransactions;
        this.hopWindow = hopWindow;
        this.maxHops = maxHops;
    }

    private TrackingGraphParameter(
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops
    ) {
        this.minTransactionAmount = minTransactionAmount;
        this.maxTransactions = maxTransactions;
        this.hopWindow = hopWindow;
        this.maxHops = maxHops;
        validate();
    }

    public static TrackingGraphParameter getInstance(
            UUID id,
            Instant createdAt,
            Instant updatedAt,
            Instant deletedAt,
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops
    ) {
        return new TrackingGraphParameter(
                id,
                createdAt,
                updatedAt,
                deletedAt,
                minTransactionAmount,
                maxTransactions,
                hopWindow,
                maxHops
        );
    }

    public static TrackingGraphParameter getInstance(
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops
    ) {
        return new TrackingGraphParameter(
                minTransactionAmount,
                maxTransactions,
                hopWindow,
                maxHops
        );
    }

    @Override
    protected void validate() {
        this.notification = Notification.create();
        this.notification = (Notification) new TrackingGraphParameterValidator(this).validate();
        if (this.notification.hasError()){
            minTransactionAmount = null;
            maxTransactions = null;
            hopWindow = null;
            maxHops = null;
        }
    }

    public BigDecimal getMinTransactionAmount() {
        return minTransactionAmount;
    }

    public Integer getMaxTransactions() {
        return maxTransactions;
    }

    public String getHopWindow() {
        return hopWindow;
    }

    public Integer getMaxHops() {
        return maxHops;
    }

    public Notification getNotification() {
        return notification;
    }
}
