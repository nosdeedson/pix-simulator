package com.E3N.dict.application.modules.claim.mocks;

import com.E3N.dict.application.claim.dto.createClaim.ClaimDto;
import com.E3N.dict.application.claim.dto.createClaim.ClaimerAccountDto;
import com.E3N.dict.application.claim.dto.createClaim.ClaimerDto;
import com.E3N.dict.domain.modules.claim.TypeClaim;
import com.E3N.dict.domain.modules.ownership.account.AccountType;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.test.Owner.*;

public abstract class ClaimDtoMock {

    public static ClaimerAccountDto getAcc(String accountNumber) {
        return new ClaimerAccountDto(
                RandomParticipant.getParticipant(),
                RandomAccountMock.randomBranch(),
                accountNumber == null ? RandomAccountMock.randomAccountNumber() : accountNumber,
                AccountType.CACC,
                RandomDateMock.getRandomStringDateWithoutTimeZone()
        );
    }

    public static ClaimerDto getClaimer(TypePerson typePerson, String taxIdNumber) {
        if (TypePerson.LEGAL_PERSON.equals(typePerson)) {
            var name = RandomValidName.randomValidCompanyName();
            return new ClaimerDto(
                    typePerson,
                    taxIdNumber,
                    name,
                    name
            );
        }
        return new ClaimerDto(
                TypePerson.NATURAL_PERSON,
                taxIdNumber,
                RandomValidName.randomValidName(),
                null
        );
    }

    public static ClaimDto getClaimDto(
            TypePerson typePerson,
            TypeClaim typeClaim,
            TypeKey typeKey,
            String accountNumber,
            String key,
            String taxIdNumber
    ) {
        return new ClaimDto(
                typeClaim,
                key == null ? getTypeKey(typeKey) : key,
                typeKey,
                getAcc(accountNumber),
                getClaimer(typePerson, taxIdNumber)
        );
    }

    private static String getTypeKey(TypeKey typeKey) {
        String key = null;
        switch (typeKey) {
            case CPF -> key = RandomKeysMock.randomNaturalPersonDocument();
            case EVP -> key = RandomKeysMock.randomEVP();
            case CNPJ -> key = RandomKeysMock.randomLegalPersonDocument();
            case EMAIL -> key = RandomKeysMock.randomEmails();
            case PHONE -> key = RandomKeysMock.randomPhone();
        }
        return key;
    }
}
