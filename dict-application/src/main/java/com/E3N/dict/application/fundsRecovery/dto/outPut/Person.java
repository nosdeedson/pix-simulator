package com.E3N.dict.application.fundsRecovery.dto.outPut;

import com.E3N.dict.domain.shared.TypePerson;

public record Person(
        String id,
        TypePerson type
) {
}
