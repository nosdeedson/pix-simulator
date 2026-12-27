package com.E3N.dict.application.modules.fundsRecovery.mocks;

import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.service.fundsRecovery.ContactInformationDto;
import com.E3N.dict.service.fundsRecovery.FundsRecoveryDto;
import com.E3N.dict.service.fundsRecovery.TrackingGraphParametersDto;
import com.E3N.test.Owner.RandomKeysMock;
import com.E3N.test.Owner.RandomParticipant;
import com.E3N.test.fundsRecovery.ValidE2E;

public final class FundsRecoveryMock {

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
                withoutTrackingGraph ? null : TrackingGraphParametersMock.getTrackingParameterDto()
        );
    }

    private static ContactInformationDto getContactInfo(){
        return new ContactInformationDto(RandomKeysMock.randomEmails(), RandomKeysMock.randomPhone());
    }


}
