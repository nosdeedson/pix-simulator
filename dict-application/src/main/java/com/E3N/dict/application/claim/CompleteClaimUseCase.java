package com.E3N.dict.application.claim;

import com.E3N.dict.application.claim.dto.createClaim.ClaimOutputDto;
import com.E3N.dict.domain.modules.claim.ClaimRepositoryInterface;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.service.Either;
import com.E3N.dict.service.claim.ClaimService;

import java.util.UUID;

public class CompleteClaimUseCase {

    private final ClaimRepositoryInterface claimRepository;
    private final OwnerRepositoryInterface ownerRepository;

    public CompleteClaimUseCase(ClaimRepositoryInterface claimRepository, OwnerRepositoryInterface ownerRepository) {
        this.claimRepository = claimRepository;
        this.ownerRepository = ownerRepository;
    }

    public Either<Notification, ClaimOutputDto> execute(String claimId, String participantRequest) {
        var optionalClaim = claimRepository.findById(UUID.fromString(claimId));
        if (optionalClaim.isEmpty()) {
            return Either.left(Notification.create("Not found.", 404, "Claim not found."));
        }
        var claim = optionalClaim.get();
        var service = new ClaimService();
        var notification = service.canComplete(claim, participantRequest);
        if (notification != null) {
            return Either.left(notification);
        }
        var donor = ownerRepository.findByKey(claim.getKeyClaimed()).orElseThrow();
        var claimer = ownerRepository.findByTaxIdNumber(claim.getTaxIdNumberClaimer().getTaxIdNumber()).orElseThrow();
        service.completeClaim(claim, donor, claimer);
        ownerRepository.update(donor);
        ownerRepository.update(claimer);
        claimRepository.update(claim);
        return Either.right(ClaimOutputDto.from(claim, claimer));
    }
}
