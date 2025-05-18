package com.cct.csd.gardastationmanager.repository;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GardaStationRepository extends JpaRepository<GardaStation, Long> {
}