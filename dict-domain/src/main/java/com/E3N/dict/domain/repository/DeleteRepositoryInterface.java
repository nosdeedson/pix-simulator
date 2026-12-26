package com.E3N.dict.domain.repository;

import java.util.UUID;

public interface DeleteRepositoryInterface <T>{
    void delete(UUID id);
}
