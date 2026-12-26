package com.E3N.dict.infrastructure.modules.fundsRecovery;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FundsRecoveryJPARepository extends JpaRepository<FundsRecoveryJPAEntity, String> {
    boolean existsByRootTransactionId(String rootTransactionId);
}
