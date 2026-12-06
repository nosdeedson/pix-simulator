package com.E3N.pix.domain.modules.trackingGraphParameter;

import com.E3N.pix.domain.Entity;
import com.E3N.pix.domain.validation.Notification;

import java.math.BigDecimal;

public class TrackingGraphParameter extends Entity {

    private FlowType flowType;
    private BigDecimal minTransactionAmount;
    private Integer maxTransactions;
    private String hopWindow;
    private Integer maxHops;
    private Notification notification;

    private TrackingGraphParameter(
            FlowType flowType,
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops
    ) {
        this.flowType = flowType;
        this.minTransactionAmount = minTransactionAmount;
        this.maxTransactions = maxTransactions;
        this.hopWindow = hopWindow;
        this.maxHops = maxHops;
        validate();
    }

    public static TrackingGraphParameter getInstance(
            FlowType flowType,
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops
    ) {
        return new TrackingGraphParameter(
                flowType,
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
            flowType = null;
            minTransactionAmount = null;
            maxTransactions = null;
            hopWindow = null;
            maxHops = null;
        }
    }

    public FlowType getFlowType() {
        return flowType;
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
