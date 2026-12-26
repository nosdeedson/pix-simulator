package com.E3N.dict.infrastructure.modules.unitTest;

import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.trackingGraphParameter.Account;
import com.E3N.dict.domain.modules.trackingGraphParameter.Person;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.domain.modules.trackingGraphParameter.Transaction;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.infrastructure.UnitTest;
import com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphParameter.TrackingGraphParameterJPAEntity;
import com.E3N.test.Owner.RandomDateMock;
import com.E3N.test.Owner.RandomParticipant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class TrackingGraphParametersTest extends UnitTest {

    TrackingGraphParameter trackingGraphParameter = TrackingGraphParameter.getInstance(
            BigDecimal.valueOf(200),
            5,
            "PT2H",
            2,
            UUID.randomUUID().toString()
    );

    Transaction t = Transaction.getInstance(UUID.randomUUID().toString(), UUID.randomUUID().toString(), UUID.randomUUID().toString(), BigDecimal.TEN, Instant.now());

    Person p = Person.getInstance(UUID.randomUUID().toString(), TypePerson.NATURAL_PERSON);

    Account acc = Account.getInstance(UUID.randomUUID().toString(), UUID.randomUUID().toString(), RandomParticipant.getParticipant(), Instant.now());

    @Test
    void givenValid_trackingGraph_whenCalling_from_shouldReturn_JPAEntity(){
        var jpa = TrackingGraphParameterJPAEntity.from(trackingGraphParameter);
        Assertions.assertInstanceOf(TrackingGraphParameterJPAEntity.class, jpa);
    }

    @Test
    void givenValid_trackingGraph_whenCalling_from_shouldReturn_JPAEntityWithInfo(){
        trackingGraphParameter.addTransaction(t);
        trackingGraphParameter.addPerson(p);
        trackingGraphParameter.addAccount(acc);
        var jpa = TrackingGraphParameterJPAEntity.from(trackingGraphParameter);
        Assertions.assertInstanceOf(TrackingGraphParameterJPAEntity.class, jpa);
        Assertions.assertNotNull(jpa.getAccounts());
        Assertions.assertNotNull(jpa.getPersons());
        Assertions.assertNotNull(jpa.getTransactions());
    }

    @Test
    void givenValid_trackingGraph_whenCalling_from_shouldReturn_DomainWithInfo(){
        trackingGraphParameter.addTransaction(t);
        trackingGraphParameter.addPerson(p);
        trackingGraphParameter.addAccount(acc);
        var jpa = TrackingGraphParameterJPAEntity.from(trackingGraphParameter);
        var domain = TrackingGraphParameterJPAEntity.from(jpa);
        Assertions.assertInstanceOf(TrackingGraphParameter.class, domain);
        Assertions.assertNotNull(domain.getAccounts());
        Assertions.assertNotNull(domain.getPersons());
        Assertions.assertNotNull(domain.getTransactions());
    }

    @Test
    void givenValid_trackingGraphJPA_whenCalling_toDomain_shouldReturn_DomainEntity(){
        var jpa = TrackingGraphParameterJPAEntity.from(trackingGraphParameter);
        var entity = TrackingGraphParameterJPAEntity.from(jpa);
        Assertions.assertInstanceOf(TrackingGraphParameter.class, entity);
        Assertions.assertEquals(trackingGraphParameter.getId(), entity.getId());
    }
}
