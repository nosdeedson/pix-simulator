package com.E3N.pix.infrastructure.modules.fundsRecovery;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FundsRecoveryJPARepository extends JpaRepository<FundsRecoveryJPAEntity, String> {
    boolean existsByRootTransactionId(String rootTransactionId);
}
