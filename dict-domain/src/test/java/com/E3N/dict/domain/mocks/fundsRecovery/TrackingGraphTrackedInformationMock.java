package com.E3N.dict.domain.mocks.fundsRecovery;

import com.E3N.dict.domain.modules.trackingGraphParameter.FundsRecoveryAccount;
import com.E3N.dict.domain.modules.trackingGraphParameter.Person;
import com.E3N.dict.domain.modules.trackingGraphParameter.Transaction;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.test.Owner.RandomDateMock;
import com.E3N.test.Owner.RandomParticipant;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public final class TrackingGraphTrackedInformationMock {

    public static FundsRecoveryAccount getAccount(){
        return FundsRecoveryAccount.getInstance(
                UUID.randomUUID().toString(),
                UUID.randomUUID().toString(),
                RandomParticipant.getParticipant(),
                Instant.parse(RandomDateMock.getRandomStringDate())
        );
    }

    public static Person getPerson(TypePerson typePerson){
        return Person.getInstance(UUID.randomUUID().toString(), typePerson);
    }

    public static Transaction getTransaction(String debitorAccountId, String creditorAccountId){
        return Transaction.getInstance(
                UUID.randomUUID().toString(),
                debitorAccountId,
                creditorAccountId,
                BigDecimal.TEN,
                Instant.parse(RandomDateMock.getRandomStringDate())
        );
    }
}
