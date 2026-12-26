package com.E3N.dict.domain.modules.ownership.owner;

import com.E3N.dict.domain.modules.ownership.account.Account;
import com.E3N.dict.domain.modules.ownership.entryKey.EntryKey;
import com.E3N.dict.domain.repository.CRUDRepositoryInterface;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface OwnerRepositoryInterface extends CRUDRepositoryInterface<Owner> {

    Optional<Owner> findByTaxIdNumber(final String taxIdNumber);

    Optional<Owner> findByKey(final String key);

    Optional<EntryKey> findEntryKey(final String key, final String numberAccount, final String taxIdNumber);

    Optional<Owner> findByKeyAndTaxIdNumber(final String key, final String taxIdNumber);

    Optional<Owner> findByKeyAndParticipant(final String key, final String participant);

    Optional<Owner> findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(final String accountNumber, final String participant, final String branch, final String taxIdNumber);

    List<String> findByKeys(List<String> keys);

    Optional<Owner> findByAccountAndKey(final String accountId, final String key);

    Owner findByAccountsId(final String accountId);
}