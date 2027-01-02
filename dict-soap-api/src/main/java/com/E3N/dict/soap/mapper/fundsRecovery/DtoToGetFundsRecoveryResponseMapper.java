package com.E3N.dict.soap.mapper.fundsRecovery;

import com.E3N.dict.application.fundsRecovery.dto.outPut.FundsRecoveryOutputDto;
import com.E3N.dict.soap.contract.*;
import com.E3N.shared.utils.DateHelper;

import java.time.Instant;
import java.util.UUID;

public final class DtoToGetFundsRecoveryResponseMapper {

    public static GetFundsRecoveryResponse getFundsRecoveryResponse(FundsRecoveryOutputDto dto){
        var response = new GetFundsRecoveryResponse();
        response.setCorrelationId(UUID.randomUUID().toString());
        response.setResponseTime(DateHelper.fromInstant(Instant.now()));
        response.setSignature(UUID.randomUUID().toString());
        response.setFundsRecovery(fundsRecoveryType(dto));
        return response;
    }

    public static FundsRecoveryType fundsRecoveryType(FundsRecoveryOutputDto dto){
        var funds = new FundsRecoveryType();
        funds.setRootTransactionId(dto.rootTransactionId());
        funds.setSituationType(SituationType.fromValue(dto.situationType().name()));
        funds.setId(dto.id());
        funds.setStatus(FundsRecoveryStatus.fromValue(dto.status().name()));
        funds.setReporterParticipant(dto.reporterParticipant());
        funds.setCreationTime(DateHelper.fromInstant(dto.createdTime()));
        funds.setLastModified(DateHelper.fromInstant(dto.lastModified()));
        funds.setContactInformation(contactInformationType(dto.email(), dto.phone()));
        return funds;
    }

    private static ContactInformationType contactInformationType(String email, String phone){
        var contactInfo = new ContactInformationType();
        contactInfo.setPhone(phone);
        contactInfo.setEmail(email);
        return contactInfo;
    }
}
