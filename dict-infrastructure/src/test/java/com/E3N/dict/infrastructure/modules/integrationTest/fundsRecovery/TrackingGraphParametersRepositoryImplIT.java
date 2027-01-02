package com.E3N.dict.infrastructure.modules.integrationTest.fundsRecovery;

import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.domain.modules.trackingGraphParameter.FundsRecoveryAccount;
import com.E3N.dict.domain.modules.trackingGraphParameter.Person;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.domain.modules.trackingGraphParameter.Transaction;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.infrastructure.IntegrationTest;
import com.E3N.dict.infrastructure.modules.fundsRecovery.FundsRecoveryRepositoryImpl;
import com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphParameter.TrackingGraphParameterRepositoryImpl;
import com.E3N.test.Owner.RandomKeysMock;
import com.E3N.test.Owner.RandomParticipant;
import com.E3N.test.fundsRecovery.ValidE2E;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class TrackingGraphParametersRepositoryImplIT extends IntegrationTest {

    FundsRecovery fundsRecovery = FundsRecovery.getInstance(
            RandomKeysMock.randomEmails(),
            FlowType.AUTOMATED,
            RandomKeysMock.randomPhone(),
            ValidE2E.getE2E(),
            SituationType.ACCOUNT_TAKEOVER,
            "anything",
            RandomParticipant.getParticipant()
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

    Transaction t = Transaction.getInstance(UUID.randomUUID().toString(), UUID.randomUUID().toString(), UUID.randomUUID().toString(), BigDecimal.TEN, Instant.now());

    Person p = Person.getInstance(UUID.randomUUID().toString(), TypePerson.NATURAL_PERSON);

    FundsRecoveryAccount acc = FundsRecoveryAccount.getInstance(UUID.randomUUID().toString(), UUID.randomUUID().toString(), RandomParticipant.getParticipant(), Instant.now());


    @Autowired
    private TrackingGraphParameterRepositoryImpl repository;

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

    @Test
    void givenValidTrackingGraph_whenCallingSaveWithInfo_shouldSaveAccountsPersonsTransactions(){
        recoveryRepository.save(fundsRecovery);
        var trackingGraphParameter = getTrackingGraph(fundsRecovery.getId().toString());
        trackingGraphParameter.addAccount(acc);
        trackingGraphParameter.addPerson(p);
        trackingGraphParameter.addTransaction(t);
        recoveryRepository.save(fundsRecovery);
        repository.save(trackingGraphParameter);
        var saved = repository.findById(trackingGraphParameter.getId());
        Assertions.assertInstanceOf(Optional.class, saved);
        Assertions.assertFalse(saved.isEmpty());
        Assertions.assertNotNull(trackingGraphParameter.getTransactions());
        Assertions.assertNotNull(trackingGraphParameter.getAccounts());
        Assertions.assertNotNull(trackingGraphParameter.getPersons());
    }

    @Test
    void givenValidFundsRecoveryId_whenCalling_findByFundsRecoveryId_shouldReturnTrackingGraph(){
        var expectedFundsRecoveryId = fundsRecovery.getId().toString();
        recoveryRepository.save(fundsRecovery);
        var trackGraph = getTrackingGraph(fundsRecovery.getId().toString());
        trackGraph.addTransaction(t);
        trackGraph.addAccount(acc);
        trackGraph.addPerson(p);
        repository.save(trackGraph);
        var savedGraph = repository.findByFundsRecoveryId(expectedFundsRecoveryId);
        Assertions.assertNotNull(savedGraph);
        Assertions.assertInstanceOf(TrackingGraphParameter.class, savedGraph);
    }
}
