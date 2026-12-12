package com.E3N.pix.application.fundsRecovery;

import com.E3N.pix.application.fundsRecovery.dto.CreateFundsRecoveryDto;
import com.E3N.pix.application.fundsRecovery.dto.FundsRecoveryOutputDto;
import com.E3N.pix.domain.modules.fundsRecovery.FlowType;
import com.E3N.pix.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.pix.domain.modules.fundsRecovery.FundsRecoveryRepositoryInterface;
import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameterRepositoryInterface;
import com.E3N.pix.domain.validation.Notification;
import com.E3N.pix.domain.validation.Violation;
import com.E3N.pix.service.Either;
import com.E3N.pix.service.fundsRecovery.FundsRecoveryDto;
import com.E3N.pix.service.fundsRecovery.FundsRecoveryService;
import com.E3N.pix.service.trackingGraphParameters.TrackingGraphParametersService;

public class CreateFundsRecoveryUseCase {

    private final FundsRecoveryRepositoryInterface fundsRecoveryRepository;
    private final TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository;

    public CreateFundsRecoveryUseCase(FundsRecoveryRepositoryInterface fundsRecoveryRepository, TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository) {
        this.fundsRecoveryRepository = fundsRecoveryRepository;
        this.trackingGraphParameterRepository = trackingGraphParameterRepository;
    }

    public Either<Notification, FundsRecoveryOutputDto> execute(FundsRecoveryDto dto){
        var fundsRecoveryAlreadyExist = fundsRecoveryRepository.findByRootTransactionId(dto.rootTransactionId());
        if(fundsRecoveryAlreadyExist){
            return Either.left(Notification.create("FundsRecovery already exist", "rootTransactionId", "FundsRecovery.rootTransactionId"));
        }
        if (FlowType.INTERACTIVE.equals(dto.flowType()) && dto.trackingGraph() != null){
            return Either.left(Notification.create("When FlowType is INTERACTIVE fundsRecovery should not have trackingGraphParameters", "FlowType", "FundsRecovery.flowType"));
        }
        // TODO ask pix service if rootTransaction exist
        String trackingGraphParametersId = null;
        if (FlowType.AUTOMATED.equals(dto.flowType())){
        // TODO TO CREATE THE TRACKINGRAPH IS NEEDED TO FIND THE OWNERS THAT RECEIVE MONEY FROM THE ROOT TRANSACTION
        // THE ACCOUNTS OF OWNERS AND SAVE ALL THESE INFORMATION IN THE GRAPH
            var trackingGraph = TrackingGraphParametersService.create(dto.trackingGraph());
            var trackingGraphCreated = trackingGraphParameterRepository.save(trackingGraph);
            trackingGraphParametersId = trackingGraphCreated.getId().toString();
        }
        var fundsRecovery = FundsRecoveryService.create(dto, trackingGraphParametersId);
        var created = fundsRecoveryRepository.save(fundsRecovery);
        return null;
    }
}
