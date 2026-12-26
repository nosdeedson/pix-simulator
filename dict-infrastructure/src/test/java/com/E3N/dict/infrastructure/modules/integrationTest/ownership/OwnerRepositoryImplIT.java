package com.E3N.dict.infrastructure.modules.integrationTest.ownership;

import com.E3N.dict.domain.modules.ownership.account.Account;
import com.E3N.dict.domain.modules.ownership.account.AccountType;
import com.E3N.dict.domain.modules.ownership.entryKey.EntryKey;
import com.E3N.dict.domain.modules.ownership.entryKey.Reason;
import com.E3N.dict.domain.modules.ownership.owner.Owner;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.infrastructure.IntegrationTest;
import com.E3N.dict.infrastructure.modules.ownership.owner.OwnerRepositoryImpl;
import com.E3N.test.Owner.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class OwnerRepositoryImplIT extends IntegrationTest {

    @Autowired
    private OwnerRepositoryImpl repository;

    private Owner getOwner(TypePerson typePerson) {
        if (TypePerson.LEGAL_PERSON.equals(typePerson)) {
            var key = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, UUID.randomUUID().toString());
            var account = Account.getInstance(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(), RandomParticipant.getParticipant(), AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), key);
            return Owner.getInstance(RandomValidName.randomValidCompanyName(), RandomValidName.randomValidCompanyName(), RandomCNPJMock.getRandomCNPJ(), TypePerson.LEGAL_PERSON, account);
        }
        var key = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, UUID.randomUUID().toString());
        var account = Account.getInstance(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(), RandomParticipant.getParticipant(), AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), key);
        return Owner.getInstance(RandomValidName.randomValidName(), null, RandomCpfMock.getRandomCFP(), TypePerson.NATURAL_PERSON, account);
    }

    @Test
    void givenCorrectInjection_shouldRepositoryBeInstantiated() {
        Assertions.assertNotNull(repository);
    }

    @Test
    void givenValidTaxIdNumber_whenCalling_findByTaxIdNumber_shouldFindOwner() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var expectedTaxIdNumber = owner.getTaxIdNumber();
        var ownerJpa = repository.save(owner);
        Assertions.assertInstanceOf(Owner.class, ownerJpa);
        var findOne = repository.findByTaxIdNumber(expectedTaxIdNumber.getTaxIdNumber());
        Assertions.assertInstanceOf(Optional.class, findOne);
        Assertions.assertInstanceOf(Owner.class, findOne.get());
        Assertions.assertEquals(expectedTaxIdNumber.getTaxIdNumber(), findOne.get().getTaxIdNumber().getTaxIdNumber());
    }

    @Test
    void givenValidKey_whenCalling_findByKey_shouldFindOwner() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var expectedKeyToFind = owner.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        owner = repository.save(owner);
        Assertions.assertInstanceOf(Owner.class, owner);
        Assertions.assertEquals(1, owner.getAccounts().getFirst().getEntryKeys().size());
        var newKey = EntryKey.getInstance(RandomKeysMock.randomEVP(), TypeKey.EVP, Reason.USER_REQUESTED, UUID.randomUUID().toString());
        owner.getAccounts().getFirst().getEntryKeys().add(newKey);
        owner = repository.save(owner);

        var requestedOwner = repository.findByKey(expectedKeyToFind);
        Assertions.assertInstanceOf(Optional.class, requestedOwner);
        Assertions.assertInstanceOf(Owner.class, requestedOwner.get());
        Assertions.assertEquals(1, requestedOwner.get().getAccounts().getFirst().getEntryKeys().size());

    }

    @Test
    void givenInvalidKey_whenCalling_findByKey_shouldOptionalEmpty() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var expectedKeyToFind = "does-not-exist";
        owner = repository.save(owner);

        var requestedOwner = repository.findByKey(expectedKeyToFind);
        Assertions.assertInstanceOf(Optional.class, requestedOwner);
        Assertions.assertTrue(requestedOwner.isEmpty());
    }

    @Test
    void givenValidOwner_whenCalling_save_shouldReturnNaturalPerson() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var expectedTaxIdNumber = owner.getTaxIdNumber().getTaxIdNumber();
        var result = repository.save(owner);
        Assertions.assertInstanceOf(Owner.class, result);
        var validation = repository.findById(owner.getId());
        Assertions.assertInstanceOf(Optional.class, validation);
        Assertions.assertInstanceOf(Owner.class, validation.get());
        Assertions.assertEquals(expectedTaxIdNumber, result.getTaxIdNumber().getTaxIdNumber());
    }

    @Test
    void givenValidOwner_whenCalling_save_shouldReturnLegalPerson() {
        var owner = getOwner(TypePerson.LEGAL_PERSON);
        var expectedTaxIdNumber = owner.getTaxIdNumber().getTaxIdNumber();
        var result = repository.save(owner);
        Assertions.assertInstanceOf(Owner.class, result);
        var validation = repository.findById(owner.getId());
        Assertions.assertInstanceOf(Optional.class, validation);
        Assertions.assertInstanceOf(Owner.class, validation.get());
        Assertions.assertEquals(expectedTaxIdNumber, result.getTaxIdNumber().getTaxIdNumber());
    }

    @Test
    void givenValidId_whenCalling_delete_shouldDelete() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var expectedId = owner.getId();
        var result = repository.save(owner);
        Assertions.assertInstanceOf(Owner.class, result);
        repository.delete(expectedId);
        var shouldBeEmpty = repository.findById(expectedId);
        Assertions.assertInstanceOf(Optional.class, shouldBeEmpty);
        Assertions.assertTrue(shouldBeEmpty.isEmpty());
    }

    @Test
    void shouldFindAll() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var result = repository.save(owner);
        var owner1 = getOwner(TypePerson.NATURAL_PERSON);
        var result1 = repository.save(owner1);
        Assertions.assertInstanceOf(Owner.class, result);
        Assertions.assertInstanceOf(Owner.class, result1);
        var results = repository.findAll();
        Assertions.assertInstanceOf(List.class, results);
        Assertions.assertEquals(2, results.size());
    }

    @Test
    void givenValidAccount_whenCalling_addingNewAccount_shouldReturnOwnerWithTwoAccounts() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var result = repository.save(owner);
        Assertions.assertInstanceOf(Owner.class, result);
        var key = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, UUID.randomUUID().toString());
        var newAccount = Account.getInstance(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(), RandomParticipant.getParticipant(), AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), key);
        result.addNewAccountOrNewKey(newAccount);
        result = repository.update(result);
        Assertions.assertInstanceOf(Owner.class, result);
        var afterUpdate = repository.findById(result.getId());
        Assertions.assertEquals(2, afterUpdate.get().getAccounts().size());
    }

    @Test
    void givenValidKey_whenCalling_addingNewAccount_shouldJustAddNewKey() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var result = repository.save(owner);
        Assertions.assertInstanceOf(Owner.class, result);
        var key = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, UUID.randomUUID().toString());
        var account = owner.getAccounts().getLast();
        account.addKey(key);
        result = repository.update(owner);
        Assertions.assertInstanceOf(Owner.class, result);
        var afterUpdate = repository.findById(result.getId());
        Assertions.assertEquals(2, afterUpdate.get().getAccounts().getFirst().getEntryKeys().size());
    }

    @Test
    void givenValidValues_whenCalling_findByKeyAndTaxIdNumber_shouldReturnOwner() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var expectedKey = owner.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        var expectedTaxIdNumber = owner.getTaxIdNumber().getTaxIdNumber();
        repository.save(owner);
        var key = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, UUID.randomUUID().toString());
        var newAccount = Account.getInstance(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(),
                RandomParticipant.getParticipant(), AccountType.SLRY, "2026-09-14 16:17:55", key);
        owner.addNewAccountOrNewKey(newAccount);
        var expectedOwner = repository.update(owner);
        Assertions.assertEquals(2, expectedOwner.getAccounts().size());

        var wantedOwner = repository.findByKeyAndTaxIdNumber(expectedKey, expectedTaxIdNumber);

        Assertions.assertInstanceOf(Owner.class, wantedOwner.get());
        Assertions.assertEquals(expectedKey, wantedOwner.get().getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey());
        Assertions.assertEquals(expectedOwner.getTaxIdNumber().getTaxIdNumber(), wantedOwner.get().getTaxIdNumber().getTaxIdNumber());
    }

    @Test
    void givenValidValues_whenCalling_findByKeyAndTaxIdNumber_shouldReturnEmpty() {
        var expectedKey = RandomKeysMock.randomEmails();
        var expectedTaxIdNumber = RandomCpfMock.getRandomCFP();
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        repository.save(owner);
        var wantedOwner = repository.findByKeyAndTaxIdNumber(expectedKey, expectedTaxIdNumber);
        Assertions.assertInstanceOf(Optional.class, wantedOwner);
        Assertions.assertTrue(wantedOwner.isEmpty());
    }

    @Test
    void givenValidValues_whenCalling_findByKeyAndParticipant_shouldReturnOwner() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var expectedKey = owner.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        var expectedParticipant = owner.getAccounts().getFirst().getParticipant().getParticipant();
        repository.save(owner);

        var wantedOwner = repository.findByKeyAndParticipant(expectedKey, expectedParticipant);

        Assertions.assertInstanceOf(Owner.class, wantedOwner.get());
        Assertions.assertEquals(expectedKey, wantedOwner.get().getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey());
        Assertions.assertEquals(expectedParticipant, wantedOwner.get().getAccounts().getFirst().getParticipant().getParticipant());
    }

    @Test
    void givenValidValues_whenCalling_findByKeyAndParticipant_shouldReturnOptionalEmpty() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        repository.save(owner);
        var expectedKey = RandomKeysMock.randomEmails();
        var expectedParticipant = RandomParticipant.getParticipant();

        var wantedOwner = repository.findByKeyAndParticipant(expectedKey, expectedParticipant);

        Assertions.assertInstanceOf(Optional.class, wantedOwner);
        Assertions.assertTrue(wantedOwner.isEmpty());
    }

    @Test
    void givenInvalidKeys_whenCalling_findByKeys_shouldReturnEmptyList() {
        var owner1 = getOwner(TypePerson.LEGAL_PERSON);
        var owner2 = getOwner(TypePerson.NATURAL_PERSON);
        repository.save(owner1);
        repository.save(owner2);
        var result = repository.findByKeys(List.of("doesNotExist", "unExistent"));
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void givenValidKeys_whenCalling_findByKeys_shouldReturnTwoKeys() {
        var owner1 = getOwner(TypePerson.LEGAL_PERSON);
        var owner2 = getOwner(TypePerson.NATURAL_PERSON);
        var expectedKey1 = owner1.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        var expectedKey2 = owner2.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        var keys = List.of(expectedKey1, expectedKey2);
        repository.save(owner1);
        repository.save(owner2);
        var result = repository.findByKeys(keys);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.contains(expectedKey1));
        Assertions.assertTrue(result.contains(expectedKey2));
    }

    @Test
    void givenOneValidKey_whenCalling_findByKeys_shouldReturnOneKey() {
        var owner1 = getOwner(TypePerson.LEGAL_PERSON);
        var owner2 = getOwner(TypePerson.NATURAL_PERSON);
        var expectedKey1 = owner1.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        var expectedKey2 = UUID.randomUUID().toString();
        var keys = List.of(expectedKey1, expectedKey2);
        repository.save(owner1);
        repository.save(owner2);
        var result = repository.findByKeys(keys);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.contains(expectedKey1));
        Assertions.assertFalse(result.contains(expectedKey2));
    }

    @Test
    void givenNoExistentValues_whenCalling_findByAccountNumberAndParticipantAndBranchAndTaxIdNumber_shouldReturnEmpty() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        repository.save(owner);
        var expectedAccountNumber = "12345";
        var expectedParticipant = "00000000";
        var expectedBranch = "0001";
        var expectedTaxIdNumber = "16611869719";
        var expectedOwner = repository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(expectedAccountNumber, expectedParticipant, expectedBranch, expectedTaxIdNumber);
        Assertions.assertInstanceOf(Optional.class, expectedOwner);
        Assertions.assertTrue(expectedOwner.isEmpty());
    }

    @Test
    void givenExistentValues_whenCalling_findByAccountNumberAndParticipantAndBranchAndTaxIdNumber_shouldOwner() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        repository.save(owner);
        var expectedAccountNumber = owner.getAccounts().getFirst().getNumber().getNumber();
        var expectedParticipant = owner.getAccounts().getFirst().getParticipant().getParticipant();
        var expectedBranch = owner.getAccounts().getFirst().getBranch().getBranch();
        var expectedTaxIdNumber = owner.getTaxIdNumber().getTaxIdNumber();
        var expectedOwner = repository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(expectedAccountNumber, expectedParticipant, expectedBranch, expectedTaxIdNumber);
        Assertions.assertInstanceOf(Optional.class, expectedOwner);
        Assertions.assertTrue(expectedOwner.isPresent());
        Assertions.assertEquals(owner.getTaxIdNumber().getTaxIdNumber(), expectedOwner.get().getTaxIdNumber().getTaxIdNumber());
    }

    @Test
    void givenExistentKey_whenCalling_findEntryKey_shouldReturnEntryKey() {
        var donor = getOwner(TypePerson.NATURAL_PERSON);
        repository.save(donor);
        var expectedKey = donor.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        var expectedNumberAccount = donor.getAccounts().getFirst().getNumber().getNumber();
        var expectedIdTaxNumber = donor.getTaxIdNumber().getTaxIdNumber();
        var result = repository.findEntryKey(expectedKey, expectedNumberAccount, expectedIdTaxNumber);
        Assertions.assertInstanceOf(EntryKey.class, result.get());
        Assertions.assertEquals(expectedKey, result.get().getKey().getKey());
    }

    @Test
    void givenExistentKey_whenCalling_findEntryKey_shouldReturnOptionalEmpty() {
        var donor = getOwner(TypePerson.NATURAL_PERSON);
        repository.save(donor);
        var expectedKey = "any-key";
        var expectedNumberAccount = "any-number";
        var expectedIdTaxNumber = "any-taxIdNumber";
        var result = repository.findEntryKey(expectedKey, expectedNumberAccount, expectedIdTaxNumber);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void givenExistentAccount_whenCalling_findAccount_shouldReturnAccount() {
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var key = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, UUID.randomUUID().toString());
        var acc = Account.getInstance(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(), owner.getAccounts().getFirst().getParticipant().getParticipant(), AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), key);
        owner.addNewAccountOrNewKey(acc);
        repository.save(owner);
        var expectedAccount = owner.getAccounts().getFirst().getId().toString();
        var expectedKey = owner.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey();
        var owner1 = repository.findByAccountAndKey(expectedAccount, expectedKey);
        Assertions.assertTrue(owner1.isPresent());
    }

    @Test
    void givenExistentAccountId_whenCalling_findByAccountsId_shouldReturnOwner(){
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var key = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, UUID.randomUUID().toString());
        var acc = Account.getInstance(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(), owner.getAccounts().getFirst().getParticipant().getParticipant(), AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), key);
        var wantedAccount = acc.getId().toString();
        owner.addNewAccountOrNewKey(acc);
        repository.save(owner);
        var creditor = repository.findByAccountsId(wantedAccount);
        Assertions.assertInstanceOf(Owner.class, creditor);
        Assertions.assertEquals(1, creditor.getAccounts().size());
    }

    @Test
    void givenNoExistentAccountId_whenCalling_findByAccountsId_shouldReturnNull(){
        var owner = getOwner(TypePerson.NATURAL_PERSON);
        var key = EntryKey.getInstance(RandomKeysMock.randomEmails(), TypeKey.EMAIL, Reason.USER_REQUESTED, UUID.randomUUID().toString());
        var acc = Account.getInstance(RandomAccountMock.randomBranch(), RandomAccountMock.randomAccountNumber(), owner.getAccounts().getFirst().getParticipant().getParticipant(), AccountType.CACC, RandomDateMock.getRandomStringDateWithoutTimeZone(), key);
        var wantedAccount = UUID.randomUUID().toString();
        owner.addNewAccountOrNewKey(acc);
        repository.save(owner);
        var creditor = repository.findByAccountsId(wantedAccount);
        Assertions.assertNull(creditor);
    }

}
