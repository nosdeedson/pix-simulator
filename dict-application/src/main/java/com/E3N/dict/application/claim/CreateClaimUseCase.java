package com.E3N.dict.application.claim;

import com.E3N.dict.application.claim.dto.createClaim.ClaimDto;
import com.E3N.dict.application.claim.dto.createClaim.ClaimOutputDto;
import com.E3N.dict.domain.modules.claim.ClaimRepositoryInterface;
import com.E3N.dict.domain.modules.ownership.account.Account;
import com.E3N.dict.domain.modules.ownership.entryKey.EntryKey;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.service.Either;
import com.E3N.dict.service.claim.ClaimService;

import java.util.Optional;

public class CreateClaimUseCase {

    private final ClaimRepositoryInterface claimRepository;
    private final OwnerRepositoryInterface ownerRepository;

    public CreateClaimUseCase(
            ClaimRepositoryInterface claimRepository,
            OwnerRepositoryInterface ownerRepository
    ) {
        this.claimRepository = claimRepository;
        this.ownerRepository = ownerRepository;
    }

    public Either<Notification, ClaimOutputDto> execute(final ClaimDto dto) {
        var claimer = ownerRepository.findByAccountNumberAndParticipantAndBranchAndTaxIdNumber(
                dto.claimerAccountDto().accountNumber(), dto.claimerAccountDto().participant(),
                dto.claimerAccountDto().branch(), dto.claimerDto().taxIdNumber()
        );
        if (claimer.isEmpty()) {
            Notification notification = Notification.create("Not found", 404, "Claimer not found.");
            return Either.left(notification);
        }
        Account acc = claimer.get().getAccounts().stream()
                .filter(it -> it.getNumber().getNumber().equals(dto.claimerAccountDto().accountNumber()))
                .findAny().orElseThrow();
        var donor = ownerRepository.findByKey(dto.key());
        if (donor.isEmpty()) {
            Notification notification = Notification.create("Not found", 404, "Donor not found");
            return Either.left(notification);
        }
        var service = new ClaimService();
        Optional<EntryKey> key = service.getEntryToDonate(donor.get(), dto.key());
        if (key.isEmpty()) {
            return Either.left(Notification.create("Not found", 404, "Key not found."));
        }
        var notAllowed = service.validateTypeClaim(claimer.get(), donor.get(), dto.typeClaim(), acc.getParticipant().getParticipant(), key.get().getKey().getType());
        if (notAllowed == null) {
            var claim = service.create(
                    acc.getId().toString(),
                    acc.getParticipant().getParticipant(),
                    key.get().getKey().getKey(),
                    key.get().getKey().getType(),
                    donor.get().getAccounts().getFirst().getParticipant().getParticipant(),
                    dto.typeClaim(),
                    claimer.get().getTaxIdNumber().getTaxIdNumber(),
                    claimer.get().getType()
            );
            if (claim.getNotification().hasError()) {
                return Either.left(claim.getNotification());
            }
            claim = this.claimRepository.save(claim);
            var out = ClaimOutputDto.from( claim, claimer.get());
            return Either.right(out);
        }
        return Either.left(notAllowed);
    }
}
