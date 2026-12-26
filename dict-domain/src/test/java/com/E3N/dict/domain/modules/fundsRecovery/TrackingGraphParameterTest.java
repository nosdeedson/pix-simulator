package com.E3N.dict.domain.modules.fundsRecovery;

import com.E3N.dict.domain.UnitTest;
import com.E3N.dict.domain.mocks.fundsRecovery.TrackingGraphParameterMock;
import com.E3N.dict.domain.mocks.fundsRecovery.TrackingGraphTrackedInformationMock;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.domain.validation.Violation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.UUID;

public class TrackingGraphParameterTest extends UnitTest {

    @ParameterizedTest
    @CsvSource({
            "150, 5, 2, 'PT2H'",
            "200, 7, 2, 'PT2H'",
            "200, 5, 3, 'PT2H'",
            "200, 5, 2, 'PA2H'",
            "130, 8, 4, 'PA2H'"
    })
    void givenInvalidAttributes_whenCalling_validate_shouldReturnNotification(
            String minValueGraph,
            String maxTransactions,
            String maxDepth,
            String periodResolution
    ){
        var trackingGraph = TrackingGraphParameterMock.getTrackingGraphParameterMock(
          Integer.parseInt(minValueGraph),
          Integer.parseInt(maxTransactions),
          Integer.parseInt(maxDepth),
          periodResolution
        );
        var expectedErrors = List.of(
                "The value must be greater or equal to: 200",
                "The value must be less than: 5",
                "The value must be less than: 2",
                "The value must be in: [PT2H, PT24H]"
        );
        Assertions.assertTrue(trackingGraph.getNotification().hasError());
        Assertions.assertTrue(expectedErrors.containsAll(trackingGraph.getNotification().getViolations().stream().map(Violation::reason).toList()));
        Assertions.assertNull(trackingGraph.getPersons());
        Assertions.assertNull(trackingGraph.getAccounts());
        Assertions.assertNull(trackingGraph.getTransactions());
    }

    @Test
    void givenValidTrackingGraphParameters_whenCalling_addPerson_shouldAdd(){
        var trackingGraph = TrackingGraphParameterMock.getTrackingGraphParameterMock(
                200,
                5,
                2,
                "PT2H"
        );
        Assertions.assertFalse(trackingGraph.getNotification().hasError());
        trackingGraph.addPerson(TrackingGraphTrackedInformationMock.getPerson(TypePerson.NATURAL_PERSON));
        trackingGraph.addPerson(TrackingGraphTrackedInformationMock.getPerson(TypePerson.LEGAL_PERSON));
        Assertions.assertFalse(trackingGraph.getPersons().isEmpty());

        trackingGraph.addTransaction(TrackingGraphTrackedInformationMock.getTransaction(UUID.randomUUID().toString(), UUID.randomUUID().toString()));
        Assertions.assertFalse(trackingGraph.getTransactions().isEmpty());

        trackingGraph.addAccount(TrackingGraphTrackedInformationMock.getAccount());
        Assertions.assertFalse(trackingGraph.getAccounts().isEmpty());
    }

    @Test
    void givenValidTrackingGraphParameters_whenCalling_addAccounts_shouldAdd(){
        var trackingGraph = TrackingGraphParameterMock.getTrackingGraphParameterMock(
                200,
                5,
                2,
                "PT2H"
        );
        Assertions.assertFalse(trackingGraph.getNotification().hasError());
        Assertions.assertNull((trackingGraph.getPersons()));

        Assertions.assertNull(trackingGraph.getTransactions());

        trackingGraph.addAccount(TrackingGraphTrackedInformationMock.getAccount());
        Assertions.assertFalse(trackingGraph.getAccounts().isEmpty());
    }



    @Test
    void givenValidTrackingGraphParameters_whenCalling_addTransaction_shouldAdd(){
        var trackingGraph = TrackingGraphParameterMock.getTrackingGraphParameterMock(
                200,
                5,
                2,
                "PT2H"
        );
        Assertions.assertFalse(trackingGraph.getNotification().hasError());
        Assertions.assertNull(trackingGraph.getPersons());
        Assertions.assertNull((trackingGraph.getAccounts()));

        trackingGraph.addTransaction(TrackingGraphTrackedInformationMock.getTransaction(UUID.randomUUID().toString(), UUID.randomUUID().toString()));
        Assertions.assertFalse(trackingGraph.getTransactions().isEmpty());
    }
}
