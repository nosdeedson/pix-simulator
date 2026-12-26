package com.E3N.dict.application.claim.dto.createClaim;

import com.E3N.dict.domain.modules.ownership.account.AccountType;

public record ClaimerAccountDto(
        String participant,
        String branch,
        String accountNumber,
        AccountType accountType,
        String openingDate
) {
}
