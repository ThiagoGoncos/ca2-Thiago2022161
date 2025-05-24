package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import com.cct.csd.gardastationmanager.repository.GardaStationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Marks this class as a Spring service component
public class GardaStationServiceImpl implements GardaStationService {

    @Autowired // Injects the repository so we can use it here
    private GardaStationRepository gardaStationRepository;

    @Override
    public List<GardaStation> getAllGardaStations() {
        // Returns all stations from the database
        return gardaStationRepository.findAll();
    }

    @Override
    public void saveGardaStation(GardaStation gardaStation) {
        // Saves a new or updated Garda Station
        gardaStationRepository.save(gardaStation);
    }

    @Override
    public GardaStation getGardaStationById(Long id) {
        // Tries to find the station by ID
        Optional<GardaStation> optional = gardaStationRepository.findById(id);
        // If found, return it; if not, return null
        return optional.orElse(null);
    }

    @Override
    public void deleteGardaStationById(Long id) {
        // Deletes the station by its ID
        gardaStationRepository.deleteById(id);
    }
}