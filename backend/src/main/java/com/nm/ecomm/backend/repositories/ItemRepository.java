package com.nm.ecomm.backend.repositories;

import com.nm.ecomm.backend.entities.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByUserId(Long userId);
}
