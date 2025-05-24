package com.cct.csd.gardastationmanager.controller;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import com.cct.csd.gardastationmanager.service.GardaStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller // This class handles web requests for Garda Stations
public class GardaStationController {

    @Autowired
    private GardaStationService gardaStationService; // Injects the service to interact with database

    // Shows the list of all Garda Stations
    @GetMapping("/garda-stations")
    public String viewGardaStationsList(Model model) {
        List<GardaStation> stations = gardaStationService.getAllGardaStations();
        model.addAttribute("gardaStations", stations); // Sends the list to the HTML page
        return "garda_stations/list_stations"; // Loads list_stations.html
    }

    // Shows the form to add a new Garda Station
    @GetMapping("/garda-stations/new")
    public String showAddForm(Model model) {
        model.addAttribute("gardaStation", new GardaStation()); // Sends an empty object to the form
        return "garda_stations/add_station"; // Loads add_station.html
    }

    // Saves the new or edited Garda Station
    @PostMapping("/save-station")
    public String saveGardaStation(@Valid @ModelAttribute("gardaStation") GardaStation gardaStation,
                                   BindingResult result) {
        if (result.hasErrors()) {
            return "garda_stations/add_station"; // If form has errors, show form again
        }
        gardaStationService.saveGardaStation(gardaStation); // Save the station in DB
        return "redirect:/garda-stations"; // Go back to list after saving
    }

    // Shows the form to edit an existing Garda Station
    @GetMapping("/edit-station/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        GardaStation station = gardaStationService.getGardaStationById(id);
        if (station == null) {
            return "redirect:/garda-stations"; // If station not found, go back to list
        }
        model.addAttribute("gardaStation", station); // Send the station to the form
        return "garda_stations/add_station"; // Uses same form as add
    }

    // Deletes a Garda Station by ID
    @GetMapping("/delete-station/{id}")
    public String deleteGardaStation(@PathVariable("id") Long id) {
        gardaStationService.deleteGardaStationById(id); // Delete from DB
        return "redirect:/garda-stations"; // Go back to list
    }
}