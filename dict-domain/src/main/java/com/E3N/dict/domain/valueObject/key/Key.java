package com.E3N.dict.domain.valueObject.key;

import com.E3N.dict.domain.ValueObject;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.domain.validation.Notification;

@SuppressWarnings("all")
public class Key extends ValueObject {
    private String key;
    private TypeKey type;
    private Notification notification;

    private Key(String key, TypeKey type) {
        this.key = key;
        this.type = type;
        this.validate();
    }

    public static Key getInstance(final String key, final TypeKey type) {
        return new Key(key, type);
    }

    @Override
    protected void validate() {
        this.notification = Notification.create();
        this.notification = (Notification) new KeyValidator(this).validate();
        if (this.notification.hasError()) {
            this.key = null;
            this.type = null;
        }
    }

    public TypeKey getType() {
        return type;
    }

    public String getKey() {
        return key;
    }

    public Notification getNotification() {
        return notification;
    }
}
