package com.E3N.dict.service.mocks;

import com.E3N.dict.domain.modules.claim.Claim;
import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.modules.ownership.owner.Owner;

public final class ClaimServiceMock {

    public static Claim mockClaim(
            Owner claimer, Owner donor, TypeClaim typeClaim
    ) {
        return Claim.getInstance(
                claimer.getAccounts().getFirst().getId().toString(),
                claimer.getAccounts().getFirst().getParticipant().getParticipant(),
                donor.getAccounts().getFirst().getParticipant().getParticipant(),
                donor.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getKey(),
                claimer.getTaxIdNumber().getTaxIdNumber(),
                typeClaim,
                donor.getAccounts().getFirst().getEntryKeys().getFirst().getKey().getType(),
                claimer.getType()
        );
    }
}
