package com.E3N.dict.domain.modules.fundsRecovery;

import com.E3N.dict.domain.validation.ValidationHandler;
import com.E3N.dict.domain.validation.Validator;
import com.E3N.dict.domain.validation.Violation;
import com.E3N.shared.utils.ValidateEmail;
import com.E3N.shared.utils.ValidatePhone;

import java.util.regex.Pattern;

public class FundsRecoveryValidator extends Validator {

    private static final String E2E_REGEX = "^E\\d{8}\\d{4}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])([01]\\d|2[0-3])[0-5]\\d[a-zA-Z0-9]{11}$";
    private final Pattern pattern = Pattern.compile(E2E_REGEX);

    private final FundsRecovery fundsRecovery;

    public FundsRecoveryValidator(FundsRecovery fundsRecovery) {
        super(fundsRecovery.getNotification());
        this.fundsRecovery = fundsRecovery;
    }

    @Override
    public ValidationHandler validate() {
        if (FlowType.INTERACTIVE.equals(fundsRecovery.getFlowType())){
            validationHandler().append(new Violation("When FlowType is present TrackingGraphParameters mus be null", "FlowType", "FundsRecovery.flowType"));
        }
        if (!pattern.matcher(fundsRecovery.getRootTransactionId()).matches())
            validationHandler().append(new Violation("EndToEndId is not valid.", "rootTransactionId", "FundsRecovery.rootTransactionId"));
        if (!ValidateEmail.isValid(fundsRecovery.getEmail()))
            validationHandler().append(new Violation("Email is not valid.", "email", "FundsRecovery.emaiil"));
        if (!ValidatePhone.isValid(fundsRecovery.getPhone()))
            validationHandler().append( new Violation("Phone is not valid", "phone", "FundsRecovery.phone"));

        return validationHandler();
    }
}
