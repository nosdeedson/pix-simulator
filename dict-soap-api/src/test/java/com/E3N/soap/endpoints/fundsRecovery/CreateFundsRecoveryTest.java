package com.E3N.soap.endpoints.fundsRecovery;

import com.E3N.dict.application.gateway.pix.PixGateway;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.infrastructure.modules.fundsRecovery.FundsRecoveryRepositoryImpl;
import com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphParameter.TrackingGraphParameterRepositoryImpl;
import com.E3N.dict.infrastructure.modules.ownership.owner.OwnerRepositoryImpl;
import com.E3N.dict.soap.contract.CreateFundsRecoveryResponse;
import com.E3N.dict.soap.contract.FlowType;
import com.E3N.dict.soap.endpoints.FundsRecovery;
import com.E3N.dict.soap.exceptionHandler.SoapFaultException;
import com.E3N.soap.UnitTest;
import com.E3N.soap.mocks.entryKey.OwnerMock;
import com.E3N.soap.mocks.fundsRecovery.CreateFundsRecoveryRequestMock;
import com.E3N.soap.mocks.fundsRecovery.SoapFundsRecoveryMock;
import com.E3N.soap.mocks.fundsRecovery.SoapPixInfoMock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;

@ExtendWith(MockitoExtension.class)
public class CreateFundsRecoveryTest extends UnitTest {

    @Mock
    private FundsRecoveryRepositoryImpl recoveryRepository;

    @Mock
    private TrackingGraphParameterRepositoryImpl trackingGraphParameterRepository;

    @Mock
    private OwnerRepositoryImpl ownerRepository;

    @Mock
    private PixGateway pixGateway;

    private FundsRecovery fundsRecoveryEndpoint;

    @BeforeEach
    void setUp(){
        fundsRecoveryEndpoint = new FundsRecovery(recoveryRepository, trackingGraphParameterRepository, ownerRepository, pixGateway);
    }

    @Test
    void shouldBeInstantiated(){
        Assertions.assertNotNull(recoveryRepository);
        Assertions.assertNotNull(trackingGraphParameterRepository);
        Assertions.assertNotNull(ownerRepository);
        Assertions.assertNotNull(pixGateway);
        Assertions.assertNotNull(fundsRecoveryEndpoint);
    }

    @Test
    void givenExistentExistentRootTransaction_whenCalling_execute_shouldReturnNotification_withFundRecoveryExists(){
        when(recoveryRepository.findByRootTransactionId(any()))
                .thenReturn(true);
        var request = CreateFundsRecoveryRequestMock.createFundsRecoveryRequestMock(true, FlowType.INTERACTIVE);
        var result = Assertions.assertThrows(SoapFaultException.class, () -> fundsRecoveryEndpoint.createFundsRecovery(request));
        Assertions.assertNotNull(request);
        Assertions.assertEquals("FundsRecovery already exist.", result.getNotification().getViolations().getFirst().reason());
    }

    @Test
    void givenNoExistentExistentRootTransaction_whenCalling_execute_shouldReturnNotification_withTrackingGraphShouldNotBePresent(){
        when(recoveryRepository.findByRootTransactionId(any()))
                .thenReturn(false);
        var request = CreateFundsRecoveryRequestMock.createFundsRecoveryRequestMock(false, FlowType.INTERACTIVE);
        var result = Assertions.assertThrows(SoapFaultException.class, () -> fundsRecoveryEndpoint.createFundsRecovery(request));
        Assertions.assertNotNull(request);
        Assertions.assertEquals("When FlowType is INTERACTIVE fundsRecovery should not have trackingGraphParameters.", result.getNotification().getViolations().getFirst().reason());
    }

    @Test
    void givenNoExistentExistentRootTransaction_whenCalling_execute_shouldReturnNotification_withRootTransactionDoesNotExist(){
        when(recoveryRepository.findByRootTransactionId(any()))
                .thenReturn(false);
        when(pixGateway.getInfoPix(any()))
                .thenReturn(null);
        var request = CreateFundsRecoveryRequestMock.createFundsRecoveryRequestMock(true, FlowType.INTERACTIVE);
        var result = Assertions.assertThrows(SoapFaultException.class, () -> fundsRecoveryEndpoint.createFundsRecovery(request));
        Assertions.assertNotNull(request);
        Assertions.assertEquals("RootTransactionId does not exist.", result.getNotification().getViolations().getFirst().reason());
    }

    @Test
    void givenNoExistentExistentRootTransaction_whenCalling_execute_shouldReturnFundsRecovery(){
        var request = CreateFundsRecoveryRequestMock.createFundsRecoveryRequestMock(true, FlowType.INTERACTIVE);
        var pix = SoapPixInfoMock.pixInfoDtoMock(request.getFundsRecovery().getRootTransactionId());
        var creditor = OwnerMock.createOwner(TypePerson.LEGAL_PERSON);
        var debtor = OwnerMock.createOwner(TypePerson.NATURAL_PERSON);
        when(recoveryRepository.findByRootTransactionId(any()))
                .thenReturn(false);
        when(pixGateway.getInfoPix(any()))
                .thenReturn(pix);
        when(ownerRepository.findByTaxIdNumber(pix.creditorDocument()))
                .thenReturn(Optional.of(creditor));
        when(ownerRepository.findByTaxIdNumber(pix.debtorDocument()))
                .thenReturn(Optional.of(debtor));
        var result = fundsRecoveryEndpoint.createFundsRecovery(request);
        Assertions.assertInstanceOf(CreateFundsRecoveryResponse.class, result);
        Assertions.assertEquals(pix.e2e(), result.getFundsRecovery().getRootTransactionId());
        Assertions.assertNull(result.getTrackingGraph());
    }

    @Test
    void givenNoExistentExistentRootTransaction_whenCalling_execute_shouldReturnFundsRecoveryWithTrackingGraph(){
        var request = CreateFundsRecoveryRequestMock.createFundsRecoveryRequestMock(false, FlowType.AUTOMATED);
        var funds = SoapFundsRecoveryMock.fundsRecoveryMock(request);
        var pix = SoapPixInfoMock.pixInfoDtoMock(request.getFundsRecovery().getRootTransactionId());
        var creditor = OwnerMock.createOwner(TypePerson.LEGAL_PERSON);
        var debtor = OwnerMock.createOwner(TypePerson.NATURAL_PERSON);
        var trackingGraph = SoapFundsRecoveryMock.trackingGraphParameterMock(creditor, debtor, pix, funds);
        when(recoveryRepository.findByRootTransactionId(any()))
                .thenReturn(false);
        when(pixGateway.getInfoPix(any()))
                .thenReturn(pix);
        when(ownerRepository.findByTaxIdNumber(pix.creditorDocument()))
                .thenReturn(Optional.of(creditor));
        when(ownerRepository.findByTaxIdNumber(pix.debtorDocument()))
                .thenReturn(Optional.of(debtor));
        when(recoveryRepository.save(any()))
                .thenReturn(funds);
        when(trackingGraphParameterRepository.save(any()))
                .thenReturn(trackingGraph);
        var result = fundsRecoveryEndpoint.createFundsRecovery(request);
        Assertions.assertInstanceOf(CreateFundsRecoveryResponse.class, result);
        Assertions.assertEquals(pix.e2e(), result.getFundsRecovery().getRootTransactionId());
        Assertions.assertNotNull(result.getTrackingGraph());
        Assertions.assertNotNull(result.getTrackingGraph().getAccounts());
        Assertions.assertNotNull(result.getTrackingGraph().getTransactions());
        Assertions.assertNotNull(result.getTrackingGraph().getPersons());
    }

}
