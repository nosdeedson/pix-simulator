package com.E3N.dict.service.ownership.dto;

import com.E3N.dict.domain.modules.ownership.entryKey.EntryKey;
import com.E3N.dict.domain.modules.ownership.entryKey.Reason;
import com.E3N.dict.domain.shared.TypeKey;

public record EntryKeyDto(
        String key,
        TypeKey typeKey,
        Reason reason,
        String requestId
) {
    public EntryKey toEntity() {
        return EntryKey.getInstance(key, typeKey, reason, requestId);
    }
}
