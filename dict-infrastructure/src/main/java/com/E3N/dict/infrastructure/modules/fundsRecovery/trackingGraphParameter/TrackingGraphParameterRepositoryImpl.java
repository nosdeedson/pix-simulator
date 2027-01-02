package com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphParameter;

import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.dict.domain.modules.trackingGraphParameter.TrackingGraphParameterRepositoryInterface;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Component
public class TrackingGraphParameterRepositoryImpl implements TrackingGraphParameterRepositoryInterface {

    private final TrackingGraphParameterJPARepository graphParameterJPARepository;

    public TrackingGraphParameterRepositoryImpl(TrackingGraphParameterJPARepository graphParameterJPARepository) {
        this.graphParameterJPARepository = graphParameterJPARepository;
    }

    @Override
    public TrackingGraphParameter save(TrackingGraphParameter entity) {
        var tgp = TrackingGraphParameterJPAEntity.from(entity);
        var saved = this.graphParameterJPARepository.save(tgp);
        return TrackingGraphParameterJPAEntity.from(saved);
    }

    @Override
    public void delete(UUID id) {
        this.graphParameterJPARepository.deleteById(id.toString());
    }

    @Override
    public Optional<TrackingGraphParameter> findById(UUID id) {
        var entity = this.graphParameterJPARepository.findById(id.toString());
        return entity.map(TrackingGraphParameterJPAEntity::from);
    }

    @Override
    public List<TrackingGraphParameter> findAll() {
        return this.graphParameterJPARepository.findAll().stream()
                .map(TrackingGraphParameterJPAEntity::from)
                .toList();
    }

    @Override
    public TrackingGraphParameter update(TrackingGraphParameter entity) {
        var tgp = TrackingGraphParameterJPAEntity.from(entity);
        return TrackingGraphParameterJPAEntity.from(this.graphParameterJPARepository.save(tgp));
    }

    @Override
    public TrackingGraphParameter findByFundsRecoveryId(String fundsRecoveryId) {
        var optionalTrackingGraphParameterJPA = this.graphParameterJPARepository.findByFundsRecoveryId(fundsRecoveryId);
        return optionalTrackingGraphParameterJPA.map(TrackingGraphParameterJPAEntity::from).orElse(null);
    }
}
