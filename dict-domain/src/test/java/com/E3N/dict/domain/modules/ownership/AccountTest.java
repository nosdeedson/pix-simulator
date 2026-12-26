package com.E3N.dict.domain.modules.ownership;

import com.E3N.dict.domain.UnitTest;
import com.E3N.dict.domain.mocks.ownership.AccountMock;
import com.E3N.dict.domain.mocks.ownership.EntryKeyMock;
import com.E3N.dict.domain.mocks.ownership.UpdateEntryKeyDtoMock;
import com.E3N.dict.domain.modules.ownership.account.Account;
import com.E3N.dict.domain.modules.ownership.account.AccountType;
import com.E3N.dict.domain.modules.ownership.entryKey.EntryKey;
import com.E3N.dict.domain.modules.ownership.entryKey.Reason;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.test.Owner.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

public class AccountTest extends UnitTest {

    @ParameterizedTest
    @MethodSource("provider")
    public void givenValidAttributes_shouldReturnAnAccount(
            final String branch,
            final String number,
            final String participant,
            final AccountType type,
            final String opening,
            final EntryKey entryKey
    ) {
        var result = Account.getInstance(
                branch,
                number,
                participant,
                type,
                opening,
                entryKey
        );
        Assertions.assertInstanceOf(Account.class, result);
        Assertions.assertNotNull(result.getId());
        Assertions.assertEquals(type, result.getType());
        Assertions.assertEquals(number, result.getNumber().getNumber());
        Assertions.assertEquals(branch, result.getBranch().getBranch());
        Assertions.assertInstanceOf(Instant.class, result.getOpeningDate());
        Assertions.assertEquals(participant, result.getParticipant().getParticipant());
        Assertions.assertEquals(1, result.getEntryKeys().size());
    }

    static List<Arguments> provider() {
        return List.of(
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyCnpj()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.OTHR, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyCpf()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.SLRY, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyEmail()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.SVGS, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyEVP()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.TRAN, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyPhone()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.TRAN, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyCnpj()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.OTHR, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyCpf()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.SLRY, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyEmail()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.SVGS, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyEVP()),
                Arguments.of(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                        RandomParticipant.getParticipant(), AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyPhone())
        );
    }

    @ParameterizedTest
    @MethodSource("invalidProvider")
    public void givenInvalidAttributes_shouldReturnAnAccountWithNotification(
            final String branch,
            final String number,
            final String participant,
            final AccountType type,
            final String opening,
            final EntryKey entryKey
    ) {
        var result = Account.getInstance(
                branch,
                number,
                participant,
                type,
                opening,
                entryKey
        );
        Assertions.assertInstanceOf(Account.class, result);
        Assertions.assertInstanceOf(Notification.class, result.getNotification());
        Assertions.assertTrue(Arrays.asList(
                        "Branch is required.",
                        "Branch is invalid.",
                        "Account Number is required.",
                        "Account Number is invalid.",
                        "OpeningDate is required.",
                        "Account Type is required.",
                        "Participant should not be null.",
                        "Participant is invalid.",
                        "11111111111111 is invalid."
                )
                .contains(result.getNotification().getViolations().getFirst().reason()));
    }

    static List<Arguments> invalidProvider() {
        return List.of(
                Arguments.of("100000", "1234", "00000000", AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("2", "qqqq", "04332281", AccountType.OTHR, "32/08/1980", EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("01", "1234", "08357240", AccountType.SLRY, "12/13/1990", EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("1", "12345678998765432112a", "13673855", AccountType.SVGS, "01/02/2026", EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("1", "1234", "18188384", AccountType.TRAN, "12/08/202222", EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("00014", "1234X", "18236120", AccountType.TRAN, "12/08/1999", EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("1000", "1234xgg", "1823612022", AccountType.OTHR, "12/09/2023", EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("1", "1234", "27351731", null, "12/11/1980", EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("1", "1234", "3050754100", AccountType.SVGS, "12/12/1980", EntryKeyMock.getEntryKeyPhone()),
                Arguments.of("1", "1234", null, AccountType.CACC, "12/10/1980", EntryKeyMock.getInvalidEntryKeyCnpj(1))
        );
    }

    @Test
    public void givenAValidEntryKey_whenCallingAddKey_shouldAddItToAccount() {
        var key = EntryKeyMock.getEntryKeyCnpj();
        var account = AccountMock.getRandomAccountWithSpecificEntryKey(key);
        Assertions.assertEquals(key.getKey().getKey(), account.getEntryKeys().getFirst().getKey().getKey());
        Assertions.assertEquals(1, account.getEntryKeys().size());
        var anotherKey = EntryKeyMock.getEntryKeyEmail();
        account.addKey(anotherKey);
        Assertions.assertEquals(2, account.getEntryKeys().size());
        Assertions.assertEquals(key.getKey().getKey(), account.getEntryKeys().getFirst().getKey().getKey());
        Assertions.assertEquals(anotherKey.getKey().getKey(), account.getEntryKeys().getLast().getKey().getKey());
        Assertions.assertFalse(account.getNotification().hasError());
    }

    @Test
    public void givenInvalidEntryKey_whenCallingAddKey_shouldReturnAccountWithNotification() {
        var key = EntryKeyMock.getEntryKeyCnpj();
        var account = AccountMock.getRandomAccountWithSpecificEntryKey(key);
        Assertions.assertEquals(key.getKey().getKey(), account.getEntryKeys().getFirst().getKey().getKey());
        Assertions.assertEquals(1, account.getEntryKeys().size());
        var invalidKey = EntryKeyMock.getEntryKeyInvalidEmail();
        account.addKey(invalidKey);
        Assertions.assertEquals(2, account.getEntryKeys().size());
        Assertions.assertEquals(key.getKey().getKey(), account.getEntryKeys().getFirst().getKey().getKey());
        Assertions.assertNull(account.getEntryKeys().getLast().getKey());
        Assertions.assertTrue(account.getNotification().hasError());
    }

    @Test
    public void givenExistingAccountNumberAndParticipant_whenCallingSameParticipant_shouldReturnTrue() {
        var entryKey = EntryKeyMock.getEntryKeyCnpj();
        var account = AccountMock.getRandomAccountWithSpecificEntryKey(entryKey);
        var expectedAccountNumber = account.getNumber().getNumber();
        var expectedParticipant = account.getParticipant().getParticipant();
        Assertions.assertTrue(account.sameParticipant(expectedParticipant, expectedAccountNumber));
    }

    @Test
    public void givenNotExistingAccountNumberAndParticipant_whenCallingSameParticipant_shouldReturnFalse() {
        var entryKey = EntryKeyMock.getEntryKeyCnpj();
        var account = AccountMock.getRandomAccountWithSpecificEntryKey(entryKey);
        var expectedAccountNumber = RandomAccountMock.randomAccountNumber();
        var expectedParticipant = RandomParticipant.getParticipant();
        Assertions.assertFalse(account.sameParticipant(expectedParticipant, expectedAccountNumber));
    }

    @Test
    public void givenValidValues_whenCallingGetInstanceWithId_shouldReturnInstanceWithSameId() {
        var requestIdExpected = UUID.randomUUID().toString();
        var entryKeys = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, requestIdExpected);
        var idExpected = UUID.randomUUID();
        var createdAtExpected = Instant.parse("2007-12-03T10:15:30.00Z");
        var updatedAtExpected = Instant.parse("2007-12-03T10:15:30.00Z");

        var oldAccount = Account.getInstance(idExpected, createdAtExpected, updatedAtExpected, null, "1234",
                RandomAccountMock.randomAccountNumber(), RandomParticipant.getParticipant(), AccountType.CACC, Instant.now(), List.of(entryKeys));
        Assertions.assertNotNull(oldAccount);
        Assertions.assertInstanceOf(Account.class, oldAccount);
        Assertions.assertEquals(idExpected, oldAccount.getId());
        Assertions.assertEquals(createdAtExpected, oldAccount.getCreatedAt());
        Assertions.assertNull(oldAccount.getDeletedAt());
        Assertions.assertEquals(entryKeys.getId().toString(), oldAccount.getEntryKeys().getFirst().getId().toString());
    }

    @ParameterizedTest
    @MethodSource("provideValidDtoToUpdateEntryKey")
    void givenValidUpdateDto_whenCalling_update_shouldReturnAccountWithoutNotificationError(EntryKey key, String stringReason) {
        var reason = Reason.valueOf(stringReason);
        var account = AccountMock.getRandomAccountWithSpecificEntryKey(key);
        var dto = UpdateEntryKeyDtoMock.getUpdateEntryKeyValid(
                account.getParticipant().getParticipant(),
                key, RandomCpfMock.getRandomCFP(), reason);

        account.update(dto);
        Assertions.assertFalse(account.getNotification().hasError());
    }

    static List<Arguments> provideValidDtoToUpdateEntryKey() {
        return List.of(
                Arguments.of(EntryKeyMock.getEntryKeyEmail(), "RFB_VALIDATION"),
                Arguments.of(EntryKeyMock.getEntryKeyEmail(), "RECONCILIATION"),
                Arguments.of(EntryKeyMock.getEntryKeyEmail(), "USER_REQUESTED"),
                Arguments.of(EntryKeyMock.getEntryKeyEmail(), "BRANCH_TRANSFER"),

                Arguments.of(EntryKeyMock.getEntryKeyPhone(), "RFB_VALIDATION"),
                Arguments.of(EntryKeyMock.getEntryKeyPhone(), "RECONCILIATION"),
                Arguments.of(EntryKeyMock.getEntryKeyPhone(), "USER_REQUESTED"),
                Arguments.of(EntryKeyMock.getEntryKeyPhone(), "BRANCH_TRANSFER"),

                Arguments.of(EntryKeyMock.getEntryKeyCpf(), "RFB_VALIDATION"),
                Arguments.of(EntryKeyMock.getEntryKeyCpf(), "RECONCILIATION"),
                Arguments.of(EntryKeyMock.getEntryKeyCpf(), "USER_REQUESTED"),
                Arguments.of(EntryKeyMock.getEntryKeyCpf(), "BRANCH_TRANSFER"),

                Arguments.of(EntryKeyMock.getEntryKeyCnpj(), "RFB_VALIDATION"),
                Arguments.of(EntryKeyMock.getEntryKeyCnpj(), "RECONCILIATION"),
                Arguments.of(EntryKeyMock.getEntryKeyCnpj(), "USER_REQUESTED"),
                Arguments.of(EntryKeyMock.getEntryKeyCnpj(), "BRANCH_TRANSFER"),

                Arguments.of(EntryKeyMock.getEntryKeyEVP(), "BRANCH_TRANSFER"),
                Arguments.of(EntryKeyMock.getEntryKeyEVP(), "RFB_VALIDATION"),
                Arguments.of(EntryKeyMock.getEntryKeyEVP(), "RECONCILIATION")
        );
    }

    @ParameterizedTest
    @MethodSource("provideInvalidDtoToUpdateEntryKey")
    void givenInvalidDto_whenCalling_update_shouldReturnAccountWithNotification(EntryKey key, String stringReason) {
        var reason = Reason.valueOf(stringReason);
        var account = AccountMock.getRandomAccountWithSpecificEntryKey(key);
        var invalidDto = UpdateEntryKeyDtoMock.getInvalidDto(reason);
        account.update(invalidDto);
        Assertions.assertTrue(account.getNotification().hasError());
    }

    static List<Arguments> provideInvalidDtoToUpdateEntryKey() {
        return List.of(
                Arguments.of(EntryKeyMock.getEntryKeyEVP(), "ACCOUNT_CLOSURE"),
                Arguments.of(EntryKeyMock.getEntryKeyEVP(), "FRAUD"),
                Arguments.of(EntryKeyMock.getEntryKeyEVP(), "PARTICIPANT_EXCLUSION"),
                Arguments.of(EntryKeyMock.getEntryKeyEVP(), "USER_REQUESTED"),

                Arguments.of(EntryKeyMock.getEntryKeyEmail(), "ACCOUNT_CLOSURE"),
                Arguments.of(EntryKeyMock.getEntryKeyEmail(), "FRAUD"),
                Arguments.of(EntryKeyMock.getEntryKeyEmail(), "PARTICIPANT_EXCLUSION"),

                Arguments.of(EntryKeyMock.getEntryKeyCnpj(), "ACCOUNT_CLOSURE"),
                Arguments.of(EntryKeyMock.getEntryKeyCnpj(), "FRAUD"),
                Arguments.of(EntryKeyMock.getEntryKeyCnpj(), "PARTICIPANT_EXCLUSION"),

                Arguments.of(EntryKeyMock.getEntryKeyCpf(), "ACCOUNT_CLOSURE"),
                Arguments.of(EntryKeyMock.getEntryKeyCpf(), "FRAUD"),
                Arguments.of(EntryKeyMock.getEntryKeyCpf(), "PARTICIPANT_EXCLUSION"),

                Arguments.of(EntryKeyMock.getEntryKeyPhone(), "ACCOUNT_CLOSURE"),
                Arguments.of(EntryKeyMock.getEntryKeyPhone(), "FRAUD"),
                Arguments.of(EntryKeyMock.getEntryKeyPhone(), "PARTICIPANT_EXCLUSION")
        );
    }
}
