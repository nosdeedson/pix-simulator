package com.E3N.dict.application.ownership;

import com.E3N.dict.domain.modules.ownership.dto.UpdateEntryKeyDto;
import com.E3N.dict.domain.modules.ownership.owner.Owner;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.dict.service.Either;

public class UpdateEntryKeyUseCase {

    private final OwnerRepositoryInterface ownerRepository;

    public UpdateEntryKeyUseCase(OwnerRepositoryInterface ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    public Either<Notification, Owner> execute(UpdateEntryKeyDto dto, final String key) {
        if (!dto.key().equals(key)) {
            Notification notification = Notification.create("Not found", 409, "Key in URL does not match the key in body.");
            return Either.left(notification);
        }
        var optionalOwner = ownerRepository.findByKeyAndTaxIdNumber(key, dto.taxIdNumber());
        if (optionalOwner.isEmpty()) {
            Notification notification = Notification.create("Not found", 404, "EntryKey does not exist.");
            return Either.left(notification);
        }
        var owner = optionalOwner.get();
        owner.update(dto);
        if (owner.getNotification().hasError()) {
            return Either.left(owner.getNotification());
        }
        return Either.right(ownerRepository.update(owner));
    }
}
