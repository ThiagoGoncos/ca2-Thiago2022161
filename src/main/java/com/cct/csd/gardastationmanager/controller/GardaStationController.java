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

@Controller
public class GardaStationController {

    @Autowired
    private GardaStationService gardaStationService;

    @GetMapping("/garda-stations")
    public String viewGardaStationsList(Model model) {
        List<GardaStation> stations = gardaStationService.getAllGardaStations();
        model.addAttribute("gardaStations", stations);
        return "garda_stations/list_stations";
    }

    @GetMapping("/garda-stations/new")
    public String showAddForm(Model model) {
        model.addAttribute("gardaStation", new GardaStation());
        return "garda_stations/add_station";
    }

    @PostMapping("/save-station")
    public String saveGardaStation(@Valid @ModelAttribute("gardaStation") GardaStation gardaStation,
                                   BindingResult result) {
        if (result.hasErrors()) {
            return "garda_stations/add_station";
        }
        gardaStationService.saveGardaStation(gardaStation);
        return "redirect:/garda-stations";
    }

    @GetMapping("/edit-station/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        GardaStation station = gardaStationService.getGardaStationById(id);
        if (station == null) {
            return "redirect:/garda-stations";
        }
        model.addAttribute("gardaStation", station);
        return "garda_stations/add_station";
    }

    @GetMapping("/delete-station/{id}")
    public String deleteGardaStation(@PathVariable("id") Long id) {
        gardaStationService.deleteGardaStationById(id);
        return "redirect:/garda-stations";
    }
}