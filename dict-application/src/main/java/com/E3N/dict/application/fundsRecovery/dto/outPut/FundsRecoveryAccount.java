package com.E3N.dict.application.fundsRecovery.dto.outPut;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public record FundsRecoveryAccount(
        String id,
        String ownerId,
        String participant,
        Instant openingDate
) {


    public static List<FundsRecoveryAccount> getAccount(List<com.E3N.dict.domain.modules.trackingGraphParameter.FundsRecoveryAccount> accounts){
        var list = new ArrayList<FundsRecoveryAccount>();
        accounts.forEach(it -> {
            var acc = new FundsRecoveryAccount(it.getId().toString(), it.getOwnerId(), it.getParticipant(), it.getOpeningDate());
            list.add(acc);
        });
        return list;
    }
}
