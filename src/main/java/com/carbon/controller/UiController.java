package com.carbon.controller;

import com.carbon.entity.EnergyUsage;
import com.carbon.repository.EnergyUsageRepo;
import com.carbon.service.EnergyService;
import com.carbon.service.Mlservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class UiController {
    @Autowired
    private EnergyService energyService;

    @Autowired
    private EnergyUsageRepo repo;

    @Autowired
    private Mlservice mlservice;

    @PostMapping("/data/test")
    public String postData1(@ModelAttribute EnergyUsage energyUsage,Model model){

        EnergyUsage energyUsage1 = new EnergyUsage();
        Double predictedCarbon = mlservice.callUrl(energyUsage.getElectricityKwh(),energyUsage.getPetrolLiters(),energyUsage.getWastage());
        Double carbonFootprints =  energyService.calculate(energyUsage.getElectricityKwh(), energyUsage.getPetrolLiters(), energyUsage.getWastage() ,energyUsage.getCarbonFootprints());

        energyUsage1.setElectricityKwh(energyUsage.getElectricityKwh());
        energyUsage1.setPetrolLiters(energyUsage.getPetrolLiters());
        energyUsage1.setWastage(energyUsage.getWastage());
        energyUsage1.setCarbonFootprints(carbonFootprints);
        energyUsage1.setPredictedCarbon(predictedCarbon);
        repo.save(energyUsage1);
        model.addAttribute("energyUsage",energyUsage1);
        return"Calculate";
    }
    @GetMapping("/")
    public String view(Model model) {
        model.addAttribute("energy", new EnergyUsage());
        return "home";
    }
}
