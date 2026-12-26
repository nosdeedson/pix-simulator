package com.E3N.dict.application.claim;

import com.E3N.dict.application.claim.dto.ListClaim.ListClaimDto;
import com.E3N.dict.application.claim.dto.createClaim.ClaimOutputDto;
import com.E3N.dict.domain.modules.claim.Claim;
import com.E3N.dict.domain.modules.claim.ClaimRepositoryInterface;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.service.Either;

import java.util.ArrayList;
import java.util.List;

public class ListClaimUseCase {

    private final ClaimRepositoryInterface claimRepository;
    private final OwnerRepositoryInterface ownerRepository;

    public ListClaimUseCase(ClaimRepositoryInterface claimRepository, OwnerRepositoryInterface ownerRepository) {
        this.claimRepository = claimRepository;
        this.ownerRepository = ownerRepository;
    }

    public Either<Notification, List<ClaimOutputDto>> execute(final ListClaimDto dto) {
        List<Claim> claims = claimRepository.findClaims(
                dto.participant(),
                dto.isDonor(),
                dto.isClaimer(),
                dto.statusClaim(),
                dto.typeClaim(),
                dto.modifiedBefore(),
                dto.modifiedAfter(),
                dto.limit()
        );
        List<ClaimOutputDto> outputDTOs = new ArrayList<>(claims.size());
        if (claims.isEmpty())
            return Either.right(outputDTOs);

        for (Claim c : claims) {
            var optionalOwner = ownerRepository
                    .findByAccountAndKey(c.getClaimerAccountId(), c.getTaxIdNumberClaimer().getTaxIdNumber());
            if (optionalOwner.isEmpty())
                return Either.left(Notification.create("Not found.", 404, "Claimer not found."));
            var owner = optionalOwner.get();
            var output = ClaimOutputDto.from(c, owner);
            outputDTOs.add(output);
        }
        return Either.right(outputDTOs);
    }
}
