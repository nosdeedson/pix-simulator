package com.E3N.dict.application.claim.dto.createClaim;

import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.shared.TypeKey;

public record ClaimDto(
        TypeClaim typeClaim,
        String key,
        TypeKey typeKey,
        ClaimerAccountDto claimerAccountDto,
        ClaimerDto claimerDto
) {
}
