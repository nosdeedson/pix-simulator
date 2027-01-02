package com.E3N.dict.soap.mapper.fundsRecovery;

import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.service.fundsRecovery.ContactInformationDto;
import com.E3N.dict.service.fundsRecovery.FundsRecoveryDto;
import com.E3N.dict.service.fundsRecovery.TrackingGraphParametersDto;
import com.E3N.dict.soap.contract.ContactInformationType;
import com.E3N.dict.soap.contract.CreateFundsRecoveryRequest;
import com.E3N.dict.soap.contract.ParametersType;

public final class FundsRecoveryToDtoMapper {

    public static FundsRecoveryDto toFundsRecoveryDto(CreateFundsRecoveryRequest request) {
        return new FundsRecoveryDto(
                request.getParticipant(),
                FlowType.valueOf(request.getFundsRecovery().getFlowType().name()),
                request.getFundsRecovery().getRootTransactionId(),
                SituationType.valueOf(request.getFundsRecovery().getSituationType().name()),
                request.getFundsRecovery().getReportDetails(),
                getContactInfo(request.getFundsRecovery().getContactInformation()),
                getTrackingParameters(request.getTrackingGraphParameters())
        );
    }

    private static ContactInformationDto getContactInfo(ContactInformationType informationType) {
        return new ContactInformationDto(informationType.getEmail(), informationType.getPhone());
    }

    private static TrackingGraphParametersDto getTrackingParameters(ParametersType parametersType) {
        if (parametersType == null) return null;
        return new TrackingGraphParametersDto(
                parametersType.getMinTransactionAmount().intValue(),
                parametersType.getMaxTransaction(),
                parametersType.getHopWindow(),
                parametersType.getMaxHops()
        );
    }
}
