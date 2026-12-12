package com.E3N.pix.domain.modules.fundsRecovery;

import com.E3N.pix.domain.repository.CRUDRepositoryInterface;

import java.util.Optional;

public interface FundsRecoveryRepositoryInterface extends CRUDRepositoryInterface<FundsRecovery> {
    boolean findByRootTransactionId(String rootTransactionId);
}
