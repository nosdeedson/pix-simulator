package com.E3N.soap.endpoints.claim;

import com.E3N.dict.domain.modules.claim.StatusClaim;
import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.infrastructure.modules.claim.ClaimRepositoryImpl;
import com.E3N.dict.infrastructure.modules.ownership.owner.OwnerRepositoryImpl;
import com.E3N.dict.soap.contract.CompleteClaimResponse;
import com.E3N.dict.soap.endpoints.Claim;
import com.E3N.dict.soap.exceptionHandler.SoapFaultException;
import com.E3N.soap.mocks.claim.ClaimSoapMock;
import com.E3N.soap.mocks.claim.CompleteClaimMock;
import com.E3N.soap.mocks.entryKey.OwnerMock;
import com.E3N.test.Owner.RandomParticipant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;

@ExtendWith(MockitoExtension.class)
public class CompleteClaimTest {

    @Mock
    private OwnerRepositoryImpl ownerRepository;

    @Mock
    private ClaimRepositoryImpl claimRepository;

    private Claim claimEndpoint;

    @BeforeEach
    void setUp(){
        claimEndpoint = new Claim(claimRepository, ownerRepository);
    }

    @Test
    void shouldBeInstantiated() {
        Assertions.assertNotNull(ownerRepository);
        Assertions.assertNotNull(claimRepository);
        Assertions.assertNotNull(claimEndpoint);
    }

    @Test
    void givenANoExistentClaim_whenCalling_completeClaim_shouldReturnClaimNotFound(){
        when(claimRepository.findById(any()))
                .thenReturn(Optional.empty());
        var request = CompleteClaimMock.getRequest(UUID.randomUUID().toString(), RandomParticipant.getParticipant());
        var result = (SoapFaultException) Assertions.assertThrows(SoapFaultException.class, () -> claimEndpoint.completeClaim(request));
        Assertions.assertEquals("Claim not found.", result.getNotification().getDetail());
    }

    @Test
    void givenInvalidClaimRequest_whenCalling_completeClaim_shouldReturnParticipantCannotChangeClaim(){
        var expectedMessage = "Participant can not complete the claim.";
        var donor = OwnerMock.createOwner(TypePerson.LEGAL_PERSON);
        var claimer = OwnerMock.createOwner(TypePerson.NATURAL_PERSON);
        var claim = ClaimSoapMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
        var request = CompleteClaimMock.getRequest(claim.getId().toString(), claim.getDonorParticipant());
        when(claimRepository.findById(any()))
                .thenReturn(Optional.of(claim));
        var result = (SoapFaultException) Assertions.assertThrows(SoapFaultException.class, () -> claimEndpoint.completeClaim(request));
        Assertions.assertEquals(expectedMessage, result.getNotification().getDetail());
    }

    @Test
    void givenInvalidClaimRequest_whenCalling_completeClaim_shouldReturnStatusClaimMustBeConfirmed(){
        var expectedMessage = "Status Claim must be CONFIRMED to complete it.";
        var donor = OwnerMock.createOwner(TypePerson.LEGAL_PERSON);
        var claimer = OwnerMock.createOwner(TypePerson.NATURAL_PERSON);
        var claim = ClaimSoapMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
        var request = CompleteClaimMock.getRequest(claim.getId().toString(), claim.getClaimerParticipant());
        when(claimRepository.findById(any()))
                .thenReturn(Optional.of(claim));
        var result = (SoapFaultException) Assertions.assertThrows(SoapFaultException.class, () -> claimEndpoint.completeClaim(request));
        Assertions.assertEquals(expectedMessage, result.getNotification().getDetail());
    }

    @Test
    void givenInvalidClaimRequest_whenCalling_completeClaim_shouldReturnCompleteClaimResponse(){
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class, Mockito.CALLS_REAL_METHODS)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var donor = OwnerMock.createOwner(TypePerson.NATURAL_PERSON);
            var claimer = OwnerMock.createOwner(TypePerson.LEGAL_PERSON);
            var claim = ClaimSoapMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
            claim.updateStatus(StatusClaim.CONFIRMED);
            mockedStatic.when(Instant::now).thenReturn(today);
            when(claimRepository.findById(any()))
                    .thenReturn(Optional.of(claim));
            when(ownerRepository.findByKey(claim.getKeyClaimed()))
                    .thenReturn(Optional.of(donor));
            when(ownerRepository.findByTaxIdNumber(anyString()))
                    .thenReturn(Optional.of(claimer));
            when(ownerRepository.update(any()))
                    .thenReturn(donor);
            when(ownerRepository.update(any()))
                    .thenReturn(claimer);
            when(claimRepository.update(any()))
                    .thenReturn(claim);
            var request = CompleteClaimMock.getRequest(claim.getId().toString(), claim.getClaimerParticipant());
            var result = claimEndpoint.completeClaim(request);
            Assertions.assertInstanceOf(CompleteClaimResponse.class, result);
            Assertions.assertEquals(claim.getKeyClaimed(), result.getClaim().getKey());
        }
    }
}
