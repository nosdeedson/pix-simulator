package com.E3N.dict.domain.modules.fundsRecovery;

public enum FundsRecoveryStatus {

    ANALYSED(1),
    AWAITING_ANALYSIS(2),
    CANCELLED(3),
    COMPLETED(4),
    CREATED(5),
    REFUNDING(6),
    TRACKED(7);

    private final int pin;

    FundsRecoveryStatus(int pin) {
        this.pin = pin;
    }

    public int getPin() {
        return pin;
    }
}
