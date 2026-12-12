package com.E3N.pix.domain.modules.fundsRecovery;

import com.E3N.pix.domain.UnitTest;
import com.E3N.pix.domain.mocks.fundsRecovery.FundsRecoveryMock;
import com.E3N.pix.domain.validation.Violation;
import com.E3N.test.Owner.RandomKeysMock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.UUID;

public class FundsRecoveryTest extends UnitTest {

    @ParameterizedTest
    @CsvSource({
            "true, false, false",
            "false, true, false",
            "false, false, true",
            "true, true, true",

    })
    void givenInvalidAttributes_whenCalling_validate_shouldReturn_notification(
            boolean invalidE2E,
            boolean invalidEmail,
            boolean invalidPhone
    ) {
        var e2e = invalidE2E ? FundsRecoveryMock.getInvalidE2E() : FundsRecoveryMock.getEndToEndId();
        var email = invalidEmail ? RandomKeysMock.randomInvalidEmails() : RandomKeysMock.randomEmails();
        var phone = invalidPhone ? RandomKeysMock.randomInvalidPhoneNumber() : RandomKeysMock.randomPhone();
        var expectedErrors = List.of(
               "EndToEndId is not valid.",
               "Email is not valid.",
               "Phone is not valid"
        );
        var fundsRecovery = FundsRecoveryMock.fundsRecoveryMock(
                email,
                FlowType.AUTOMATED,
                phone,
                e2e,
                SituationType.ACCOUNT_TAKEOVER,
                "anything",
                UUID.randomUUID().toString()
        );
        Assertions.assertTrue(fundsRecovery.getNotification().hasError());
        Assertions.assertTrue(expectedErrors.containsAll(
                fundsRecovery.getNotification().getViolations().stream().map(Violation::reason).toList()
        ));
    }

    @Test
    void givenValidAttributes_whenCalling_validate_shouldReturn_FundsRecovery(){
        var fundsRecovery = FundsRecoveryMock.fundsRecoveryMock(
                RandomKeysMock.randomEmails(),
                FlowType.AUTOMATED,
                RandomKeysMock.randomPhone(),
                FundsRecoveryMock.getEndToEndId(),
                SituationType.ACCOUNT_TAKEOVER,
                "anything",
                UUID.randomUUID().toString()
        );
        Assertions.assertFalse(fundsRecovery.getNotification().hasError());
    }
}
