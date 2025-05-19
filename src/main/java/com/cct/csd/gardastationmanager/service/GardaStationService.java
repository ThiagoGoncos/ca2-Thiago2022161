package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import java.util.List;

public interface GardaStationService {
    List<GardaStation> getAllGardaStations();
    void saveGardaStation(GardaStation gardaStation);
    GardaStation getGardaStationById(Long id);
    void deleteGardaStationById(Long id);
}