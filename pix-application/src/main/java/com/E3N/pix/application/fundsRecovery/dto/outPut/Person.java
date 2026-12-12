package com.E3N.pix.application.fundsRecovery.dto.outPut;

import com.E3N.pix.domain.shared.TypePerson;

public record Person(
        String id,
        TypePerson type
) {
}
