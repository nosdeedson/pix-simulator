package com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphParameter;

import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.infrastructure.GenericEntity;
import com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphInformation.FundsRecoveryAccountJPAEntity;
import com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphInformation.PersonJPAEntity;
import com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphInformation.TransactionJPAEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "TrackingGraphParameter")
@Table(name = "tracking_graph_parameter")
public class TrackingGraphParameterJPAEntity extends GenericEntity {

    @Column(name = "min_transactionAmount", nullable = false)
    private BigDecimal minTransactionAmount;

    @Column(name = "max_transactions", nullable = false)
    private Integer maxTransactions;

    @Column(name = "max_hops", nullable = false)
    private Integer maxHops;

    @Column(name = "hop_window", nullable = false)
    private String hopWindow;

    @Column(name = "funds_recovery_id", nullable = false, unique = true)
    private String fundsRecoveryId;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "tracking_graph_id")
    private List<PersonJPAEntity> persons;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "tracking_graph_id")
    private List<FundsRecoveryAccountJPAEntity> accounts;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "tracking_graph_id")
    private List<TransactionJPAEntity> transactions;

    public TrackingGraphParameterJPAEntity() {
    }

    public static TrackingGraphParameterJPAEntity from(TrackingGraphParameter tracking) {
        var tgp = new TrackingGraphParameterJPAEntity();
        tgp.setId(tracking.getId().toString());
        tgp.setCreatedAt(tracking.getCreatedAt());
        tgp.setUpdatedAt(tracking.getUpdatedAt());
        tgp.setDeletedAt(tracking.getDeletedAt());
        tgp.maxHops = tracking.getMaxHops();
        tgp.maxTransactions = tracking.getMaxTransactions();
        tgp.minTransactionAmount = tracking.getMinTransactionAmount();
        tgp.hopWindow = tracking.getHopWindow();
        tgp.fundsRecoveryId = tracking.getFundsRecoveryId();
        if (tracking.getAccounts() != null){
            if (tgp.getAccounts() == null) tgp.accounts = new ArrayList<>();
            var accountJPAEntities  = tracking.getAccounts().stream().map(FundsRecoveryAccountJPAEntity::from).toList();
            tgp.setAccounts(accountJPAEntities);
        }
        if (tracking.getPersons() != null){
            if (tgp.getPersons() == null) tgp.persons = new ArrayList<>();
            var persons = tracking.getPersons().stream().map(PersonJPAEntity::from).toList();
            tgp.setPersons(persons);
        }
        if (tracking.getTransactions() != null){
            if (tgp.getTransactions() == null) tgp.transactions = new ArrayList<>();
            var transactions = tracking.getTransactions().stream().map(TransactionJPAEntity::from).toList();
            tgp.setTransactions(transactions);
        }
        return tgp;
    }

    public static TrackingGraphParameter from(TrackingGraphParameterJPAEntity jpaEntity) {
        var graph = TrackingGraphParameter.getInstance(
                UUID.fromString(jpaEntity.getId()),
                jpaEntity.getCreatedAt(),
                jpaEntity.getUpdatedAt(),
                jpaEntity.getDeletedAt(),
                jpaEntity.getMinTransactionAmount(),
                jpaEntity.getMaxTransactions(),
                jpaEntity.getHopWindow(),
                jpaEntity.getMaxHops(),
                jpaEntity.getFundsRecoveryId()
        );
        if (jpaEntity.getAccounts() != null) {
            jpaEntity.getAccounts().forEach(it -> graph.addAccount(FundsRecoveryAccountJPAEntity.from(it)));
        }
        if (jpaEntity.getPersons() != null) {
            jpaEntity.getPersons().forEach(it -> graph.addPerson(PersonJPAEntity.from(it)));
        }
        if (jpaEntity.getTransactions() != null) {
            jpaEntity.getTransactions().forEach(it -> graph.addTransaction(TransactionJPAEntity.from(it)));
        }
        return graph;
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

    public String getFundsRecoveryId() {
        return fundsRecoveryId;
    }

    public void setFundsRecoveryId(String fundsRecoveryId) {
        this.fundsRecoveryId = fundsRecoveryId;
    }

    public List<PersonJPAEntity> getPersons() {
        return persons;
    }

    public void setPersons(List<PersonJPAEntity> persons) {
        this.persons = persons;
    }

    public List<FundsRecoveryAccountJPAEntity> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<FundsRecoveryAccountJPAEntity> accounts) {
        this.accounts = accounts;
    }

    public List<TransactionJPAEntity> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<TransactionJPAEntity> transactions) {
        this.transactions = transactions;
    }
}
