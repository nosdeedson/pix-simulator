package com.E3N.dict.soap.endpoints;

import com.E3N.dict.application.fundsRecovery.CreateFundsRecoveryUseCase;
import com.E3N.dict.application.fundsRecovery.GetFundsRecoveryUseCase;
import com.E3N.dict.application.fundsRecovery.dto.outPut.FundsRecoveryOutputDto;
import com.E3N.dict.application.gateway.pix.PixGateway;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.infrastructure.modules.fundsRecovery.FundsRecoveryRepositoryImpl;
import com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphParameter.TrackingGraphParameterRepositoryImpl;
import com.E3N.dict.infrastructure.modules.ownership.owner.OwnerRepositoryImpl;
import com.E3N.dict.service.Either;
import com.E3N.dict.soap.contract.CreateFundsRecoveryRequest;
import com.E3N.dict.soap.contract.CreateFundsRecoveryResponse;
import com.E3N.dict.soap.contract.GetFundsRecoveryRequest;
import com.E3N.dict.soap.contract.GetFundsRecoveryResponse;
import com.E3N.dict.soap.exceptionHandler.HandleError;
import com.E3N.dict.soap.exceptionHandler.SoapFaultException;
import com.E3N.dict.soap.mapper.fundsRecovery.DtoToCreateFundsRecoveryResponseMapper;
import com.E3N.dict.soap.mapper.fundsRecovery.DtoToGetFundsRecoveryResponseMapper;
import com.E3N.dict.soap.mapper.fundsRecovery.FundsRecoveryToDtoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.ws.soap.server.endpoint.annotation.SoapAction;

@Endpoint("funds-recovery")
public class FundsRecovery {
    private static final String NAME_SPACE_URI = "http://pix.com/soap/contract";
    private static final String SOAP_ACTION_PREFIX = NAME_SPACE_URI + "/";

    private final FundsRecoveryRepositoryImpl recoveryRepository;
    private final TrackingGraphParameterRepositoryImpl trackingGraphParameterRepository;
    private final OwnerRepositoryImpl ownerRepository;
    private final PixGateway pixGateway;

    @Autowired
    public FundsRecovery(
            FundsRecoveryRepositoryImpl recoveryRepository,
            TrackingGraphParameterRepositoryImpl trackingGraphParameterRepository,
            OwnerRepositoryImpl ownerRepository,
            PixGateway pixGateway
    ) {
        this.recoveryRepository = recoveryRepository;
        this.trackingGraphParameterRepository = trackingGraphParameterRepository;
        this.ownerRepository = ownerRepository;
        this.pixGateway = pixGateway;
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "CreateFundsRecoveryRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "CreateFundsRecoveryRequest")
    public CreateFundsRecoveryResponse createFundsRecovery(@RequestPayload CreateFundsRecoveryRequest request){
        try {
            CreateFundsRecoveryUseCase useCase = new CreateFundsRecoveryUseCase(recoveryRepository, trackingGraphParameterRepository, ownerRepository, pixGateway);
            var dto = FundsRecoveryToDtoMapper.toFundsRecoveryDto(request);
            Either<Notification, FundsRecoveryOutputDto> result = useCase.execute(dto);
            return result.fold(
                    notification -> {
                        throw new SoapFaultException("Invalid request", notification);
                    },
                    DtoToCreateFundsRecoveryResponseMapper::toResponse
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "GetFundsRecoveryRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "GetFundsRecoveryRequest")
    public GetFundsRecoveryResponse getFundsRecoveryResponse(@RequestPayload GetFundsRecoveryRequest request){
        try {
            GetFundsRecoveryUseCase useCase = new GetFundsRecoveryUseCase(recoveryRepository, trackingGraphParameterRepository);
            Either<Notification, FundsRecoveryOutputDto> result = useCase.execute(request.getFundsRecoveryId());
            return result.fold(
                    notification -> {
                        throw new SoapFaultException("Invalid request", notification);
                    },
                    DtoToGetFundsRecoveryResponseMapper::getFundsRecoveryResponse
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }
}
