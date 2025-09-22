package org.example.marketmate.repository;

import org.example.marketmate.entity.Stores;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StoreRepository extends JpaRepository<Stores, String> {
    Optional<Stores> findByUserId(String userId);
}
