package com.E3N.dict.soap.endpoints;

import com.E3N.dict.application.ownership.*;
import com.E3N.dict.domain.modules.ownership.entryKey.Reason;
import com.E3N.dict.domain.modules.ownership.owner.Owner;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.infrastructure.modules.ownership.owner.OwnerRepositoryImpl;
import com.E3N.dict.service.Either;
import com.E3N.dict.soap.contract.*;
import com.E3N.dict.soap.exceptionHandler.HandleError;
import com.E3N.dict.soap.exceptionHandler.SoapFaultException;
import com.E3N.dict.soap.mapper.entryKey.CheckEntryKeysResponseMapper;
import com.E3N.dict.soap.mapper.entryKey.CreateEntryKeyRequestToDtoMapper;
import com.E3N.dict.soap.mapper.entryKey.OwnerToEntryKeyResponseMapper;
import com.E3N.dict.soap.mapper.entryKey.UpdateEntryKeyRequestToDtoMapper;
import com.E3N.dict.soap.validation.entryKey.ValidationEntryKeyRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.*;
import org.springframework.ws.soap.server.endpoint.annotation.SoapAction;
import org.springframework.ws.soap.server.endpoint.annotation.SoapHeader;


@Endpoint("entries")
public class EntryKey {
    private static final String NAME_SPACE_URI = "http://pix.com/soap/contract";
    private static final String SOAP_ACTION_PREFIX = NAME_SPACE_URI + "/";
    private final OwnerRepositoryImpl ownerRepository;

    @Autowired
    public EntryKey(OwnerRepositoryImpl ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "CreateEntryKeyRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "CreateEntryKey")
    public CreateEntryKeyResponse createEntryKey(@RequestPayload CreateEntryKeyRequest request) {
        try {
            CreateEntryKeyUseCase useCase = new CreateEntryKeyUseCase(ownerRepository);
            var dto = CreateEntryKeyRequestToDtoMapper.from(request);
            Either<Notification, Owner> result = useCase.createOrUpdateEntryKey(dto);
            return result.fold(
                    notification -> {
                        throw new SoapFaultException("Invalid request", notification);
                    },
                    OwnerToEntryKeyResponseMapper::from
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "GetEntryKeyRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "GetEntryKey")
    public GetEntryKeyResponse getEntryKey(
            @SoapHeader("{" + NAME_SPACE_URI + "}PI-RequestingParticipant") String piRequestingParticipant,
            @SoapHeader("{" + NAME_SPACE_URI + "}PI-PayerId") String piPayerId,
            @SoapHeader("{" + NAME_SPACE_URI + "}PI-EndToEndId") String piEndToEndId,
            @RequestPayload GetEntryKeyRequest getEntryKeys
    ) {
        try {
            ValidationEntryKeyRequest.validateHeaderGetKey(piRequestingParticipant, piPayerId, piEndToEndId);
            var getUseCase = new GetEntryKeyUseCase(ownerRepository);
            Either<Notification, Owner> result = getUseCase.getEntryKey(getEntryKeys.getKey(), getEntryKeys.isIncludesStatistics());
            return result.fold(
                    notification -> {
                        throw new SoapFaultException("Could not get Key", notification);
                    },
                    OwnerToEntryKeyResponseMapper::getEntryKeyResponse
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "UpdateEntryKeyRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "UpdateEntryKey")
    public UpdateEntryKeyResponse updateEntryKey(
            @RequestPayload UpdateEntryKeyRequest request
    ) {
        try {
            UpdateEntryKeyUseCase useCase = new UpdateEntryKeyUseCase(ownerRepository);
            var dto = UpdateEntryKeyRequestToDtoMapper.getDto(request);
            Either<Notification, Owner> result = useCase.execute(dto, dto.key());
            return result.fold(
                    notification -> {
                        throw new SoapFaultException("Invalid request", notification);
                    },
                    OwnerToEntryKeyResponseMapper::getUpdateEntryKeyResponse
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "DeleteEntryKeyRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "DeleteEntryKey")
    public DeleteEntryKeyResponse deleteEntryKey(
            @XPathParam("/key") String key,
            @RequestPayload DeleteEntryKeyRequest request
    ) {
        try {
            var deleteKeyUseCase = new DeleteEntryKeyUseCase(ownerRepository);
            if (!request.getKey().equals(key)){
                var notification = Notification.create("Conflict", 400, "Key in the path does not match the key in body.");
                throw new SoapFaultException("Invalid request", notification);
            }
            Either<Notification, Void>  result = deleteKeyUseCase.deleteEntryKey(request.getKey(), request.getParticipant(), Reason.valueOf(request.getReason().name()));
            return result.fold(
                    notification -> {
                        throw new SoapFaultException("Invalid request", notification);
                    },
                    aVoid -> OwnerToEntryKeyResponseMapper.getDeletedKeyResponse(request.getKey())
            );
        } catch (Exception e) {
            throw HandleError.handleError(e);
        }
    }

    @PayloadRoot(namespace = NAME_SPACE_URI, localPart = "CheckKeysRequest")
    @ResponsePayload
    @SoapAction(SOAP_ACTION_PREFIX + "CheckKeys")
    public CheckKeysResponse checkKeysExistence(
            @RequestPayload CheckKeysRequest request
    ){
        var checkKeys = new CheckKeysUseCase(ownerRepository);
        var result = checkKeys.execute(request.getKeys().getKey());
        return CheckEntryKeysResponseMapper.getCheckKeysResponse(result);
    }


}
