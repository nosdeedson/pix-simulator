package com.E3N.dict.application.claim.dto.ListClaim;

import com.E3N.dict.domain.modules.claim.StatusClaim;
import com.E3N.dict.domain.modules.claim.TypeClaim;

import java.time.Instant;

public record ListClaimDto(
        String participant,
        Boolean includeIndirectParticipant,
        Boolean isDonor,
        Boolean isClaimer,
        StatusClaim statusClaim,
        TypeClaim typeClaim,
        Instant modifiedAfter,
        Instant modifiedBefore,
        int limit
) {
}
