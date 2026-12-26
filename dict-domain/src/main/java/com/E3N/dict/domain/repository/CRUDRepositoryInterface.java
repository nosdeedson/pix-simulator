package com.E3N.dict.domain.repository;

public interface CRUDRepositoryInterface<T> extends
        CreateRepositoryInterface<T>,
        ReadRepositoryInterface<T>,
        UpdateRepositoryInterface<T>,
        DeleteRepositoryInterface<T> {
}
