package com.E3N.dict.domain.modules.ownership.dto;

import com.E3N.dict.domain.modules.ownership.entryKey.Reason;
import com.E3N.dict.domain.shared.TypePerson;

public record UpdateEntryKeyDto(String key,
                                String name,
                                String tradeName,
                                TypePerson typePerson,
                                String taxIdNumber,
                                UpdateAccountDto accountDto,
                                Reason reason
) {
}
