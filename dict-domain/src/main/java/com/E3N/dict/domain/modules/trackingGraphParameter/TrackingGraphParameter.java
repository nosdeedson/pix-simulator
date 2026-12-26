package com.E3N.dict.domain.modules.trackingGraphParameter;

import com.E3N.dict.domain.Entity;
import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.domain.validation.Notification;

import javax.print.DocFlavor;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TrackingGraphParameter extends Entity {

    private BigDecimal minTransactionAmount;
    private Integer maxTransactions;
    private String hopWindow;
    private Integer maxHops;
    private final String fundsRecoveryId;
    private List<Person> persons;
    private List<Account> accounts;
    private List<Transaction> transactions;
    private Notification notification;

    private TrackingGraphParameter(
            UUID id,
            Instant createdAt,
            Instant updatedAt,
            Instant deletedAt,
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops,
            String fundsRecoveryId
    ) {
        super(id, createdAt, updatedAt, deletedAt);
        this.minTransactionAmount = minTransactionAmount;
        this.maxTransactions = maxTransactions;
        this.hopWindow = hopWindow;
        this.maxHops = maxHops;
        this.fundsRecoveryId = fundsRecoveryId;
    }

    private TrackingGraphParameter(
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops,
            String fundsRecoveryId
    ) {
        this.minTransactionAmount = minTransactionAmount;
        this.maxTransactions = maxTransactions;
        this.hopWindow = hopWindow;
        this.maxHops = maxHops;
        this.fundsRecoveryId = fundsRecoveryId;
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
            Integer maxHops,
            String fundsRecoveryId
    ) {
        return new TrackingGraphParameter(
                id,
                createdAt,
                updatedAt,
                deletedAt,
                minTransactionAmount,
                maxTransactions,
                hopWindow,
                maxHops,
                fundsRecoveryId
        );
    }

    public static TrackingGraphParameter getInstance(
            BigDecimal minTransactionAmount,
            Integer maxTransactions,
            String hopWindow,
            Integer maxHops,
            String fundsRecoveryId
    ) {
        return new TrackingGraphParameter(
                minTransactionAmount,
                maxTransactions,
                hopWindow,
                maxHops, fundsRecoveryId
        );
    }

    public void addPerson(Person person){
        if (persons == null){
            persons = new ArrayList<>();
        }
        persons.add(person);
    }

    public void addAccount(Account account){
        if (accounts == null){
            accounts = new ArrayList<>();
        }
        accounts.add(account);
    }

    public void addTransaction(Transaction transaction){
        if (transactions == null){
            transactions = new ArrayList<>();
        }
        transactions.add(transaction);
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

    public String getFundsRecoveryId() {
        return fundsRecoveryId;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public Notification getNotification() {
        return notification;
    }
}
