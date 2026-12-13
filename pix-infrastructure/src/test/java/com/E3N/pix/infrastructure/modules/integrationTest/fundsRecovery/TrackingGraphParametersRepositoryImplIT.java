package com.E3N.pix.infrastructure.modules.integrationTest.fundsRecovery;

import com.E3N.pix.domain.modules.fundsRecovery.FlowType;
import com.E3N.pix.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.pix.domain.modules.fundsRecovery.SituationType;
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
import java.util.Optional;

public class TrackingGraphParametersRepositoryImplIT extends IntegrationTest {

    FundsRecovery fundsRecovery = FundsRecovery.getInstance(
            RandomKeysMock.randomEmails(),
            FlowType.AUTOMATED,
            RandomKeysMock.randomPhone(),
            ValidE2E.getE2E(),
            SituationType.ACCOUNT_TAKEOVER,
            "anything"
    );

    TrackingGraphParameter getTrackingGraph(String fundsRecoveryId) {

        return TrackingGraphParameter.getInstance(
                BigDecimal.valueOf(200),
                5,
                "PT2H",
                2,
                fundsRecoveryId
        );
    }

    @Autowired
    private TrackingGraphParameterImpl repository;

    @Autowired
    private FundsRecoveryRepositoryImpl recoveryRepository;

    @Test
    void givenInjection_shouldRepositoryBeInstantiated() {
        Assertions.assertNotNull(repository);
        Assertions.assertNotNull(recoveryRepository);
    }

    @Test
    void givenValidTrackingGraph_whenCalling_save_shouldSave() {
        recoveryRepository.save(fundsRecovery);
        var trackingGraphParameter = getTrackingGraph(fundsRecovery.getId().toString());
        var graphParameter = repository.save(trackingGraphParameter);
        Assertions.assertInstanceOf(TrackingGraphParameter.class, graphParameter);
        var saved = repository.findById(graphParameter.getId()).orElseThrow();
        Assertions.assertInstanceOf(TrackingGraphParameter.class, saved);
    }

    @Test
    void givenValidTrackingGraph_whenCalling_save_shouldFindOne() {
        recoveryRepository.save(fundsRecovery);
        var trackingGraphParameter = getTrackingGraph(fundsRecovery.getId().toString());
        recoveryRepository.save(fundsRecovery);
        repository.save(trackingGraphParameter);
        var saved = repository.findById(trackingGraphParameter.getId());
        Assertions.assertInstanceOf(Optional.class, saved);
        Assertions.assertFalse(saved.isEmpty());
    }

    @Test
    void givenValidTrackingGraph_whenCalling_save_shouldFindAll() {
        recoveryRepository.save(fundsRecovery);
        var trackingGraphParameter = getTrackingGraph(fundsRecovery.getId().toString());
        recoveryRepository.save(fundsRecovery);
        repository.save(trackingGraphParameter);
        repository.save(trackingGraphParameter);
        var all = repository.findAll();
        Assertions.assertInstanceOf(List.class, all);
        Assertions.assertFalse(all.isEmpty());
        Assertions.assertInstanceOf(TrackingGraphParameter.class, all.getFirst());
        Assertions.assertInstanceOf(TrackingGraphParameter.class, all.getLast());
    }
}
