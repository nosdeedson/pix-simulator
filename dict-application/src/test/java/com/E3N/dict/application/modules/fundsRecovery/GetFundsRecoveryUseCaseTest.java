package com.E3N.dict.application.modules.fundsRecovery;

import com.E3N.dict.application.UnitTest;
import com.E3N.dict.application.fundsRecovery.GetFundsRecoveryUseCase;
import com.E3N.dict.application.fundsRecovery.dto.outPut.FundsRecoveryOutputDto;
import com.E3N.dict.application.modules.fundsRecovery.mocks.FundsRecoveryMock;
import com.E3N.dict.application.modules.fundsRecovery.mocks.PixInfoDtoMock;
import com.E3N.dict.application.modules.fundsRecovery.mocks.TrackingGraphParametersMock;
import com.E3N.dict.application.modules.ownership.mock.OwnerMock;
import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryRepositoryInterface;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameterRepositoryInterface;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.domain.validation.Notification;
import com.E3N.test.fundsRecovery.ValidE2E;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;

public class GetFundsRecoveryUseCaseTest extends UnitTest {

    @Mock
    private FundsRecoveryRepositoryInterface fundsRecoveryRepository;

    @Mock
    private TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository;

    @InjectMocks
    private GetFundsRecoveryUseCase useCase;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        Mockito.reset(fundsRecoveryRepository, trackingGraphParameterRepository);
    }

    @Test
    void givenInvalidFundsRecoveryId_whenCalling_execute_shouldReturn_notificationWithFundsNotFound(){
        when(fundsRecoveryRepository.findById(any()))
                .thenReturn(Optional.empty());
        var fundsRecoveryId = UUID.randomUUID().toString();
        var result = useCase.execute(fundsRecoveryId)
                .fold(
                        notification -> notification,
                        null
                );
        Assertions.assertInstanceOf(Notification.class, result);
        Assertions.assertEquals("FundsRecovery not found.", result.getViolations().getFirst().reason());
    }

    @Test
    void givenInvalidFundsRecoveryId_whenCalling_execute_shouldReturn_fundsRecovery(){
        var funds = FundsRecoveryMock.fundsRecoveryMock(FlowType.INTERACTIVE, SituationType.FRAUDULENT_ACCESS);
        when(fundsRecoveryRepository.findById(any()))
                .thenReturn(Optional.of(funds));
        var fundsRecoveryId = UUID.randomUUID().toString();
        var result = useCase.execute(fundsRecoveryId)
                .fold(
                        notification -> null,
                        fundsRecoveryOutputDto -> fundsRecoveryOutputDto
                );
        Assertions.assertInstanceOf(FundsRecoveryOutputDto.class, result);
        Assertions.assertEquals(funds.getId().toString(), result.id());
    }

    @Test
    void givenInvalidFundsRecoveryId_whenCalling_execute_shouldReturn_fundsRecoveryWithGraph(){
        var funds = FundsRecoveryMock.fundsRecoveryMock(FlowType.INTERACTIVE, SituationType.FRAUDULENT_ACCESS);
        var creditor = OwnerMock.getOwner(TypePerson.LEGAL_PERSON);
        var debtor = OwnerMock.getOwner(TypePerson.NATURAL_PERSON);
        var pix = PixInfoDtoMock.getPixInfo(
                creditor.getTaxIdNumber().getTaxIdNumber(),
                debtor.getTaxIdNumber().getTaxIdNumber(),
                creditor.getAccounts().getFirst().getNumber().getNumber(),
                debtor.getAccounts().getFirst().getNumber().getNumber(),
                ValidE2E.getE2E()
        );
        var tracking = TrackingGraphParametersMock.getTrackingGraphParameter(TrackingGraphParametersMock.getTrackingParameterDto(), pix, creditor, debtor, funds.getId().toString());
        when(fundsRecoveryRepository.findById(any()))
                .thenReturn(Optional.of(funds));
        when(trackingGraphParameterRepository.findByFundsRecoveryId(any()))
                .thenReturn(tracking);
        var fundsRecoveryId = UUID.randomUUID().toString();
        var result = useCase.execute(fundsRecoveryId)
                .fold(
                        notification -> null,
                        fundsRecoveryOutputDto -> fundsRecoveryOutputDto
                );
        Assertions.assertInstanceOf(FundsRecoveryOutputDto.class, result);
        Assertions.assertEquals(funds.getId().toString(), result.id());
        Assertions.assertNotNull(result.trackingGraph());
    }
}
