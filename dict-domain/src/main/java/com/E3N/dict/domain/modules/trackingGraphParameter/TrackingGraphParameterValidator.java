package com.E3N.dict.domain.modules.trackingGraphParameter;

import com.E3N.dict.domain.validation.ValidationHandler;
import com.E3N.dict.domain.validation.Validator;
import com.E3N.dict.domain.validation.Violation;

import java.util.List;

public class TrackingGraphParameterValidator extends Validator {

    private static final int MINIMUM_VALUE_TO_BE_IN_GRAPH = 200;
    private static final int MAXIMUM_TRANSACTIONS = 5;
    private static final List<String> PERIOD_OF_RESOLUTION = List.of("PT2H", "PT24H");
    private static final int MAX_DEPTH = 2;

    private final TrackingGraphParameter trackingGraphParameter;

    public TrackingGraphParameterValidator(TrackingGraphParameter trackingGraphParameter) {
        super(trackingGraphParameter.getNotification());
        this.trackingGraphParameter = trackingGraphParameter;
    }

    @Override
    public ValidationHandler validate() {
        if (trackingGraphParameter.getMinTransactionAmount().intValue() < MINIMUM_VALUE_TO_BE_IN_GRAPH)
            validationHandler().append(
                    new Violation(String.format("The value must be greater or equal to: %d", MINIMUM_VALUE_TO_BE_IN_GRAPH),
                            "minTransactionAmount", "TrackingGraphParameterValidator.minTransactionAmount")
            );
        if (trackingGraphParameter.getMaxTransactions() > MAXIMUM_TRANSACTIONS)
            validationHandler().append(
                    new Violation(String.format("The value must be less than: %d", MAXIMUM_TRANSACTIONS),
                            "maxTransactions", "TrackingGraphParameterValidator.maxTransactions")
            );
        if (trackingGraphParameter.getMaxHops() > MAX_DEPTH)
            validationHandler().append(
                    new Violation(String.format("The value must be less than: %d", MAX_DEPTH),
                            "maxHops", "TrackingGraphParameterValidator.maxHops")
            );
        if (!PERIOD_OF_RESOLUTION.contains(trackingGraphParameter.getHopWindow()))
            validationHandler().append(
                    new Violation(String.format("The value must be in: %s", PERIOD_OF_RESOLUTION),
                            "maxHops", "TrackingGraphParameterValidator.maxHops")
            );
        return validationHandler();
    }
}
