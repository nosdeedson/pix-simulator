package com.E3N.pix.infrastructure.modules.integrationTest.fundsRecovery;

import com.E3N.pix.domain.modules.trackingGraphParameter.FlowType;
import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.pix.infrastructure.IntegrationTest;
import com.E3N.pix.infrastructure.modules.fundsRecovery.trackingGraphParameter.TrackingGraphParameterImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class TrackingGraphParametersRepositoryImplIT extends IntegrationTest {

    TrackingGraphParameter trackingGraphParameter = TrackingGraphParameter.getInstance(
            FlowType.AUTOMATED,
            BigDecimal.valueOf(200),
            5,
            "PT2H",
            2
    );

    @Autowired
    private TrackingGraphParameterImpl repository;

    @Test
    void givenInjection_shouldRepositoryBeInstantiated(){
        Assertions.assertNotNull(repository);
    }

    @Test
    void givenValidTrackingGraph_whenCalling_save_shouldSave(){
        var graphParameter = repository.save(trackingGraphParameter);
        Assertions.assertInstanceOf(TrackingGraphParameter.class, graphParameter);
        var saved = repository.findById(graphParameter.getId()).orElseThrow();
        Assertions.assertInstanceOf(TrackingGraphParameter.class, saved);
    }

    @Test
    void givenValidTrackingGraph_whenCalling_save_shouldFindOne(){
        repository.save(trackingGraphParameter);
        var saved = repository.findById(trackingGraphParameter.getId());
        Assertions.assertInstanceOf(Optional.class, saved);
        Assertions.assertFalse(saved.isEmpty());
    }

    @Test
    void givenValidTrackingGraph_whenCalling_save_shouldFindAll(){
        repository.save(trackingGraphParameter);
        repository.save(trackingGraphParameter);
        var all = repository.findAll();
        Assertions.assertInstanceOf(List.class, all);
        Assertions.assertFalse(all.isEmpty());
        Assertions.assertInstanceOf(TrackingGraphParameter.class, all.getFirst());
        Assertions.assertInstanceOf(TrackingGraphParameter.class, all.getLast());
    }
}
