package com.E3N.dict.application.modules.claim;

import com.E3N.dict.application.UnitTest;
import com.E3N.dict.application.claim.CompleteClaimUseCase;
import com.E3N.dict.application.claim.dto.createClaim.ClaimOutputDto;
import com.E3N.dict.application.modules.claim.mocks.ClaimMock;
import com.E3N.dict.application.modules.ownership.mock.OwnerMock;
import com.E3N.dict.domain.modules.claim.ClaimRepositoryInterface;
import com.E3N.dict.domain.modules.claim.StatusClaim;
import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.test.Owner.RandomParticipant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.*;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class CompleteClaimUseCaseTest extends UnitTest {

    @Mock
    private ClaimRepositoryInterface claimRepository;

    @Mock
    private OwnerRepositoryInterface ownerRepository;

    @InjectMocks
    private CompleteClaimUseCase useCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        Mockito.reset(claimRepository, ownerRepository);
    }

    @Test
    void givenValidRequest_whenCalling_execute_shouldReturnNotification_withClaimNotFound() {
        when(claimRepository.findById(any()))
                .thenReturn(Optional.empty());
        var result = (Notification) useCase.execute(UUID.randomUUID().toString(), RandomParticipant.getParticipant())
                .fold(notification -> notification, dto -> dto);
        Assertions.assertInstanceOf(Notification.class, result);
        Assertions.assertEquals("Claim not found.", result.getDetail());
        Mockito.verify(ownerRepository, times(0)).findByKey(any());
        Mockito.verify(ownerRepository, times(0)).findByTaxIdNumber(any());
    }

    @ParameterizedTest
    @CsvSource({
            "PORTABILITY",
            "OWNERSHIP"
    })
    void givenInvalidRequest_whenCalling_execute_shouldReturnNotification_withStatusClaimShouldBeComplete(String typeClaim){
        var donor = OwnerMock.getOwnerWithPhoneKey(TypePerson.NATURAL_PERSON);
        var claimer = OwnerMock.getOwner(TypePerson.LEGAL_PERSON);
        var claim = ClaimMock.mockClaim(claimer, donor, TypeClaim.valueOf(typeClaim));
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
        var result = (Notification) useCase.execute(claim.getId().toString(), claim.getClaimerParticipant())
                .fold(notification -> notification, dto -> null);
        Assertions.assertInstanceOf(Notification.class, result);
        Assertions.assertEquals("Status Claim must be CONFIRMED to complete it.", result.getDetail());
        Mockito.verify(ownerRepository, never()).findByTaxIdNumber(any());
        Mockito.verify(ownerRepository, never()).findByKey(any());
        Mockito.verify(ownerRepository, never()).update(any());
        Mockito.verify(claimRepository, never()).update(any());
    }

    @ParameterizedTest
    @CsvSource({
            "PORTABILITY",
            "OWNERSHIP"
    })
    void givenValidRequest_whenCalling_execute_shouldReturnClaimOutput(String typeClaim) {
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class, CALLS_REAL_METHODS)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var donor = OwnerMock.getOwnerWithPhoneKey(TypePerson.NATURAL_PERSON);
            var claimer = OwnerMock.getOwner(TypePerson.LEGAL_PERSON);
            var claim = ClaimMock.mockClaim(claimer, donor, TypeClaim.valueOf(typeClaim));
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
            var result = (ClaimOutputDto) useCase.execute(claim.getId().toString(), claim.getClaimerParticipant())
                    .fold(notification -> null, dto -> dto);
            Assertions.assertInstanceOf(ClaimOutputDto.class, result);
            Assertions.assertEquals(claim.getId().toString(), result.id());
            Mockito.verify(ownerRepository, times(2)).update(any());
            Mockito.verify(claimRepository, times(1)).update(any());
        }
    }
}
