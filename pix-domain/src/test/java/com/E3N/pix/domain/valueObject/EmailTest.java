package com.E3N.pix.domain.valueObject;

import com.E3N.pix.domain.UnitTest;
import com.E3N.pix.domain.valueObject.email.Email;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class EmailTest extends UnitTest {
    @ParameterizedTest
    @ValueSource(strings = {
            "user@example.com", "first.last@empresa.com.br",
            "user+tag@sub.domain.io", "a_b-c%d@x-y.org"
    })
    void validEmails(String emailString) {
        var email = Email.getInstance(emailString);
        Assertions.assertFalse(email.getNotification().hasError());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", "plain", "@example.com", "user@", "user@localhost",
            "a..b@x.com", ".user@x.com", "user.@x.com",
            "user@-x.com", "user@x-.com", "user@x.c", "user @x.com"
    })
    void invalidEmails(String emailString) {
        var email = Email.getInstance(emailString);
        Assertions.assertTrue(email.getNotification().hasError());
    }
}
