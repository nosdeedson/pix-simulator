package com.E3N.dict.domain.modules.claim;

import com.E3N.dict.domain.repository.CRUDRepositoryInterface;

import java.time.Instant;
import java.util.List;

public interface ClaimRepositoryInterface extends CRUDRepositoryInterface<Claim> {
    List<Claim> findClaims(
            final String participant,
            Boolean isDonor,
            Boolean isClaimer,
            StatusClaim statusClaim,
            TypeClaim typeClaim,
            Instant modifiedAfter,
            Instant modifiedBefore,
            int limit
    );

}
