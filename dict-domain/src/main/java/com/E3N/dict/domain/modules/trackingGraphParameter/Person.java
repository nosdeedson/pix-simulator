package com.E3N.dict.domain.modules.trackingGraphParameter;

import com.E3N.dict.domain.Entity;
import com.E3N.dict.domain.shared.TypePerson;

public class Person extends Entity {
    String id;
    TypePerson typePerson;

    private Person(String id, TypePerson typePerson) {
        super();
        this.id = id;
        this.typePerson = typePerson;
    }

    public static Person getInstance(final String id, TypePerson typePerson){
        return new Person(id, typePerson);
    }

    @Override
    protected void validate() {
        throw new RuntimeException("Not implemented.");
    }

    public TypePerson getTypePerson() {
        return typePerson;
    }
}
