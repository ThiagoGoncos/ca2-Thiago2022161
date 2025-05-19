package com.cct.csd.gardastationmanager.controller;

import com.cct.csd.gardastationmanager.entity.GardaStation;
import com.cct.csd.gardastationmanager.service.GardaStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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
}