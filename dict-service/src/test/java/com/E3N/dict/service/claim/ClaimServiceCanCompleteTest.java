package com.E3N.dict.service.claim;

import com.E3N.dict.domain.modules.claim.StatusClaim;
import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.service.UniTest;
import com.E3N.dict.service.mocks.ClaimServiceMock;
import com.E3N.dict.service.ownership.mocks.OwnerMock;
import com.E3N.test.Owner.RandomKeysMock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class ClaimServiceCanCompleteTest extends UniTest {

    @Test
    void givenValidClaim_whenDonorTriesToComplete_shouldReturnNotification() {
        var claimer = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEVP(), TypeKey.EVP);
        var donor = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEmails(), TypeKey.EMAIL);
        var claim = ClaimServiceMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
        var service = new ClaimService();
        var completeClaim = service.canComplete(claim, donor.getAccounts().getFirst().getParticipant().getParticipant());
        Assertions.assertInstanceOf(Notification.class, completeClaim);
        Assertions.assertEquals("Participant can not complete the claim.", completeClaim.getDetail());
    }

    @Test
    void givenValidClaim_whenClaimerTriesToComplete_shouldReturnNull_whenStatusClaimIsConfirmedAndTyeIsPortability() {
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class, Mockito.CALLS_REAL_METHODS)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var claimer = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEVP(), TypeKey.EVP);
            var donor = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEmails(), TypeKey.EMAIL);
            var claim = ClaimServiceMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
            var service = new ClaimService();
            mockedStatic.when(Instant::now).thenReturn(today);
            claim.updateStatus(StatusClaim.CONFIRMED);
            var completeClaim = service.canComplete(claim, claimer.getAccounts().getFirst().getParticipant().getParticipant());
            Assertions.assertNull(completeClaim);
        }
    }

    @Test
    void givenValidClaim_whenClaimerTriesToComplete_shouldReturnNull_whenStatusClaimIsConfirmedAndTyeIsOwnership() {
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class, Mockito.CALLS_REAL_METHODS)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var claimer = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEVP(), TypeKey.EVP);
            var donor = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomPhone(), TypeKey.PHONE);
            var claim = ClaimServiceMock.mockClaim(claimer, donor, TypeClaim.OWNERSHIP);
            var service = new ClaimService();
            mockedStatic.when(Instant::now).thenReturn(today);
            claim.updateStatus(StatusClaim.CONFIRMED);
            var completeClaim = service.canComplete(claim, claimer.getAccounts().getFirst().getParticipant().getParticipant());
            Assertions.assertNull(completeClaim);
        }
    }

    @Test
    void givenValidClaim_whenClaimerTriesToComplete_shouldReturnNull_whenStatusClaimDoesNotPermitChange() {
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class, Mockito.CALLS_REAL_METHODS)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var claimer = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEVP(), TypeKey.EVP);
            var donor = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEmails(), TypeKey.EMAIL);
            var claim = ClaimServiceMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
            var service = new ClaimService();
            claim.updateStatus(StatusClaim.CONFIRMED);
            mockedStatic.when(Instant::now).thenReturn(today);
            var completeClaim = service.canComplete(claim, claimer.getAccounts().getFirst().getParticipant().getParticipant());
            Assertions.assertNull(completeClaim);
        }
    }

    @ParameterizedTest
    @CsvSource({
            "CANCELLED",
            "COMPLETED",
            "WAITING_RESOLUTION",
            "OPEN"
    })
    void givenValidClaim_whenClaimerTriesToComplete_shouldReturnNotification_whenStatusClaimIsOpen(String status) {
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class, Mockito.CALLS_REAL_METHODS)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var claimer = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEVP(), TypeKey.EVP);
            var donor = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEmails(), TypeKey.EMAIL);
            var claim = ClaimServiceMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
            var service = new ClaimService();
            claim.updateStatus(StatusClaim.valueOf(status));
            mockedStatic.when(Instant::now).thenReturn(today);
            var notification = service.canComplete(claim, claimer.getAccounts().getFirst().getParticipant().getParticipant());
            Assertions.assertNotNull(notification);
            Assertions.assertEquals("Status Claim must be CONFIRMED to complete it.", notification.getDetail());
        }
    }
}
