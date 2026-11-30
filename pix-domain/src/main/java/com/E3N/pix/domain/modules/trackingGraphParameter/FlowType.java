package com.E3N.pix.domain.modules.trackingGraphParameter;

public enum FlowType {

    AUTOMATED(1),
    INTERACTIVE(2);

    private final int pin;

    FlowType(int pin) {
        this.pin = pin;
    }

    public int getPin() {
        return pin;
    }
}
