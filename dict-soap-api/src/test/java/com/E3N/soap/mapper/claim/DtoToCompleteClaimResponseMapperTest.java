package com.E3N.soap.mapper.claim;

import com.E3N.dict.soap.contract.CompleteClaimResponse;
import com.E3N.dict.soap.mapper.claim.DtoToCompleteClaimResponseMapper;
import com.E3N.soap.mocks.claim.ClaimOutputDtoMock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DtoToCompleteClaimResponseMapperTest {

    @Test
    void givenClaimOutput_whenCalling_getResponse_shouldReturnCompleteClaimResponse(){
        var dto = ClaimOutputDtoMock.mockClaimOutputDto();
        var result = DtoToCompleteClaimResponseMapper.getResponse(dto);
        Assertions.assertInstanceOf(CompleteClaimResponse.class, result);
    }
}
