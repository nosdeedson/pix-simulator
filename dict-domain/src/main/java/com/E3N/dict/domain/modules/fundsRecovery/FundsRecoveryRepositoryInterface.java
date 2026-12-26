package com.E3N.dict.domain.modules.fundsRecovery;

import com.E3N.dict.domain.repository.CRUDRepositoryInterface;

import java.util.Optional;

public interface FundsRecoveryRepositoryInterface extends CRUDRepositoryInterface<FundsRecovery> {
    boolean findByRootTransactionId(String rootTransactionId);
}
