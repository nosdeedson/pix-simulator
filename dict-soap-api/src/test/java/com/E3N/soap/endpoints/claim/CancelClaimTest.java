package com.E3N.soap.endpoints.claim;

import com.E3N.dict.application.claim.dto.createClaim.ClaimOutputDto;
import com.E3N.dict.domain.modules.claim.StatusClaim;
import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.modules.ownership.entryKey.Reason;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.infrastructure.modules.claim.ClaimRepositoryImpl;
import com.E3N.dict.infrastructure.modules.ownership.owner.OwnerRepositoryImpl;
import com.E3N.dict.service.claim.enums.ClaimOperationReason;
import com.E3N.dict.soap.contract.CancelClaimResponse;
import com.E3N.dict.soap.contract.ClaimOperationReasonType;
import com.E3N.dict.soap.endpoints.Claim;
import com.E3N.dict.soap.excptionHandler.SoapFaultException;
import com.E3N.soap.mocks.claim.CancelClaimMock;
import com.E3N.soap.mocks.claim.ClaimOutputDtoMock;
import com.E3N.soap.mocks.claim.ClaimSoapMock;
import com.E3N.soap.mocks.entryKey.OwnerMock;
import com.E3N.test.Owner.RandomParticipant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CancelClaimTest {

    @Mock
    private OwnerRepositoryImpl ownerRepository;

    @Mock
    private ClaimRepositoryImpl claimRepository;

    private Claim claim;

    @BeforeEach
    void setUp(){
        claim = new Claim(claimRepository, ownerRepository);
    }

    @Test
    void shouldBeInstantiated() {
        Assertions.assertNotNull(ownerRepository);
        Assertions.assertNotNull(claimRepository);
        Assertions.assertNotNull(claim);
    }

    @Test
    void givenNoExistentClaimId_whenCalling_cancelClaim_shouldReturnSoapException_withClaimNotFound(){
        when(claimRepository.findById(any()))
                .thenReturn(Optional.empty());
        var request = CancelClaimMock.cancelClaimRequestMock(UUID.randomUUID().toString(), ClaimOperationReason.USER_REQUESTED, RandomParticipant.getParticipant());
        var result = (SoapFaultException) Assertions.assertThrows(SoapFaultException.class, () -> claim.cancelClaim(request));
        Assertions.assertEquals("Claim not found.", result.getNotification().getDetail());
    }

    @Test
    void givenExistentClaim_whenCalling_cancelClaim_shouldReturnClaimResponse(){
        var claimer = OwnerMock.createOwner(TypePerson.LEGAL_PERSON);
        var donor = OwnerMock.createOwner(TypePerson.NATURAL_PERSON);
        var claimModel = ClaimSoapMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
        var request = CancelClaimMock.cancelClaimRequestMock(claimModel.getId().toString(), ClaimOperationReason.USER_REQUESTED, claimModel.getClaimerParticipant());
        when(claimRepository.findById(any()))
                .thenReturn(Optional.of(claimModel));
        when(claimRepository.update(any()))
                .thenReturn(claimModel);
        when(ownerRepository.findByKey(claimModel.getKeyClaimed()))
                .thenReturn(Optional.of(claimer));
        var result = claim.cancelClaim(request);
        Assertions.assertInstanceOf(CancelClaimResponse.class, result);
        Assertions.assertEquals(claimModel.getId().toString(), result.getClaim().getId());
    }

    @Test
    void givenExistentClaim_whenCalling_cancelClaim_shouldReturnClaimResponse_whenDonorIsCancelling(){
        var claimer = OwnerMock.createOwner(TypePerson.LEGAL_PERSON);
        var donor = OwnerMock.createOwner(TypePerson.NATURAL_PERSON, Reason.USER_REQUESTED, TypeKey.PHONE );
        var claimModel = ClaimSoapMock.mockClaim(claimer, donor, TypeClaim.OWNERSHIP);
        claimModel.updateStatus(StatusClaim.OPEN);
        var request = CancelClaimMock.cancelClaimRequestMock(claimModel.getId().toString(), ClaimOperationReason.USER_REQUESTED, claimModel.getDonorParticipant());
        when(claimRepository.findById(any()))
                .thenReturn(Optional.of(claimModel));
        var result = (SoapFaultException) Assertions.assertThrows(SoapFaultException.class, () -> claim.cancelClaim(request));
        Assertions.assertEquals("Participant is not allowed to access this resource.", result.getNotification().getDetail());
        Mockito.verify(ownerRepository, never()).findByKey(any());
        Mockito.verify(claimRepository, times(0)).update(any());
    }

    @Test
    void givenExistentClaim_whenCalling_cancelClaim_shouldReturnSoapExceptionWithParticipantNotAllowed(){
        var claimer = OwnerMock.createOwner(TypePerson.LEGAL_PERSON);
        var donor = OwnerMock.createOwner(TypePerson.NATURAL_PERSON, Reason.USER_REQUESTED, TypeKey.PHONE );
        var claimModel = ClaimSoapMock.mockClaim(claimer, donor, TypeClaim.OWNERSHIP);
        var request = CancelClaimMock.cancelClaimRequestMock(claimModel.getId().toString(), ClaimOperationReason.USER_REQUESTED, claimModel.getDonorParticipant());
        when(claimRepository.findById(any()))
                .thenReturn(Optional.of(claimModel));
        var result = Assertions.assertThrows(SoapFaultException.class, () -> claim.cancelClaim(request));
        Assertions.assertEquals("Participant is not allowed to access this resource.", result.getNotification().getDetail());
        Mockito.verify(ownerRepository, never()).findByKey(any());
        Mockito.verify(claimRepository, times(0)).update(any());
    }
}
