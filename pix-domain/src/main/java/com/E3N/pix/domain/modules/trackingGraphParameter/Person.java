package com.E3N.pix.domain.modules.trackingGraphParameter;

import com.E3N.pix.domain.shared.TypePerson;

public class Person {
    String id;
    TypePerson typePerson;

    private Person(String id, TypePerson typePerson) {
        this.id = id;
        this.typePerson = typePerson;
    }

    public static Person getInstance(final String id, TypePerson typePerson){
        return new Person(id, typePerson);
    }

    public String getId() {
        return id;
    }

    public TypePerson getTypePerson() {
        return typePerson;
    }
}
