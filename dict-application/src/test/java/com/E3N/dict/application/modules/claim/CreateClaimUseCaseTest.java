package com.E3N.dict.application.modules.claim;

import com.E3N.dict.application.UnitTest;
import com.E3N.dict.application.claim.CreateClaimUseCase;
import com.E3N.dict.application.claim.dto.createClaim.ClaimOutputDto;
import com.E3N.dict.application.modules.claim.mocks.ClaimDtoMock;
import com.E3N.dict.application.modules.claim.mocks.ClaimMock;
import com.E3N.dict.application.modules.ownership.mock.OwnerMock;
import com.E3N.dict.domain.modules.claim.ClaimRepositoryInterface;
import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.service.Either;
import com.E3N.test.Owner.RandomCpfMock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

public class CreateClaimUseCaseTest extends UnitTest {

    @Mock
    private ClaimRepositoryInterface claimRepository;

    @Mock
    private OwnerRepositoryInterface ownerRepository;

    @InjectMocks
    private CreateClaimUseCase useCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        Mockito.reset(claimRepository, ownerRepository);
    }

    @Test
    void givenValidDto_whenCallingExecute_shouldReturnClaimerNotFound() {
        Mockito.when(ownerRepository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(
                anyString(), anyString(), anyString(), anyString()
        )).thenReturn(Optional.empty());
        var dto = ClaimDtoMock.getClaimDto(TypePerson.NATURAL_PERSON, TypeClaim.OWNERSHIP, TypeKey.EMAIL, null, null, RandomCpfMock.getRandomCFP());
        var result = useCase.execute(dto);
        Notification notification = null;
        ClaimOutputDto claim = null;
        if (result instanceof Either.Left<Notification, ClaimOutputDto>(Notification value)) {
            notification = value;
        } else if (result instanceof Either.Right<Notification, ClaimOutputDto>(ClaimOutputDto value)) {
            claim = value;
        }
        Assertions.assertNull(claim);
        Assertions.assertNotNull(notification);
        Assertions.assertEquals("Claimer not found.", notification.getDetail());
        Mockito.verify(ownerRepository, Mockito.times(0)).findByKey(anyString());
        Mockito.verifyNoInteractions(claimRepository);
    }

    @Test
    void givenValidDto_whenCallingExecute_shouldReturnDonorNotFound() {
        var claimer = OwnerMock.getOwner(TypePerson.NATURAL_PERSON);
        Mockito.when(ownerRepository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(
                anyString(), anyString(), anyString(), anyString()
        )).thenReturn(Optional.of(claimer));

        Mockito.when(ownerRepository.findByKey(anyString()))
                .thenReturn(Optional.empty());
        var dto = ClaimDtoMock.getClaimDto(TypePerson.NATURAL_PERSON, TypeClaim.OWNERSHIP, TypeKey.EMAIL,
                claimer.getAccounts().getFirst().getNumber().getNumber(),
                claimer.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey(), RandomCpfMock.getRandomCFP()
        );
        var result = useCase.execute(dto);
        Notification notification = null;
        ClaimOutputDto claim = null;
        if (result instanceof Either.Left<Notification, ClaimOutputDto>(Notification value)) {
            notification = value;
        } else if (result instanceof Either.Right<Notification, ClaimOutputDto>(ClaimOutputDto value)) {
            claim = value;
        }
        Assertions.assertNull(claim);
        Assertions.assertNotNull(notification);
        Assertions.assertEquals("Donor not found", notification.getDetail());
        Mockito.verifyNoInteractions(claimRepository);
    }

    @Test
    void givenValidDto_whenCallingExecute_shouldReturnEntryKeyFromClaimService() {
        var claimer = OwnerMock.getOwner(TypePerson.NATURAL_PERSON);
        Mockito.when(ownerRepository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(
                anyString(), anyString(), anyString(), anyString()
        )).thenReturn(Optional.of(claimer));
        var donor = OwnerMock.getOwner(TypePerson.LEGAL_PERSON);
        Mockito.when(ownerRepository.findByKey(anyString()))
                .thenReturn(Optional.of(donor));

        var dto = ClaimDtoMock.getClaimDto(TypePerson.NATURAL_PERSON, TypeClaim.OWNERSHIP, TypeKey.EMAIL,
                claimer.getAccounts().getFirst().getNumber().getNumber(),
                "any-key", RandomCpfMock.getRandomCFP()
        );
        var result = (Notification) useCase.execute(dto).fold(notification -> notification, dto1 -> dto1);
        Assertions.assertNotNull(result);
        Assertions.assertEquals("Key not found.", result.getDetail());
        Mockito.verifyNoInteractions(claimRepository);
    }

    @Test
    void givenValidDto_whenCallingExecute_shouldSaveClaimAsPortability() {
        var claimer = OwnerMock.getOwner(TypePerson.NATURAL_PERSON);
        Mockito.when(ownerRepository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(
                anyString(), anyString(), anyString(), anyString()
        )).thenReturn(Optional.of(claimer));
        var donor = OwnerMock.getOwner(TypePerson.LEGAL_PERSON);
        var expectedKey = donor.getAccounts().getFirst().getEntryKeys().getFirst();
        Mockito.when(ownerRepository.findByKey(anyString()))
                .thenReturn(Optional.of(donor));
        var claimToSave = ClaimMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
        Mockito.when(claimRepository.save(Mockito.any()))
                .thenReturn(claimToSave);
        var dto = ClaimDtoMock.getClaimDto(
                TypePerson.NATURAL_PERSON, TypeClaim.PORTABILITY, TypeKey.EMAIL,
                claimer.getAccounts().getFirst().getNumber().getNumber(), expectedKey.getKey().getKey(), claimer.getTaxIdNumber().getTaxIdNumber()
        );
        var result = (ClaimOutputDto) useCase.execute(dto).fold(notification -> notification, dto1 -> dto1);
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.id());
        Assertions.assertEquals(dto.claimerDto().taxIdNumber(), result.claimerDto().taxIdNumber());
    }

    @Test
    void givenValidDto_whenCallingExecute_shouldSaveClaimAsOwnership() {
        var claimer = OwnerMock.getOwner(TypePerson.NATURAL_PERSON);
        Mockito.when(ownerRepository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(
                anyString(), anyString(), anyString(), anyString()
        )).thenReturn(Optional.of(claimer));
        var donor = OwnerMock.getOwnerWithPhoneKey(TypePerson.LEGAL_PERSON);
        var expectedKey = donor.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        Mockito.when(ownerRepository.findByKey(anyString()))
                .thenReturn(Optional.of(donor));
        var claimToSave = ClaimMock.mockClaim(claimer, donor, TypeClaim.OWNERSHIP);
        Mockito.when(claimRepository.save(any()))
                .thenReturn(claimToSave);
        var dto = ClaimDtoMock.getClaimDto(
                TypePerson.NATURAL_PERSON, TypeClaim.OWNERSHIP, TypeKey.PHONE,
                claimer.getAccounts().getFirst().getNumber().getNumber(), expectedKey, claimer.getTaxIdNumber().getTaxIdNumber()
        );
        var result = (ClaimOutputDto) useCase.execute(dto).fold(notification -> notification, dto1 -> dto1);
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.id());
        Assertions.assertEquals(dto.claimerDto().taxIdNumber(), result.claimerDto().taxIdNumber());
    }
}
