package com.cct.csd.gardastationmanager.util;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import com.cct.csd.gardastationmanager.repository.GardaStationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Component // this tells Spring to treat this class as a bean (component)
public class GardaStationCSVImporter {

    @Autowired
    private GardaStationRepository gardaStationRepository; // to save data into DB

    public void importCSVDataIfEmpty() {
        // check if table already has data, if yes, skip import
        if (gardaStationRepository.count() > 0) {
            System.out.println("ℹ️ Garda Station table already has data. Skipping CSV import.");
            return;
        }

        try {
            // load CSV file from resources/data folder
            ClassPathResource resource = new ClassPathResource("data/garda-station-dublin-final.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8));

            String line;
            boolean firstLine = true; // to skip header

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false; // skip the first row (column headers)
                    continue;
                }

                // split CSV line by commas, even if values are in quotes
                String[] fields = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                // make sure we have all 7 required columns
                if (fields.length >= 7) {
                    GardaStation station = new GardaStation();
                    station.setStationName(fields[0].trim());
                    station.setAddress(fields[1].trim());
                    station.setDistrict(fields[2].trim());
                    station.setCounty(fields[3].trim());
                    station.setPhone(fields[4].trim());
                    station.setLatitude(Double.parseDouble(fields[5].trim())); // convert to double
                    station.setLongitude(Double.parseDouble(fields[6].trim()));

                    gardaStationRepository.save(station); // save to DB
                }
            }

            System.out.println("✅ Garda Station data imported from CSV successfully.");
        } catch (Exception e) {
            // if anything goes wrong, print the error
            System.err.println("❌ Failed to import Garda Station data: " + e.getMessage());
        }
    }
}