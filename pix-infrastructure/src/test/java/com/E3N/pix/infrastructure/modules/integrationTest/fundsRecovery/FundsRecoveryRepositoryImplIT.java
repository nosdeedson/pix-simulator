package com.E3N.pix.infrastructure.modules.integrationTest.fundsRecovery;

import com.E3N.pix.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.pix.domain.modules.fundsRecovery.SituationType;
import com.E3N.pix.domain.modules.trackingGraphParameter.FlowType;
import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.pix.infrastructure.IntegrationTest;
import com.E3N.pix.infrastructure.modules.fundsRecovery.FundsRecoveryRepositoryImpl;
import com.E3N.test.Owner.RandomKeysMock;
import com.E3N.test.fundsRecovery.ValidE2E;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.UUID;

public class FundsRecoveryRepositoryImplIT extends IntegrationTest {

    FundsRecovery fundsRecovery = FundsRecovery.getInstance(
            RandomKeysMock.randomEmails(),
            RandomKeysMock.randomPhone(),
            ValidE2E.getE2E(),
            SituationType.ACCOUNT_TAKEOVER,
            "anything",
            UUID.randomUUID().toString()
    );

    TrackingGraphParameter trackingGraphParameter = TrackingGraphParameter.getInstance(
            FlowType.AUTOMATED,
            BigDecimal.valueOf(200),
            5,
            "PT2H",
            2
    );

    @Autowired
    private FundsRecoveryRepositoryImpl recoveryRepository;

    @Test
    void givenInjection_shouldInstantiateRepository(){
        Assertions.assertNotNull(recoveryRepository);
    }
}
