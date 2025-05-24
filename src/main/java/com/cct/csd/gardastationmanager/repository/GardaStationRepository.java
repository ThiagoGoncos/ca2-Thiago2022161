package com.cct.csd.gardastationmanager.repository;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // Marks this interface as a Spring component for data access
public interface GardaStationRepository extends JpaRepository<GardaStation, Long> {
    // Extends JpaRepository to get basic CRUD methods (save, findAll, findById, delete, etc.)
    // <GardaStation, Long> means the entity is GardaStation and its ID is of type Long
}