package com.E3N.dict.application.fundsRecovery.dto.outPut;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public record Account(
        String id,
        String ownerId,
        String participant,
        Instant openingDate
) {


    public static List<Account> getAccount(List<com.E3N.dict.domain.modules.trackingGraphParameter.Account> accounts){
        var list = new ArrayList<Account>();
        accounts.forEach(it -> {
            var acc = new Account(it.getId().toString(), it.getOwnerId(), it.getParticipant(), it.getOpeningDate());
            list.add(acc);
        });
        return list;
    }
}
