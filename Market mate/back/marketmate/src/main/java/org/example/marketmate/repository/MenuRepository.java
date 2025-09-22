package org.example.marketmate.repository;

import org.example.marketmate.entity.Menus;
import org.example.marketmate.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MenuRepository extends JpaRepository<Menus, String> {
    List<Menus> findByStoreId(String storeId);
}
