package com.E3N.dict.soap.endpoints;

import com.E3N.dict.application.claim.*;
import com.E3N.dict.application.claim.dto.createClaim.ClaimOutputDto;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.infrastructure.modules.claim.ClaimRepositoryImpl;
import com.E3N.dict.infrastructure.modules.ownership.owner.OwnerRepositoryImpl;
import com.E3N.dict.service.Either;
import com.E3N.dict.service.claim.enums.ClaimOperationReason;
import com.E3N.dict.soap.contract.*;
import com.E3N.dict.soap.exceptionHandler.HandleError;
import com.E3N.dict.soap.exceptionHandler.SoapFaultException;
import com.E3N.dict.soap.mapper.claim.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.ws.soap.server.endpoint.annotation.SoapAction;

@Endpoint("claims")
public class Claim {
    private static final String NAME_SPACE_URI = "http://pix.com/soap/contract";
    private static final String SOAP_ACTION_PREFIX = NAME_SPACE_URI + "/";

    private final ClaimRepositoryImpl claimRepository;
    private final OwnerRepositoryImpl ownerRepository;

    @Autowired
    public Claim(ClaimRepositoryImpl claimRepository, OwnerRepositoryImpl ownerRepository) {
        this.claimRepository = claimRepository;
        this.ownerRepository = ownerRepository;
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "CreateClaimRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "CreateClaimRequest")
    public CreateClaimResponse createClaim(@RequestPayload CreateClaimRequest request) {
        try {
            CreateClaimUseCase useCase = new CreateClaimUseCase(claimRepository, ownerRepository);
            var dto = CreateClaimRequestToDtoMapper.from(request.getClaim());
            Either<Notification, ClaimOutputDto> result = useCase.execute(dto);
            return result.fold(
                    notification -> {
                        throw new SoapFaultException("Invalid request", notification);
                    },
                    DtoToCreateClaimResponseMapper::toResponse
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "ListClaimsRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "ListClaimsRequest")
    public ListClaimsResponse listClaim(@RequestPayload ListClaimsRequest request) {
        try {
            ListClaimUseCase useCase = new ListClaimUseCase(claimRepository, ownerRepository);
            var dto = ListClaimRequestToDtoMapper.from(request);
            var result = useCase.execute(dto);
            return  result.fold(
                    notification -> {throw new SoapFaultException("Invalid request", notification);},
                    DtoToListClaimResponseMapper::getResponse
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "GetClaimRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "GetClaimRequest")
    public GetClaimResponse getClaim(@RequestPayload GetClaimRequest request){
        try {
            GetClaimUseCase getClaimUseCase = new GetClaimUseCase(claimRepository, ownerRepository);
            var result = getClaimUseCase.execute(request.getClaimId());
            return  result.fold(
                    notification -> {throw new SoapFaultException("Invalid request", notification);},
                    DtoToListClaimResponseMapper::getClaimResponse
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "AcknowledgeClaimRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "AcknowledgeClaimRequest")
    public AcknowledgeClaimResponse acknowledge(@RequestPayload AcknowledgeClaimRequest request){
        try {
            AcknowledgeClaimUseCase useCase = new AcknowledgeClaimUseCase(claimRepository, ownerRepository);
            return useCase.execute(request.getClaimId(), request.getParticipant())
                    .fold(notification -> {throw  new SoapFaultException("Invalid request", notification);},
                            DtoToListClaimResponseMapper::getAcknowledge);

        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "ConfirmClaimRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "ConfirmClaimRequest")
    public ConfirmClaimResponse confirmClaim(@RequestPayload ConfirmClaimRequest request){
        try {
            ConfirmClaimUseCase useCase = new ConfirmClaimUseCase(claimRepository, ownerRepository);
            return useCase.execute(request.getClaimId(), request.getParticipant(), ClaimOperationReason.valueOf(request.getReason().name()))
                    .fold(notification -> {throw new SoapFaultException("Invalid request", notification);},
                            DtoToConfirmClaimResponseMapper::getConfirmResponse);
        } catch (Exception e){
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart ="CancelClaimRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "CancelClaimRequest")
    public CancelClaimResponse cancelClaim(@RequestPayload CancelClaimRequest request){
        try {
            CancelClaimUseCase useCase = new CancelClaimUseCase(claimRepository, ownerRepository);
            return useCase.execute(request.getClaimId(), ClaimOperationReason.valueOf(request.getReason().name()), request.getParticipant())
                    .fold(notification -> {throw new SoapFaultException("Invalid request", notification);},
                    DtoToCancelClaimResponseMapper::getCancelResponse);
        } catch (Exception e){
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "CompleteClaimRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "CompleteClaimRequest")
    public CompleteClaimResponse completeClaim(@RequestPayload CompleteClaimRequest request){
        try {
            CompleteClaimUseCase useCase = new CompleteClaimUseCase(claimRepository, ownerRepository);
            return useCase.execute(request.getClaimId(), request.getParticipant())
                    .fold(notification -> {throw new SoapFaultException("Invalid request", notification);},
                            DtoToCompleteClaimResponseMapper::getResponse);
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

}
