package com.E3N.dict.soap.mapper.claim;

import com.E3N.dict.application.claim.dto.createClaim.ClaimDto;
import com.E3N.dict.application.claim.dto.createClaim.ClaimerAccountDto;
import com.E3N.dict.application.claim.dto.createClaim.ClaimerDto;
import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.soap.contract.AccountType;
import com.E3N.dict.soap.contract.ClaimType;
import com.E3N.dict.soap.contract.OwnerType;
import com.E3N.shared.utils.DateHelper;

public abstract class CreateClaimRequestToDtoMapper {

    private static ClaimerAccountDto toClaimerAccount(AccountType acc) {
        return new ClaimerAccountDto(
                acc.getParticipant(),
                acc.getBranch(),
                acc.getAccountNumber(),
                com.E3N.dict.domain.modules.ownership.account.AccountType.valueOf(acc.getAccountType().name()),
                DateHelper.fromGregorianCalendar(acc.getOpeningDate())
        );
    }

    private static ClaimerDto toClaimerDto(OwnerType ownerType) {
        return new ClaimerDto(
                TypePerson.valueOf(ownerType.getType().name()),
                ownerType.getTaxIdNumber(),
                ownerType.getName(),
                ownerType.getTradeName()
        );
    }

    public static ClaimDto from(ClaimType claim) {
        return new ClaimDto(
                TypeClaim.valueOf(claim.getType().name()),
                claim.getKey(),
                TypeKey.valueOf(claim.getKeyType().name()),
                toClaimerAccount(claim.getClaimerAccount()),
                toClaimerDto(claim.getClaimer())
        );
    }

}
