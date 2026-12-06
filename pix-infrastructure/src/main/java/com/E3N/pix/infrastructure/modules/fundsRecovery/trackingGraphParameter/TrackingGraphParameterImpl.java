package com.E3N.pix.infrastructure.modules.fundsRecovery.trackingGraphParameter;

import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameter;
import com.E3N.pix.domain.modules.trackingGraphParameter.TrackingGraphParameterRepositoryInterface;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Component
public class TrackingGraphParameterImpl implements TrackingGraphParameterRepositoryInterface {

    private final TrackingGraphParameterJPARepository graphParameterJPARepository;

    public TrackingGraphParameterImpl(TrackingGraphParameterJPARepository graphParameterJPARepository) {
        this.graphParameterJPARepository = graphParameterJPARepository;
    }

    @Override
    public TrackingGraphParameter save(TrackingGraphParameter entity) {
        var tgp = TrackingGraphParameterJPAEntity.from(entity);
        var saved = this.graphParameterJPARepository.save(tgp);
        return TrackingGraphParameterJPAEntity.toDomain(saved);
    }

    @Override
    public void delete(UUID id) {
        this.graphParameterJPARepository.deleteById(id.toString());
    }

    @Override
    public Optional<TrackingGraphParameter> findById(UUID id) {
        var entity = this.graphParameterJPARepository.findById(id.toString());
        return entity.map(TrackingGraphParameterJPAEntity::toDomain);
    }

    @Override
    public List<TrackingGraphParameter> findAll() {
        return this.graphParameterJPARepository.findAll().stream()
                .map(TrackingGraphParameterJPAEntity::toDomain)
                .toList();
    }

    @Override
    public TrackingGraphParameter update(TrackingGraphParameter entity) {
        var tgp = TrackingGraphParameterJPAEntity.from(entity);
        return TrackingGraphParameterJPAEntity.toDomain(this.graphParameterJPARepository.save(tgp));
    }
}
