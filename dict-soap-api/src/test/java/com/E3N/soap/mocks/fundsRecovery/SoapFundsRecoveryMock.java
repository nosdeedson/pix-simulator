package com.E3N.soap.mocks.fundsRecovery;

import com.E3N.dict.application.gateway.pix.PixInfoDto;
import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.domain.modules.ownership.owner.Owner;
import com.E3N.dict.domain.modules.trackingGraphParameter.FundsRecoveryAccount;
import com.E3N.dict.domain.modules.trackingGraphParameter.Person;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.domain.modules.trackingGraphParameter.Transaction;
import com.E3N.dict.service.fundsRecovery.ContactInformationDto;
import com.E3N.dict.service.fundsRecovery.FundsRecoveryDto;
import com.E3N.dict.service.fundsRecovery.TrackingGraphParametersDto;
import com.E3N.dict.soap.contract.CreateFundsRecoveryRequest;
import com.E3N.test.Owner.RandomKeysMock;
import com.E3N.test.Owner.RandomParticipant;
import com.E3N.test.fundsRecovery.ValidE2E;

import java.math.BigDecimal;

public final class SoapFundsRecoveryMock {

    public static FundsRecovery fundsRecoveryMock(
            FlowType flowType,
            SituationType situationType
    ){
        return FundsRecovery.getInstance(
                RandomKeysMock.randomEmails(),
                flowType,
                RandomKeysMock.randomPhone(),
                ValidE2E.getE2E(),
                situationType,
                "anything string",
                RandomParticipant.getParticipant()
        );
    }

    public static FundsRecovery fundsRecoveryMock(CreateFundsRecoveryRequest request) {
        return FundsRecovery.getInstance(
                request.getFundsRecovery().getContactInformation().getEmail(),
                FlowType.valueOf(request.getFundsRecovery().getFlowType().name()),
                request.getFundsRecovery().getContactInformation().getPhone(),
                request.getFundsRecovery().getRootTransactionId(),
                SituationType.valueOf(request.getFundsRecovery().getSituationType().name()),
                request.getFundsRecovery().getReportDetails(),
                request.getFundsRecovery().getReporterParticipant()
        );
    }

    public static FundsRecoveryDto getFundRecoveryDtoMock(
            FlowType flowType,
            SituationType situationType,
            boolean withoutTrackingGraph
    ){
        return new FundsRecoveryDto(
                RandomParticipant.getParticipant(),
                flowType,
                ValidE2E.getE2E(),
                situationType,
                "any string",
                getContactInfo(),
                withoutTrackingGraph ? null : getTrackingParameterDto()
        );
    }

    public static TrackingGraphParameter trackingGraphParameterMock(
            Owner creditor, Owner debtor, PixInfoDto pix, FundsRecovery fr
    ){
        var tracking =  TrackingGraphParameter.getInstance(
                pix.amount(),
                5,
                "PT24H",
                2,
                fr.getId().toString()
        );
        tracking.addPerson(Person.getInstance(creditor.getId().toString(), creditor.getType()));
        FundsRecoveryAccount acc = FundsRecoveryAccount.getInstance(
                creditor.getAccounts().getFirst().getId().toString(), creditor.getId().toString(),
                creditor.getAccounts().getFirst().getParticipant().getParticipant(), creditor.getAccounts().getFirst().getOpeningDate()
        );
        tracking.addAccount(acc);
        Transaction transaction = Transaction.getInstance(
                fr.getRootTransactionId(), debtor.getAccounts().getFirst().getId().toString(),
                creditor.getAccounts().getFirst().getId().toString(), pix.amount(), fr.getCreatedAt()
        );
        tracking.addTransaction(transaction);
        return tracking;
    }

    private static ContactInformationDto getContactInfo(){
        return new ContactInformationDto(RandomKeysMock.randomEmails(), RandomKeysMock.randomPhone());
    }

    private static TrackingGraphParametersDto getTrackingParameterDto() {
        return new TrackingGraphParametersDto(
                200,
                5,
                "PT24H",
                2
        );
    }
}
