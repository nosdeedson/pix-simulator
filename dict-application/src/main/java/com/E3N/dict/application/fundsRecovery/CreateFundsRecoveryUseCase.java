package com.E3N.dict.application.fundsRecovery;

import com.E3N.dict.application.fundsRecovery.dto.input.CreateFundsRecoveryDto;
import com.E3N.dict.application.fundsRecovery.dto.outPut.FundsRecoveryOutputDto;
import com.E3N.dict.application.gateway.pix.PixGateway;
import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryRepositoryInterface;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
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
    private final PixGateway pixGateway;

    public CreateFundsRecoveryUseCase(
            FundsRecoveryRepositoryInterface fundsRecoveryRepository,
            TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository,
            OwnerRepositoryInterface ownerRepository,
            PixGateway pixGateway
    ) {
        this.fundsRecoveryRepository = fundsRecoveryRepository;
        this.trackingGraphParameterRepository = trackingGraphParameterRepository;
        this.ownerRepository = ownerRepository;
        this.pixGateway = pixGateway;
    }

    public Either<Notification, FundsRecoveryOutputDto> execute(FundsRecoveryDto dto) {
        var fundsRecoveryAlreadyExist = fundsRecoveryRepository.findByRootTransactionId(dto.rootTransactionId());
        if (fundsRecoveryAlreadyExist) {
            return Either.left(Notification.create("FundsRecovery already exist.", "rootTransactionId", "FundsRecovery.rootTransactionId"));
        }
        if (FlowType.INTERACTIVE.equals(dto.flowType()) && dto.trackingGraph() != null) {
            return Either.left(Notification.create("When FlowType is INTERACTIVE fundsRecovery should not have trackingGraphParameters.", "FlowType", "FundsRecovery.flowType"));
        }
        var pixInfo = pixGateway.getInfoPix(dto.rootTransactionId());
        if (pixInfo == null) {
            return Either.left(Notification.create("RootTransactionId does not exist.", "rootTransactionId", "FundsRecovery.rootTransactionId"));
        }
        var creditor = this.ownerRepository.findByTaxIdNumber(pixInfo.creditorDocument()).orElseThrow();
        var debtor = this.ownerRepository.findByTaxIdNumber(pixInfo.debtorDocument()).orElseThrow();
        var fundsRecovery = FundsRecoveryService.create(dto, debtor, pixInfo.debitorAccountNumber());
        var created = fundsRecoveryRepository.save(fundsRecovery);
        TrackingGraphParameter trackingGraph = null;
        if (FlowType.AUTOMATED.equals(dto.flowType())) {
            trackingGraph = TrackingGraphParametersService.create(dto.trackingGraph(), created.getId().toString());
            trackingGraph.addAccount(TrackingGraphParametersService.createAccount(creditor, pixInfo.creditorAccountNumber()));
            trackingGraph.addPerson(TrackingGraphParametersService.createPerson(creditor));
            trackingGraph.addTransaction(TrackingGraphParametersService.createTransaction(
                    debtor,
                    creditor,
                    pixInfo.e2e(),
                    pixInfo.amount(),
                    pixInfo.refundableAmount(),
                    pixInfo.debitorAccountNumber(),
                    pixInfo.creditorAccountNumber()
            ));
            trackingGraph = trackingGraphParameterRepository.save(trackingGraph);
        }
        return Either.right(FundsRecoveryOutputDto.getOutput(fundsRecovery, trackingGraph));
    }
}
