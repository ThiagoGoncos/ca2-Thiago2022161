package com.cct.csd.gardastationmanager.util;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import com.cct.csd.gardastationmanager.repository.GardaStationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Component
public class GardaStationCSVImporter {

    @Autowired
    private GardaStationRepository gardaStationRepository;

    public void importCSVDataIfEmpty() {
        if (gardaStationRepository.count() > 0) {
            System.out.println("ℹ️ Garda Station table already has data. Skipping CSV import.");
            return;
        }

        try {
            ClassPathResource resource = new ClassPathResource("data/garda-station-dublin-final.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8));

            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false; 
                    continue;
                }

                String[] fields = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                if (fields.length >= 7) {
                    GardaStation station = new GardaStation();
                    station.setStationName(fields[0].trim());
                    station.setAddress(fields[1].trim());
                    station.setDistrict(fields[2].trim());
                    station.setCounty(fields[3].trim());
                    station.setPhone(fields[4].trim());
                    station.setLatitude(Double.parseDouble(fields[5].trim()));
                    station.setLongitude(Double.parseDouble(fields[6].trim()));

                    gardaStationRepository.save(station);
                }
            }

            System.out.println("✅ Garda Station data imported from CSV successfully.");
        } catch (Exception e) {
            System.err.println("❌ Failed to import Garda Station data: " + e.getMessage());
        }
    }
}