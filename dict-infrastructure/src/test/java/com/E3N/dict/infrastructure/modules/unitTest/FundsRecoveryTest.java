package com.E3N.dict.infrastructure.modules.unitTest;

import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.infrastructure.UnitTest;
import com.E3N.dict.infrastructure.modules.fundsRecovery.FundsRecoveryJPAEntity;
import com.E3N.test.Owner.RandomKeysMock;
import com.E3N.test.Owner.RandomParticipant;
import com.E3N.test.fundsRecovery.ValidE2E;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.UUID;

public class FundsRecoveryTest extends UnitTest {

    FundsRecovery fundsRecovery = FundsRecovery.getInstance(
            RandomKeysMock.randomEmails(),
            FlowType.AUTOMATED,
            RandomKeysMock.randomPhone(),
            ValidE2E.getE2E(),
            SituationType.ACCOUNT_TAKEOVER,
            "anything",
            RandomParticipant.getParticipant()
    );

    @Test
    void givenValidFundsRecovery_whenCalling_from_shouldReturnJPAEntity(){
        var jpa = FundsRecoveryJPAEntity.from(fundsRecovery);
        Assertions.assertInstanceOf(FundsRecoveryJPAEntity.class, jpa);
        Assertions.assertEquals(fundsRecovery.getSituationType(), jpa.getSituationType());
    }

    @Test
    void givenValidJPA_whenCalling_toDomain_shouldReturnFundsRecovery(){
        var jpa = FundsRecoveryJPAEntity.from(fundsRecovery);
        var entity = FundsRecoveryJPAEntity.toDomain(jpa);
        Assertions.assertInstanceOf(FundsRecovery.class, entity);
        Assertions.assertEquals(fundsRecovery.getId().toString(), jpa.getId());
    }
}
