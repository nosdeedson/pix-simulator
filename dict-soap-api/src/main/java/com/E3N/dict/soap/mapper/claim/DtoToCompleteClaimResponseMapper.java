package com.E3N.dict.soap.mapper.claim;

import com.E3N.dict.application.claim.dto.createClaim.ClaimOutputDto;
import com.E3N.dict.soap.contract.CompleteClaimResponse;
import com.E3N.shared.utils.DateHelper;

import java.time.Instant;
import java.util.UUID;

public class DtoToCompleteClaimResponseMapper {

    public static CompleteClaimResponse getResponse(ClaimOutputDto dto) {
        var claimType = DtoToClaimTypeMapper.toClaimResponse(dto);
        var response = new CompleteClaimResponse();
        response.setClaim(claimType);
        response.setCorrelationId(UUID.randomUUID().toString());
        response.setResponseTime(DateHelper.fromInstant(Instant.now()));
        response.setSignature(UUID.randomUUID().toString());
        return response;
    }
}
