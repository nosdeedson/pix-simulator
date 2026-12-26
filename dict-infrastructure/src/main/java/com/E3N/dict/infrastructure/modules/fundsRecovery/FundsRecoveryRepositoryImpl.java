package com.E3N.dict.infrastructure.modules.fundsRecovery;

import com.E3N.dict.domain.modules.fundsRecovery.FundsRecovery;
import com.E3N.dict.domain.modules.fundsRecovery.FundsRecoveryRepositoryInterface;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class FundsRecoveryRepositoryImpl implements FundsRecoveryRepositoryInterface {

    private final FundsRecoveryJPARepository fundsRecoveryRepository;

    public FundsRecoveryRepositoryImpl(FundsRecoveryJPARepository fundsRecoveryRepository) {
        this.fundsRecoveryRepository = fundsRecoveryRepository;
    }

    @Override
    public FundsRecovery save(FundsRecovery entity) {
        var fr = FundsRecoveryJPAEntity.from(entity);
        return FundsRecoveryJPAEntity.toDomain(fundsRecoveryRepository.save(fr));
    }

    @Override
    public void delete(UUID id) {
        fundsRecoveryRepository.deleteById(id.toString());
    }

    @Override
    public Optional<FundsRecovery> findById(UUID id) {
        var entity = fundsRecoveryRepository.findById(id.toString());
        return entity.map(FundsRecoveryJPAEntity::toDomain);
    }

    @Override
    public List<FundsRecovery> findAll() {
        return fundsRecoveryRepository.findAll().stream().map(FundsRecoveryJPAEntity::toDomain).toList();
    }

    @Override
    public FundsRecovery update(FundsRecovery entity) {
        var fr = FundsRecoveryJPAEntity.from(entity);
        var updated = fundsRecoveryRepository.save(fr);
        return FundsRecoveryJPAEntity.toDomain(updated);
    }

    @Override
    public boolean findByRootTransactionId(String rootTransactionId) {
        return fundsRecoveryRepository.existsByRootTransactionId(rootTransactionId);
    }
}
