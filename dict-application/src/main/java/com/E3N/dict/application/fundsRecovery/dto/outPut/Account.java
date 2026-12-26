package com.E3N.dict.application.fundsRecovery.dto.outPut;

import java.time.Instant;

public record Account(
        String id,
        String ownerId,
        String participant,
        Instant openingDate
) {
}
