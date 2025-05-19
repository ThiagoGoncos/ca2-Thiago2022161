package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import com.cct.csd.gardastationmanager.repository.GardaStationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GardaStationServiceImpl implements GardaStationService {

    @Autowired
    private GardaStationRepository gardaStationRepository;

    @Override
    public List<GardaStation> getAllGardaStations() {
        return gardaStationRepository.findAll();
    }

    @Override
    public void saveGardaStation(GardaStation gardaStation) {
        gardaStationRepository.save(gardaStation);
    }

    @Override
    public GardaStation getGardaStationById(Long id) {
        Optional<GardaStation> optional = gardaStationRepository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public void deleteGardaStationById(Long id) {
        gardaStationRepository.deleteById(id);
    }
}