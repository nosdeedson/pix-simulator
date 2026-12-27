package com.E3N.dict.domain.modules.fundsRecovery;

import com.E3N.dict.domain.Entity;
import com.E3N.dict.domain.validation.Notification;

import java.time.Instant;
import java.util.UUID;

public class FundsRecovery extends Entity {

    private String email;
    private FlowType flowType;
    private String phone;
    private String rootTransactionId;
    private SituationType situationType;
    private String reportDetails;
    private FundsRecoveryStatus status;
    private Notification notification;
    private String reporterParticipant;

    private FundsRecovery(
            UUID id,
            Instant createdAt,
            Instant updatedAt,
            Instant deletedAt,
            String email,
            FlowType flowType,
            String phone,
            String rootTransactionId,
            SituationType situationType,
            String reportDetails,
            FundsRecoveryStatus status,
            String reporterParticipant
    ) {
        super(id, createdAt, updatedAt, deletedAt);
        this.email = email;
        this.flowType = flowType;
        this.phone = phone;
        this.rootTransactionId = rootTransactionId;
        this.situationType = situationType;
        this.reportDetails = reportDetails;
        this.status = status;
        this.reporterParticipant = reporterParticipant;
    }

    private FundsRecovery(
            String email,
            FlowType flowType,
            String phone,
            String rootTransactionId,
            SituationType situationType,
            String reportDetails,
            String reporterParticipant
    ) {
        this.email = email;
        this.flowType = flowType;
        this.phone = phone;
        this.rootTransactionId = rootTransactionId;
        this.situationType = situationType;
        this.reportDetails = reportDetails;
        this.status = FundsRecoveryStatus.CREATED;
        this.reporterParticipant = reporterParticipant;
        validate();
    }

    public static FundsRecovery getInstance(
            String id,
            Instant createdAt,
            Instant updatedAt,
            Instant deletedAt,
            String email,
            FlowType flowType,
            String phone,
            String rootTransactionId,
            SituationType situationType,
            String reportDetails,
            FundsRecoveryStatus status,
            String reporterParticipant
    ) {
        return new FundsRecovery(
                UUID.fromString(id),
                createdAt,
                updatedAt,
                deletedAt,
                email,
                flowType,
                phone,
                rootTransactionId,
                situationType,
                reportDetails,
                status,
                reporterParticipant
        );
    }

    public static FundsRecovery getInstance(
            String email,
            FlowType flowType,
            String phone,
            String rootTransactionId,
            SituationType situationType,
            String reportDetails,
            String reporterParticipant
    ) {
        return new FundsRecovery(
                email,
                flowType,
                phone,
                rootTransactionId,
                situationType,
                reportDetails,
                reporterParticipant
        );
    }

    public void updateStatus(FundsRecoveryStatus status) {
        this.status = status;
    }

    @Override
    protected void validate() {
        this.notification = Notification.create();
        this.notification = (Notification) new FundsRecoveryValidator(this).validate();
        if (this.notification.hasError()) {
            this.email = null;
            this.flowType = null;
            this.phone = null;
            this.reportDetails = null;
            this.rootTransactionId = null;
            this.situationType = null;
        }
    }

    public String getRootTransactionId() {
        return rootTransactionId;
    }

    public SituationType getSituationType() {
        return situationType;
    }

    public String getReportDetails() {
        return reportDetails;
    }

    public String getEmail() {
        return email;
    }

    public FlowType getFlowType() {
        return flowType;
    }

    public String getPhone() {
        return phone;
    }

    public Notification getNotification() {
        return notification;
    }

    public FundsRecoveryStatus getStatus() {
        return status;
    }

    public String getReporterParticipant() {
        return reporterParticipant;
    }
}
