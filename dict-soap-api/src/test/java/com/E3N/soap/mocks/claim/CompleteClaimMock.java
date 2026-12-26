package com.E3N.soap.mocks.claim;

import com.E3N.dict.soap.contract.CompleteClaimRequest;
import com.E3N.dict.soap.contract.CompleteClaimResponse;

import java.util.UUID;

public final class CompleteClaimMock {

    public static CompleteClaimRequest getRequest(String claimId, String participant){
        var request = new CompleteClaimRequest();
        request.setClaimId(claimId);
        request.setParticipant(participant);
        request.setRequestId(UUID.randomUUID().toString());
        request.setSignature(UUID.randomUUID().toString());
        return request;
    }

}
