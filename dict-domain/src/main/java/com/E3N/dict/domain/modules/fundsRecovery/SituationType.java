package com.E3N.dict.domain.modules.fundsRecovery;

public enum SituationType {

    ACCOUNT_TAKEOVER(1),
    COERCION(2),
    FRAUDULENT_ACCESS(3),
    OTHER(4),
    SCAM(5),
    UNKNOWN(6);

    private final int pin;

    SituationType(int pin) {
        this.pin = pin;
    }

    public int getPin() {
        return pin;
    }
}
