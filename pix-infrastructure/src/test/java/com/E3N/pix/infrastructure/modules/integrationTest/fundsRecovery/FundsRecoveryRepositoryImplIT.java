package com.E3N.pix.infrastructure.modules.integrationTest.fundsRecovery;

import com.E3N.pix.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.pix.domain.modules.fundsRecovery.FundsRecoveryStatus;
import com.E3N.pix.domain.modules.fundsRecovery.SituationType;
import com.E3N.pix.domain.modules.fundsRecovery.FlowType;
import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.pix.infrastructure.IntegrationTest;
import com.E3N.pix.infrastructure.modules.fundsRecovery.FundsRecoveryRepositoryImpl;
import com.E3N.pix.infrastructure.modules.fundsRecovery.trackingGraphParameter.TrackingGraphParameterImpl;
import com.E3N.test.Owner.RandomKeysMock;
import com.E3N.test.fundsRecovery.ValidE2E;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class FundsRecoveryRepositoryImplIT extends IntegrationTest {

    FundsRecovery fundsRecovery = FundsRecovery.getInstance(
            RandomKeysMock.randomEmails(),
            FlowType.AUTOMATED,
            RandomKeysMock.randomPhone(),
            ValidE2E.getE2E(),
            SituationType.ACCOUNT_TAKEOVER,
            "anything",
            UUID.randomUUID().toString()
    );

    TrackingGraphParameter trackingGraphParameter = TrackingGraphParameter.getInstance(
            BigDecimal.valueOf(200),
            5,
            "PT2H",
            2
    );

    @Autowired
    private FundsRecoveryRepositoryImpl recoveryRepository;

    @Autowired
    TrackingGraphParameterImpl trackRepository;

    @Test
    void givenInjection_shouldInstantiateRepository(){
        Assertions.assertNotNull(recoveryRepository);
        Assertions.assertNotNull(trackRepository);
    }

    @Test
    void givenValidFundsRecovery_whenCalling_save_shouldSave(){
        var saved = recoveryRepository.save(fundsRecovery);
        var found = recoveryRepository.findById(saved.getId()).orElseThrow();
        Assertions.assertInstanceOf(FundsRecovery.class, found);
        Assertions.assertEquals(fundsRecovery.getId().toString(), found.getId().toString());
    }

    @Test
    void givenValidFundsRecovery_whenCalling_delete_shouldDelete(){
        var expectedId = fundsRecovery.getId();
        recoveryRepository.save(fundsRecovery);
        recoveryRepository.delete(expectedId);
        var none = recoveryRepository.findAll();
        Assertions.assertInstanceOf(List.class, none);
        Assertions.assertTrue(none.isEmpty());
    }

    @Test
    void givenValidFundsRecovery_whenCalling_findById_shouldFind(){
        var expectedId = fundsRecovery.getId();
        recoveryRepository.save(fundsRecovery);
        var found = recoveryRepository.findById(expectedId).orElseThrow();
        Assertions.assertInstanceOf(FundsRecovery.class, found);
        Assertions.assertEquals(fundsRecovery.getId().toString(), found.getId().toString());
    }

    @Test
    void givenValidFundsRecovery_whenCalling_findAll_shouldFindAll(){
        recoveryRepository.save(fundsRecovery);
        recoveryRepository.save(fundsRecovery);
        var all = recoveryRepository.findAll();
        Assertions.assertInstanceOf(List.class, all);
        Assertions.assertFalse(all.isEmpty());
    }

    @Test
    void givenValidFundsRecovery_whenCalling_update_shouldUpdate(){
        recoveryRepository.save(fundsRecovery);
        fundsRecovery.updateStatus(FundsRecoveryStatus.AWAITING_ANALYSIS);
        var updated = recoveryRepository.findById(fundsRecovery.getId()).orElseThrow();
        Assertions.assertInstanceOf(FundsRecovery.class, updated);
        Assertions.assertEquals(FundsRecoveryStatus.AWAITING_ANALYSIS, updated.getStatus());
    }

    @Test
    void givenFundsRecovery_whenCalling_save_shouldSaveItWithTrackingGraph(){
        var tracking = trackRepository.save(trackingGraphParameter);
        var funds = FundsRecovery.getInstance(
                RandomKeysMock.randomEmails(),
                FlowType.AUTOMATED,
                RandomKeysMock.randomPhone(),
                ValidE2E.getE2E(),
                SituationType.ACCOUNT_TAKEOVER,
                "anything",
                tracking.getId().toString()
        );
        var saved = recoveryRepository.save(funds);
        var recoveryFromBD = recoveryRepository.findById(saved.getId()).orElseThrow();
        var tracked = trackRepository.findById(UUID.fromString(recoveryFromBD.getTrackingGraphParametersId())).orElseThrow();
        Assertions.assertNotNull(recoveryFromBD);
        Assertions.assertNotNull(tracked);
        Assertions.assertEquals(tracking.getId().toString(), tracked.getId().toString());
    }

    @Test
    void givenValidFundsRecovery_whenCalling_existsByRootTransactionId_shouldFind(){
        recoveryRepository.save(fundsRecovery);
        var found = recoveryRepository.findByRootTransactionId(fundsRecovery.getRootTransactionId());
        Assertions.assertTrue(found);
    }

    @Test
    void givenValidFundsRecovery_whenCalling_existsByRootTransactionId_shouldNotFindWithNoExistentRootTransactionId(){
        var noExistentRootTransactionId = ValidE2E.getE2E();
        recoveryRepository.save(fundsRecovery);
        var found = recoveryRepository.findByRootTransactionId(noExistentRootTransactionId);
        Assertions.assertFalse(found);
    }
}
