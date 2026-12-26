package com.E3N.dict.infrastructure.modules.fundsRecovery.trackingGraphInformation;

import com.E3N.dict.domain.modules.trackingGraphParameter.Person;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.infrastructure.GenericEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity(name = "Person")
@Table(name = "person")
public class PersonJPAEntity extends GenericEntity {
    private String id;
    private TypePerson typePerson;

    public PersonJPAEntity() {
    }

    public PersonJPAEntity(String id, Instant createdAt, Instant updatedAt, Instant deletedAt, String id1, TypePerson typePerson) {
        super(id, createdAt, updatedAt, deletedAt);
        this.id = id1;
        this.typePerson = typePerson;
    }

    public static PersonJPAEntity from(Person person){
        var entity = new PersonJPAEntity();
        entity.id = person.getId().toString();
        entity.setCreatedAt(person.getCreatedAt());
        entity.setUpdatedAt(person.getUpdatedAt());
        entity.setDeletedAt(person.getDeletedAt());
        entity.typePerson = person.getTypePerson();
        return entity;
    }

    public static Person from(PersonJPAEntity jpaEntity){
        return Person.getInstance(jpaEntity.id, jpaEntity.typePerson);
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    public TypePerson getTypePerson() {
        return typePerson;
    }

    public void setTypePerson(TypePerson typePerson) {
        this.typePerson = typePerson;
    }
}
