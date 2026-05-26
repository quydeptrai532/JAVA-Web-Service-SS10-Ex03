package com.example.ex03.repository;

import com.example.ex03.model.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
}