package com.E3N.pix.infrastructure.modules.fundsRecovery.trackingGraphParameter;

import com.E3N.pix.domain.modules.trackingGraphParameter.FlowType;
import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.pix.infrastructure.GenericEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity(name = "TrackingGraphParameter")
@Table(name = "tracking_graph_parameter")
public class TrackingGraphParameterJPAEntity extends GenericEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "flow_type", nullable = false)
    private FlowType flowType;

    @Column(name = "min_transactionAmount", nullable = false)
    private BigDecimal minTransactionAmount;

    @Column(name = "max_transactions", nullable = false)
    private Integer maxTransactions;

    @Column(name = "max_hops", nullable = false)
    private Integer maxHops;

    @Column(name = "hop_window", nullable = false)
    private String hopWindow;

    public TrackingGraphParameterJPAEntity() {
    }

    public static TrackingGraphParameterJPAEntity from(TrackingGraphParameter tracking){
        var tgp = new TrackingGraphParameterJPAEntity();
        tgp.setId(tracking.getId().toString());
        tgp.setCreatedAt(tracking.getCreatedAt());
        tgp.setUpdatedAt(tracking.getUpdatedAt());
        tgp.setDeletedAt(tracking.getDeletedAt());
        tgp.flowType = tracking.getFlowType();
        tgp.maxHops = tracking.getMaxHops();
        tgp.maxTransactions = tracking.getMaxTransactions();
        tgp.minTransactionAmount = tracking.getMinTransactionAmount();
        tgp.hopWindow = tracking.getHopWindow();
        return tgp;
    }

    public static TrackingGraphParameter toDomain(TrackingGraphParameterJPAEntity jpaEntity){
        return TrackingGraphParameter.getInstance(
                UUID.fromString(jpaEntity.getId()),
                jpaEntity.getCreatedAt(),
                jpaEntity.getUpdatedAt(),
                jpaEntity.getDeletedAt(),
                jpaEntity.getFlowType(),
                jpaEntity.getMinTransactionAmount(),
                jpaEntity.getMaxTransactions(),
                jpaEntity.getHopWindow(),
                jpaEntity.getMaxHops()
        );
    }

    public FlowType getFlowType() {
        return flowType;
    }

    public void setFlowType(FlowType flowType) {
        this.flowType = flowType;
    }

    public BigDecimal getMinTransactionAmount() {
        return minTransactionAmount;
    }

    public void setMinTransactionAmount(BigDecimal minTransactionAmount) {
        this.minTransactionAmount = minTransactionAmount;
    }

    public Integer getMaxTransactions() {
        return maxTransactions;
    }

    public void setMaxTransactions(Integer maxTransactions) {
        this.maxTransactions = maxTransactions;
    }

    public Integer getMaxHops() {
        return maxHops;
    }

    public void setMaxHops(Integer maxHops) {
        this.maxHops = maxHops;
    }

    public String getHopWindow() {
        return hopWindow;
    }

    public void setHopWindow(String hopWindow) {
        this.hopWindow = hopWindow;
    }
}
