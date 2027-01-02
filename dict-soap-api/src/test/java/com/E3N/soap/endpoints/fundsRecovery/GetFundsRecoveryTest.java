package com.E3N.soap.endpoints.fundsRecovery;

import com.E3N.dict.application.gateway.pix.PixGateway;
import com.E3N.dict.domain.modules.fundsRecovery.FlowType;
import com.E3N.dict.domain.modules.fundsRecovery.SituationType;
import com.E3N.dict.infrastructure.modules.fundsRecovery.FundsRecoveryRepositoryImpl;
import com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphParameter.TrackingGraphParameterRepositoryImpl;
import com.E3N.dict.infrastructure.modules.ownership.owner.OwnerRepositoryImpl;
import com.E3N.dict.soap.contract.GetFundsRecoveryResponse;
import com.E3N.dict.soap.endpoints.FundsRecovery;
import com.E3N.dict.soap.exceptionHandler.SoapFaultException;
import com.E3N.soap.UnitTest;
import com.E3N.soap.mocks.fundsRecovery.GetFundsRecoveryMock;
import com.E3N.soap.mocks.fundsRecovery.SoapFundsRecoveryMock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;

@ExtendWith(MockitoExtension.class)
public class GetFundsRecoveryTest extends UnitTest {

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
    void givenUnExistentFundsRecoveryId_whenCalling_getFundsRecoveryResponse_shouldReturnSoapException(){
        when(recoveryRepository.findById(any()))
                .thenReturn(Optional.empty());
        var request = GetFundsRecoveryMock.getFundsRecoveryRequestMock(UUID.randomUUID().toString());
        var result = Assertions.assertThrows(SoapFaultException.class, () -> fundsRecoveryEndpoint.getFundsRecoveryResponse(request));
        Assertions.assertNotNull(result);
        Assertions.assertEquals("FundsRecovery not found.", result.getNotification().getViolations().getFirst().reason());
    }

    @Test
    void givenUnExistentFundsRecoveryId_whenCalling_getFundsRecoveryResponse_shouldReturnFundsRecovery(){
        var funds = SoapFundsRecoveryMock.fundsRecoveryMock(FlowType.INTERACTIVE, SituationType.FRAUDULENT_ACCESS);
        when(recoveryRepository.findById(any()))
                .thenReturn(Optional.of(funds));
        var request = GetFundsRecoveryMock.getFundsRecoveryRequestMock(funds.getId().toString());
        var result = fundsRecoveryEndpoint.getFundsRecoveryResponse(request);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(GetFundsRecoveryResponse.class, result);
        Assertions.assertEquals(funds.getRootTransactionId(), result.getFundsRecovery().getRootTransactionId());
    }
}
