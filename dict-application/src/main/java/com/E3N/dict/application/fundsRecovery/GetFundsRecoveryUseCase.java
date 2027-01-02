package com.E3N.dict.application.fundsRecovery;

import com.E3N.dict.application.fundsRecovery.dto.outPut.FundsRecoveryOutputDto;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryRepositoryInterface;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameterRepositoryInterface;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.service.Either;

import java.util.UUID;

public class GetFundsRecoveryUseCase {

    private final FundsRecoveryRepositoryInterface fundsRecoveryRepository;
    private final TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository;

    public GetFundsRecoveryUseCase(
            FundsRecoveryRepositoryInterface fundsRecoveryRepository,
            TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository
    ) {
        this.fundsRecoveryRepository = fundsRecoveryRepository;
        this.trackingGraphParameterRepository = trackingGraphParameterRepository;
    }

    public Either<Notification, FundsRecoveryOutputDto> execute(String fundsRecoveryId){
        var optionalFundsRecovery = fundsRecoveryRepository.findById(UUID.fromString(fundsRecoveryId));
        if (optionalFundsRecovery.isEmpty()){
            return Either.left(Notification.create("FundsRecovery not found.", "fundsRecoveryId", "FundsRecovery.is"));
        }
        var trackingGraph = trackingGraphParameterRepository.findByFundsRecoveryId(fundsRecoveryId);
        var output = FundsRecoveryOutputDto.getOutput(optionalFundsRecovery.get(), trackingGraph);
        return Either.right(output);
    }
}
