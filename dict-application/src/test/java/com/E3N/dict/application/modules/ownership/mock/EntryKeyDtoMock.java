package com.E3N.dict.application.modules.ownership.mock;

import com.E3N.dict.domain.modules.ownership.entryKey.EntryKey;
import com.E3N.dict.domain.modules.ownership.entryKey.Reason;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.service.ownership.dto.EntryKeyDto;
import com.E3N.test.Owner.RandomKeysMock;

import java.util.UUID;

public abstract class EntryKeyDtoMock {

    public static EntryKeyDto getEntryKeyDto(final TypeKey typeKey) {
        switch (typeKey) {
            case CPF -> {
                return getEntryKeyNaturalPersonDto();
            }
            case EVP -> {
                return getEntryKeyEVPDto();
            }
            case CNPJ -> {
                return getEntryKeyLegalPersonDto();
            }
            case EMAIL -> {
                return getEntryKeyEmailDto();
            }
            case PHONE -> {
                return getEntryKeyPhoneDto();
            }
        }
        return getEntryKeyEmailDto();
    }

    public static EntryKeyDto fromDto(EntryKeyDto key){
        return new EntryKeyDto(key.key(), key.typeKey(), key.reason(), key.requestId());
    }

    private static EntryKeyDto getEntryKey(
            final String key,
            final TypeKey typeKey
    ) {
        return new EntryKeyDto(key, typeKey, Reason.USER_REQUESTED, UUID.randomUUID().toString());
    }

    private static EntryKeyDto getEntryKeyEmailDto() {
        return getEntryKey(
                RandomKeysMock.randomEmails(),
                TypeKey.EMAIL
        );
    }

    private static EntryKeyDto getEntryKeyPhoneDto() {
        return getEntryKey(
                RandomKeysMock.randomPhone(),
                TypeKey.PHONE
        );
    }

    private static EntryKeyDto getEntryKeyNaturalPersonDto() {
        return getEntryKey(
                RandomKeysMock.randomNaturalPersonDocument(),
                TypeKey.CPF
        );
    }

    private static EntryKeyDto getEntryKeyLegalPersonDto() {
        return getEntryKey(
                RandomKeysMock.randomLegalPersonDocument(),
                TypeKey.CNPJ
        );
    }

    private static EntryKeyDto getEntryKeyEVPDto() {
        return getEntryKey(
                UUID.randomUUID().toString(),
                TypeKey.EVP
        );
    }

    public static EntryKeyDto getInvalidEntryKeyDto(final TypeKey typeKey) {
        switch (typeKey) {
            case CPF -> {
                return new EntryKeyDto(RandomKeysMock.randomInvalidNaturalPersonDocuments(), typeKey, Reason.USER_REQUESTED, UUID.randomUUID().toString());
            }
            case EVP -> {
                return new EntryKeyDto("invalid-uuid", typeKey, Reason.USER_REQUESTED, UUID.randomUUID().toString());
            }
            case CNPJ -> {
                return new EntryKeyDto(RandomKeysMock.randomInvalidLegalPersonDocument(null), typeKey, Reason.USER_REQUESTED, UUID.randomUUID().toString());
            }
            case EMAIL -> {
                return new EntryKeyDto(RandomKeysMock.randomInvalidEmails(), typeKey, Reason.USER_REQUESTED, UUID.randomUUID().toString());
            }
            case PHONE -> {
                return new EntryKeyDto(RandomKeysMock.randomInvalidPhoneNumber(), typeKey, Reason.USER_REQUESTED, UUID.randomUUID().toString());
            }
        }
        return new EntryKeyDto(RandomKeysMock.randomEmails(), typeKey, Reason.USER_REQUESTED, UUID.randomUUID().toString());
    }
}
