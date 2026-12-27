package com.E3N.dict.service.fundsRecovery;

import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.ownership.account.Account;
import com.E3N.dict.domain.modules.ownership.owner.Owner;

import java.util.List;

public class FundsRecoveryService {

    public static FundsRecovery create(final FundsRecoveryDto dto, Owner owner, final String accountNumber) {
        return FundsRecovery.getInstance(
                dto.contactInformationDto().email(),
                dto.flowType(),
                dto.contactInformationDto().phone(),
                dto.rootTransactionId(),
                dto.situationType(),
                dto.reportDetails(),
                getReporterParticipant(owner.getAccounts(), accountNumber)
        );
    }

    public static String getReporterParticipant(List<Account> accounts, String debitorAccountNumber){
        var acc = accounts.stream()
                    .filter(it -> it.getNumber().getNumber().equals(debitorAccountNumber))
                    .findFirst().orElse(null);
        return  acc == null ? null : acc.getParticipant().getParticipant();
    }
}
