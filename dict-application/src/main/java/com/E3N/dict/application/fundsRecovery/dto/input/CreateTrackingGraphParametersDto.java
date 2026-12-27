package com.E3N.dict.application.fundsRecovery.dto.input;

import com.E3N.dict.service.fundsRecovery.TrackingGraphParametersDto;

public record CreateTrackingGraphParametersDto(
        Integer minTransactionAmount,
        Integer maxTransactions,
        String hopWindow,
        Integer maxHops
) {

    public TrackingGraphParametersDto toDto(){
        return new TrackingGraphParametersDto(
                this.minTransactionAmount,
                this.maxTransactions,
                this.hopWindow,
                this.maxHops
        );
    }
}
