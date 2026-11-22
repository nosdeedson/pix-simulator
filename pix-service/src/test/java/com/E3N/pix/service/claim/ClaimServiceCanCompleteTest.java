package com.E3N.pix.service.claim;

import com.E3N.pix.domain.modules.claim.StatusClaim;
import com.E3N.pix.domain.modules.claim.TypeClaim;
import com.E3N.pix.domain.shared.TypeKey;
import com.E3N.pix.domain.validation.Notification;
import com.E3N.pix.service.UniTest;
import com.E3N.pix.service.mocks.ClaimServiceMock;
import com.E3N.pix.service.ownership.mocks.OwnerMock;
import com.E3N.test.Owner.RandomKeysMock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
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
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var claimer = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEVP(), TypeKey.EVP);
            var donor = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEmails(), TypeKey.EMAIL);
            var claim = ClaimServiceMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
            var service = new ClaimService();
            mockedStatic.when(Instant::now).thenReturn(today);
            claim.updateStatus(StatusClaim.CONFIRMED);
            var completeClaim = service.canComplete(claim, donor.getAccounts().getFirst().getParticipant().getParticipant());
            Assertions.assertNull(completeClaim);
        }
    }

    @Test
    void givenValidClaim_whenClaimerTriesToComplete_shouldReturnNull_whenStatusClaimIsConfirmedAndTyeIsOwnership() {
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var claimer = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEVP(), TypeKey.EVP);
            var donor = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomPhone(), TypeKey.PHONE);
            var claim = ClaimServiceMock.mockClaim(claimer, donor, TypeClaim.OWNERSHIP);
            var service = new ClaimService();
            mockedStatic.when(Instant::now).thenReturn(today);
            claim.updateStatus(StatusClaim.CONFIRMED);
            var completeClaim = service.canComplete(claim, donor.getAccounts().getFirst().getParticipant().getParticipant());
            Assertions.assertNull(completeClaim);
        }
    }

    @Test
    void givenValidClaim_whenClaimerTriesToComplete_shouldReturnNull_whenStatusClaimDoesNotPermitChange() {
        try (MockedStatic<Instant> mockedStatic = Mockito.mockStatic(Instant.class)) {
            var today = Instant.now();
            var eightDaysAgo = today.minus(8, ChronoUnit.DAYS);
            mockedStatic.when(Instant::now).thenReturn(eightDaysAgo);
            var claimer = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEVP(), TypeKey.EVP);
            var donor = OwnerMock.mockOwnerPassingKey(RandomKeysMock.randomEmails(), TypeKey.EMAIL);
            var claim = ClaimServiceMock.mockClaim(claimer, donor, TypeClaim.PORTABILITY);
            var service = new ClaimService();
            mockedStatic.when(Instant::now).thenReturn(today);
            var completeClaim = service.canComplete(claim, donor.getAccounts().getFirst().getParticipant().getParticipant());
            Assertions.assertNull(completeClaim);
        }
    }
}
