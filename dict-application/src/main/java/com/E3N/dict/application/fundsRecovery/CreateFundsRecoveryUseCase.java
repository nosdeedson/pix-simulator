package com.E3N.dict.application.fundsRecovery;

import com.E3N.dict.application.fundsRecovery.dto.FundsRecoveryOutputDto;
import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryRepositoryInterface;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameterRepositoryInterface;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.service.Either;
import com.E3N.dict.service.fundsRecovery.FundsRecoveryDto;
import com.E3N.dict.service.fundsRecovery.FundsRecoveryService;
import com.E3N.dict.service.trackingGraphParameters.TrackingGraphParametersService;

public class CreateFundsRecoveryUseCase {

    private final FundsRecoveryRepositoryInterface fundsRecoveryRepository;
    private final TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository;
    private final OwnerRepositoryInterface ownerRepository;

    public CreateFundsRecoveryUseCase(FundsRecoveryRepositoryInterface fundsRecoveryRepository, TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository, OwnerRepositoryInterface ownerRepository) {
        this.fundsRecoveryRepository = fundsRecoveryRepository;
        this.trackingGraphParameterRepository = trackingGraphParameterRepository;
        this.ownerRepository = ownerRepository;
    }

    public Either<Notification, FundsRecoveryOutputDto> execute(FundsRecoveryDto dto) {
        var fundsRecoveryAlreadyExist = fundsRecoveryRepository.findByRootTransactionId(dto.rootTransactionId());
        if (fundsRecoveryAlreadyExist) {
            return Either.left(Notification.create("FundsRecovery already exist", "rootTransactionId", "FundsRecovery.rootTransactionId"));
        }
        if (FlowType.INTERACTIVE.equals(dto.flowType()) && dto.trackingGraph() != null) {
            return Either.left(Notification.create("When FlowType is INTERACTIVE fundsRecovery should not have trackingGraphParameters", "FlowType", "FundsRecovery.flowType"));
        }
//        ask for pix integration if the rootTransactionId exists
        String trackingGraphParametersId = null;
        if (FlowType.AUTOMATED.equals(dto.flowType())) {
            // TODO TO CREATE THE TRACKINGRAPH IS NEEDED TO FIND THE OWNERS THAT RECEIVE MONEY FROM THE ROOT TRANSACTION
            //var creditor = this.ownerRepository.
            // THE ACCOUNTS OF OWNERS AND SAVE ALL THESE INFORMATION IN THE GRAPH
            var trackingGraph = TrackingGraphParametersService.create(dto.trackingGraph());
            var trackingGraphCreated = trackingGraphParameterRepository.save(trackingGraph);
            trackingGraphParametersId = trackingGraphCreated.getId().toString();
        }
        var fundsRecovery = FundsRecoveryService.create(dto);
        var created = fundsRecoveryRepository.save(fundsRecovery);
        return null;
    }
}
