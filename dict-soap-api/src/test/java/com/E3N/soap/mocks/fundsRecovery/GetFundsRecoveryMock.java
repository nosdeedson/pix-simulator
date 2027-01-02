package com.E3N.soap.mocks.fundsRecovery;

import com.E3N.dict.soap.contract.GetFundsRecoveryRequest;

public final class GetFundsRecoveryMock {

    public static GetFundsRecoveryRequest getFundsRecoveryRequestMock(String fundsRecoveryId){
        var request = new GetFundsRecoveryRequest();
        request.setFundsRecoveryId(fundsRecoveryId);
        return request;
    }
}
