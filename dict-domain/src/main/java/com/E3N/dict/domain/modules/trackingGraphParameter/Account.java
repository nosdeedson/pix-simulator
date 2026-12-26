package com.E3N.dict.domain.modules.trackingGraphParameter;

import com.E3N.dict.domain.Entity;

import java.time.Instant;

public class Account extends Entity {
    private final String id;
    private final String ownerId;
    private final String participant;
    private final Instant openingDate;

    private Account(String id, String ownerId, String participant, Instant openingDate) {
        super();
        this.id = id;
        this.ownerId = ownerId;
        this.participant = participant;
        this.openingDate = openingDate;
    }

    public static Account getInstance(
            String id,
            String ownerId,
            String participant,
            Instant openingDate
    ) {
        return new Account(id, ownerId, participant, openingDate);
    }

    @Override
    protected void validate() {
        throw new RuntimeException("Not implemented");
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getParticipant() {
        return participant;
    }

    public Instant getOpeningDate() {
        return openingDate;
    }
}
