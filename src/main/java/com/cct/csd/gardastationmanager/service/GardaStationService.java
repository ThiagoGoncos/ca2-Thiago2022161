package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import java.util.List;

// Interface that defines the contract for GardaStation-related operations
public interface GardaStationService {

    // Get a list of all Garda Stations
    List<GardaStation> getAllGardaStations();

    // Save a new Garda Station or update an existing one
    void saveGardaStation(GardaStation gardaStation);

    // Find a specific Garda Station by its ID
    GardaStation getGardaStationById(Long id);

    // Delete a Garda Station using its ID
    void deleteGardaStationById(Long id);
}