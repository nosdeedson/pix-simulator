package com.E3N.dict.infrastructure.modules.fundsRecovery;

import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryStatus;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.infrastructure.GenericEntity;
import jakarta.persistence.*;

@Entity(name = "FundsRecovery")
@Table(name = "funds_recovery")
public class FundsRecoveryJPAEntity extends GenericEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "flow_type", nullable = false)
    private FlowType flowType;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(name = "root_transaction_id", nullable = false)
    private String rootTransactionId;

    @Enumerated(EnumType.STRING)
    @Column(name = "situation_type", nullable = false)
    private SituationType situationType;

    @Column(name = "report_details", nullable = false)
    private String reportDetails;

    @Column(name = "trancking_graph_parameters_id")
    private String trackingGraphParametersId;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private FundsRecoveryStatus status;

    @Column(name = "reporter_participant", nullable = false)
    private String reporterParticipant;

    public FundsRecoveryJPAEntity() {
    }

    public static FundsRecovery toDomain(FundsRecoveryJPAEntity jpaEntity){
        return FundsRecovery.getInstance(
                jpaEntity.getId(),
                jpaEntity.getCreatedAt(),
                jpaEntity.getUpdatedAt(),
                jpaEntity.getDeletedAt(),
                jpaEntity.email,
                jpaEntity.getFlowType(),
                jpaEntity.getPhone(),
                jpaEntity.getRootTransactionId(),
                jpaEntity.getSituationType(),
                jpaEntity.reportDetails,
                jpaEntity.getStatus(),
                jpaEntity.reporterParticipant
        );
    }

    public static FundsRecoveryJPAEntity from(FundsRecovery fundsRecovery){
        var fr = new FundsRecoveryJPAEntity();
        fr.setId(fundsRecovery.getId().toString());
        fr.setCreatedAt(fundsRecovery.getCreatedAt());
        fr.setUpdatedAt(fundsRecovery.getUpdatedAt());
        fr.setDeletedAt(fr.getDeletedAt());
        fr.email = fundsRecovery.getEmail();
        fr.flowType = fundsRecovery.getFlowType();
        fr.phone = fundsRecovery.getPhone();
        fr.reportDetails = fundsRecovery.getReportDetails();
        fr.rootTransactionId = fundsRecovery.getRootTransactionId();
        fr.situationType = fundsRecovery.getSituationType();
        fr.setStatus(fundsRecovery.getStatus());
        fr.setReporterParticipant(fundsRecovery.getReporterParticipant());
        return fr;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRootTransactionId() {
        return rootTransactionId;
    }

    public void setRootTransactionId(String rootTransactionId) {
        this.rootTransactionId = rootTransactionId;
    }

    public SituationType getSituationType() {
        return situationType;
    }

    public void setSituationType(SituationType situationType) {
        this.situationType = situationType;
    }

    public String getReportDetails() {
        return reportDetails;
    }

    public void setReportDetails(String reportDetails) {
        this.reportDetails = reportDetails;
    }

    public String getTrackingGraphParametersId() {
        return trackingGraphParametersId;
    }

    public void setTrackingGraphParametersId(String trackingGraphParametersId) {
        this.trackingGraphParametersId = trackingGraphParametersId;
    }

    public FundsRecoveryStatus getStatus() {
        return status;
    }

    public void setStatus(FundsRecoveryStatus status) {
        this.status = status;
    }

    public FlowType getFlowType() {
        return flowType;
    }

    public void setFlowType(FlowType flowType) {
        this.flowType = flowType;
    }

    public String getReporterParticipant() {
        return reporterParticipant;
    }

    public void setReporterParticipant(String reporterParticipant) {
        this.reporterParticipant = reporterParticipant;
    }
}
