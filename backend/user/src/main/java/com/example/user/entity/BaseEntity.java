package com.example.user.entity;

import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;

@Setter
public abstract class BaseEntity<ID> implements Persistable<ID> {

    @Transient
    private transient boolean isNew = true;

    @Override
    public boolean isNew() {
        return isNew;
    }

    public void markNotNew() {
        this.isNew = false;
    }

    @Override
    public abstract @Nullable ID getId();
}
