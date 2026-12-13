package com.E3N.pix.domain.modules.trackingGraphParameter;

import java.time.Instant;

public class Account {
    private final String id;
    private final String ownerId;
    private final String participant;
    private final Instant openingDate;

    private Account(String id, String ownerId, String participant, Instant openingDate) {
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

    public String getId() {
        return id;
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
