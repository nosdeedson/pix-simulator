package com.E3N.dict.infrastructure.modules.ownership.owner;

import com.E3N.dict.domain.modules.ownership.account.Account;
import com.E3N.dict.domain.modules.ownership.entryKey.EntryKey;
import com.E3N.dict.domain.modules.ownership.owner.Owner;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.infrastructure.modules.ownership.account.AccountJPAEntity;
import com.E3N.dict.infrastructure.modules.ownership.entryKey.EntryKeyJPAEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class OwnerRepositoryImpl implements OwnerRepositoryInterface {

    private final OwnerJPARepository ownerRepository;

    public OwnerRepositoryImpl(OwnerJPARepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    @Override
    public Optional<Owner> findByTaxIdNumber(String taxIdNumber) {
        var ownerJPA = this.ownerRepository.findByTaxIdNumber(taxIdNumber);
        return ownerJPA.map(OwnerJPAEntity::from);
    }

    @Override
    public Optional<Owner> findByKey(String key) {
        var entryKeyJPAEntity = this.ownerRepository.findByKey(key);
        if (entryKeyJPAEntity.isEmpty()) {
            return Optional.empty();
        }
        var jpa = entryKeyJPAEntity.get();
        var ownerJPA = EntryKeyJPAEntity.toOwner(entryKeyJPAEntity.get());
        var owner = OwnerJPAEntity.from(ownerJPA);
        return Optional.of(owner);
    }

    @Override
    public Optional<EntryKey> findEntryKey(String key, String numberAccount, String taxIdNumber) {
        var entryKey = this.ownerRepository.findEntryKey(key, numberAccount, taxIdNumber);
        return entryKey.map(EntryKeyJPAEntity::from);
    }

    @Override
    public Optional<Owner> findByKeyAndTaxIdNumber(String key, String taxIdNumber) {
        var ownerJPA = this.ownerRepository.findByKeyAndTaxIdNumber(key, taxIdNumber);
        return ownerJPA.map(OwnerJPAEntity::from);
    }

    @Override
    public Optional<Owner> findByKeyAndParticipant(String key, String participant) {
        var ownerJPA = this.ownerRepository.findByKeyAndParticipant(key, participant);
        return ownerJPA.map(OwnerJPAEntity::from);
    }

    @Override
    public Optional<Owner> findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(String accountNumber, String participant, String branch, String taxIdNumber) {
        var ownerJPA = this.ownerRepository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(accountNumber, participant, branch, taxIdNumber);
        return ownerJPA.map(OwnerJPAEntity::from);
    }

    @Override
    public List<String> findByKeys(List<String> keys) {
        return this.ownerRepository.findByKeys(keys);
    }

    @Override
    public Optional<Owner> findByAccountAndKey(String accountId, String key) {
        var entryKeyJPAEntity = ownerRepository.findByAccountAndKey(accountId, key);
        if (entryKeyJPAEntity.isEmpty()) {
            return Optional.empty();
        }
        var ownerJPA = EntryKeyJPAEntity.toOwner(entryKeyJPAEntity.get());
        var owner = OwnerJPAEntity.from(ownerJPA);
        return Optional.of(owner);
    }

    @Override
    public Owner findByAccountsId(String accountId) {
        var accountJPAEntityOptional = ownerRepository.findByAccounts_Id(accountId);
        return accountJPAEntityOptional
                .map(accountJPA -> OwnerJPAEntity.from(AccountJPAEntity.toOwner(accountJPA)))
                .orElse(null);
    }

    @Override
    public Owner save(Owner owner) {
        OwnerJPAEntity entity = OwnerJPAEntity.from(owner);
        entity = this.ownerRepository.save(entity);
        return OwnerJPAEntity.from(entity);
    }

    @Override
    public void delete(UUID id) {
        this.ownerRepository.deleteById(id.toString());
    }

    @Override
    public Optional<Owner> findById(UUID id) {
        var ownerJPA = this.ownerRepository.findById(id.toString());
        return ownerJPA.map(OwnerJPAEntity::from);
    }

    @Override
    public List<Owner> findAll() {
        var ownersJPA = ownerRepository.findAll();
        return ownersJPA.stream().map(OwnerJPAEntity::from)
                .toList();
    }

    @Override
    public Owner update(Owner owner) {
        var ownerJPA = ownerRepository.save(OwnerJPAEntity.from(owner));
        return OwnerJPAEntity.from(ownerJPA);
    }
}
