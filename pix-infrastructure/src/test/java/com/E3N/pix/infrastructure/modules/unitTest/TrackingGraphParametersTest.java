package com.E3N.pix.infrastructure.modules.unitTest;

import com.E3N.pix.domain.modules.trackingGraphParameter.FlowType;
import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.pix.infrastructure.UnitTest;
import com.E3N.pix.infrastructure.modules.fundsRecovery.trackingGraphParameter.TrackingGraphParameterJPAEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class TrackingGraphParametersTest extends UnitTest {

    TrackingGraphParameter trackingGraphParameter = TrackingGraphParameter.getInstance(
            FlowType.AUTOMATED,
            BigDecimal.valueOf(200),
            5,
            "PT2H",
            2
    );

    @Test
    void givenValid_trackingGraph_whenCalling_from_shouldReturn_JPAEntity(){
        var jpa = TrackingGraphParameterJPAEntity.from(trackingGraphParameter);
        Assertions.assertInstanceOf(TrackingGraphParameterJPAEntity.class, jpa);
        Assertions.assertEquals(trackingGraphParameter.getFlowType(), jpa.getFlowType());
    }

    @Test
    void givenValid_trackingGraphJPA_whenCalling_toDomain_shouldReturn_DomainEntity(){
        var jpa = TrackingGraphParameterJPAEntity.from(trackingGraphParameter);
        var entity = TrackingGraphParameterJPAEntity.toDomain(jpa);
        Assertions.assertInstanceOf(TrackingGraphParameter.class, entity);
        Assertions.assertEquals(trackingGraphParameter.getId(), entity.getId());
    }
}
