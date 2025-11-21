package com.inventory.repository;

import com.inventory.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    // Custom query to support search by name (case-insensitive)
    List<Item> findByNameContainingIgnoreCase(String keyword);
}

