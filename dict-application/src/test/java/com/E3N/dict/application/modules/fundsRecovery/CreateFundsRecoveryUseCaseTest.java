package com.E3N.dict.application.modules.fundsRecovery;

import com.E3N.dict.application.UnitTest;
import com.E3N.dict.application.fundsRecovery.CreateFundsRecoveryUseCase;
import com.E3N.dict.application.fundsRecovery.dto.outPut.FundsRecoveryOutputDto;
import com.E3N.dict.application.gateway.pix.PixGateway;
import com.E3N.dict.application.modules.fundsRecovery.mocks.FundsRecoveryMock;
import com.E3N.dict.application.modules.fundsRecovery.mocks.PixInfoDtoMock;
import com.E3N.dict.application.modules.fundsRecovery.mocks.TrackingGraphParametersMock;
import com.E3N.dict.application.modules.ownership.mock.OwnerMock;
import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryRepositoryInterface;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.domain.modules.ownership.owner.OwnerRepositoryInterface;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameterRepositoryInterface;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.domain.validation.Notification;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyString;

public class CreateFundsRecoveryUseCaseTest extends UnitTest {

    @Mock
    private FundsRecoveryRepositoryInterface fundsRecoveryRepository;

    @Mock
    private TrackingGraphParameterRepositoryInterface trackingGraphParameterRepository;

    @Mock
    private OwnerRepositoryInterface ownerRepository;

    @Mock
    private PixGateway pixGateway;

    @InjectMocks
    private CreateFundsRecoveryUseCase useCase;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        Mockito.reset(fundsRecoveryRepository, trackingGraphParameterRepository, ownerRepository, pixGateway);
    }

    @Test
    void givenRootTransactionAlreadyUsed_whenCalling_execute_shouldReturnNotificationWithFundsRecoveryExist(){
        when(fundsRecoveryRepository.findByRootTransactionId(any()))
                .thenReturn(true);
        var dto = FundsRecoveryMock.getFundRecoveryDtoMock(FlowType.INTERACTIVE, SituationType.FRAUDULENT_ACCESS, false);
        var result = useCase.execute(dto)
                .fold(
                        notification -> notification,
                        null
                );
        Assertions.assertInstanceOf(Notification.class, result);
        Assertions.assertEquals("FundsRecovery already exist.", result.getViolations().getFirst().reason());
    }

    @Test
    void givenRootTransactionAlreadyUsed_whenCalling_execute_shouldReturnNotificationWithFlowTypePassedWrong(){
        when(fundsRecoveryRepository.findByRootTransactionId(any()))
                .thenReturn(false);
        var dto = FundsRecoveryMock.getFundRecoveryDtoMock(FlowType.INTERACTIVE, SituationType.FRAUDULENT_ACCESS, false);
        var result = useCase.execute(dto)
                .fold(
                        notification -> notification,
                        null
                );
        Assertions.assertInstanceOf(Notification.class, result);
        Assertions.assertEquals("When FlowType is INTERACTIVE fundsRecovery should not have trackingGraphParameters.", result.getViolations().getFirst().reason());
    }

    @Test
    void givenRootTransactionAlreadyUsed_whenCalling_execute_shouldReturnNotificationWithPixNotFound(){
        when(fundsRecoveryRepository.findByRootTransactionId(any()))
                .thenReturn(false);
        var dto = FundsRecoveryMock.getFundRecoveryDtoMock(FlowType.INTERACTIVE, SituationType.FRAUDULENT_ACCESS, true);
        var result = useCase.execute(dto)
                .fold(
                        notification -> notification,
                        null
                );
        Assertions.assertInstanceOf(Notification.class, result);
        Assertions.assertEquals("RootTransactionId does not exist.", result.getViolations().getFirst().reason());
    }

    @Test
    void givenRootTransactionAlreadyUsed_whenCalling_execute_shouldReturnFundsRecoveryWithoutTrackingGraph(){
        var creditor = OwnerMock.getOwner(TypePerson.NATURAL_PERSON);
        var debtor = OwnerMock.getOwner(TypePerson.LEGAL_PERSON);
        var dto = FundsRecoveryMock.getFundRecoveryDtoMock(FlowType.INTERACTIVE, SituationType.FRAUDULENT_ACCESS, true);
        var pix = PixInfoDtoMock.getPixInfo(
                creditor.getTaxIdNumber().getTaxIdNumber(),
                debtor.getTaxIdNumber().getTaxIdNumber(),
                creditor.getAccounts().getFirst().getNumber().getNumber(),
                debtor.getAccounts().getFirst().getNumber().getNumber(),
                dto.rootTransactionId()
        );
        when(fundsRecoveryRepository.findByRootTransactionId(any()))
                .thenReturn(false);
        when(pixGateway.getInfoPix(anyString()))
                .thenReturn(pix);
        when(ownerRepository.findByTaxIdNumber(pix.creditorDocument()))
                .thenReturn(Optional.of(creditor));
        when(ownerRepository.findByTaxIdNumber(pix.debtorDocument()))
                .thenReturn(Optional.of(debtor));
        var result = useCase.execute(dto)
                .fold(
                        notification -> null,
                        outputDto -> outputDto
                );
        Assertions.assertInstanceOf(FundsRecoveryOutputDto.class, result);
        Assertions.assertEquals(pix.e2e(), result.rootTransactionId());
        Assertions.assertNull(result.trackingGraph());
    }

    @Test
    void givenRootTransactionAlreadyUsed_whenCalling_execute_shouldReturnFundsRecoveryWithTrackingGraph(){
        var creditor = OwnerMock.getOwner(TypePerson.NATURAL_PERSON);
        var debtor = OwnerMock.getOwner(TypePerson.LEGAL_PERSON);
        var dto = FundsRecoveryMock.getFundRecoveryDtoMock(FlowType.AUTOMATED, SituationType.FRAUDULENT_ACCESS, false);
        var pix = PixInfoDtoMock.getPixInfo(
                creditor.getTaxIdNumber().getTaxIdNumber(),
                debtor.getTaxIdNumber().getTaxIdNumber(),
                creditor.getAccounts().getFirst().getNumber().getNumber(),
                debtor.getAccounts().getFirst().getNumber().getNumber(),
                dto.rootTransactionId()
        );
        var funds = FundsRecoveryMock.fundsRecoveryMock(FlowType.AUTOMATED, SituationType.FRAUDULENT_ACCESS);
        var trackingGraph = TrackingGraphParametersMock.getTrackingGraphParameter(dto.trackingGraph(), pix, creditor, debtor, funds.getId().toString());
        when(fundsRecoveryRepository.findByRootTransactionId(any()))
                .thenReturn(false);
        when(pixGateway.getInfoPix(anyString()))
                .thenReturn(pix);
        when(ownerRepository.findByTaxIdNumber(pix.creditorDocument()))
                .thenReturn(Optional.of(creditor));
        when(ownerRepository.findByTaxIdNumber(pix.debtorDocument()))
                .thenReturn(Optional.of(debtor));
        when(fundsRecoveryRepository.save(any()))
                .thenReturn(funds);
        when(trackingGraphParameterRepository.save(any()))
                .thenReturn(trackingGraph);
        var result = useCase.execute(dto)
                .fold(
                        notification -> null,
                        outputDto -> outputDto
                );
        Assertions.assertInstanceOf(FundsRecoveryOutputDto.class, result);
        Assertions.assertEquals(pix.e2e(), result.rootTransactionId());
        Assertions.assertNotNull(result.trackingGraph());
    }




}
