package com.E3N.dict.application.claim.dto.createClaim;

import com.E3N.dict.domain.shared.TypePerson;

public record ClaimerDto(
        TypePerson typePerson,
        String taxIdNumber,
        String name,
        String tradeName
) {
}
