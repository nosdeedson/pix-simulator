package com.E3N.soap.mocks.fundsRecovery;

import com.E3N.dict.soap.contract.*;
import com.E3N.shared.utils.DateHelper;
import com.E3N.test.Owner.RandomDateMock;
import com.E3N.test.Owner.RandomKeysMock;
import com.E3N.test.Owner.RandomParticipant;
import com.E3N.test.fundsRecovery.ValidE2E;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.UUID;

public final class CreateFundsRecoveryRequestMock {

    public static CreateFundsRecoveryRequest createFundsRecoveryRequestMock(boolean withoutTrackingGraph, FlowType flowType){
        var request = new CreateFundsRecoveryRequest();
        request.setFundsRecovery(fundsRecoveryTypeMock(flowType));
        request.setParticipant("8HTVVWKM");
        request.setSignature(UUID.randomUUID().toString());
        request.setTrackingGraphParameters(parametersTypeMock(withoutTrackingGraph));
        return request;
    }

    public static ParametersType parametersTypeMock(boolean withoutTrackingGraph){
        if (withoutTrackingGraph) return null;
        var parameters = new ParametersType();
        parameters.setHopWindow("PT24H");
        parameters.setMaxHops(2);
        parameters.setMaxTransaction(5);
        parameters.setMinTransactionAmount(new BigDecimal("234.90"));
        return parameters;
    }

    public static FundsRecoveryType fundsRecoveryTypeMock(FlowType flowType){
        var fundsRecovery = new FundsRecoveryType();
        fundsRecovery.setContactInformation(contactInformationTypeMock());
        fundsRecovery.setFlowType(flowType);
        fundsRecovery.setReportDetails("any thing");
        fundsRecovery.setRootTransactionId(ValidE2E.getE2E());
        fundsRecovery.setSituationType(SituationType.FRAUDULENT_ACCESS);
        return fundsRecovery;
    }

    public static ContactInformationType contactInformationTypeMock(){
        var contactInfo = new ContactInformationType();
        contactInfo.setEmail("gabriel.silva@gmail.com");
        contactInfo.setPhone("+5511961774958");
        return contactInfo;
    }
}
