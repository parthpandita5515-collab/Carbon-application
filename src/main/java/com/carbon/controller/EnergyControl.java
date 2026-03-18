package com.carbon.controller;

import com.carbon.entity.EnergyUsage;
import com.carbon.repository.EnergyUsageRepo;
import com.carbon.service.EnergyService;
import com.carbon.service.Mlservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class EnergyControl {
    @Autowired
    private EnergyService energyService;

    @Autowired
    private EnergyUsageRepo repo;

    @Autowired
    Mlservice mlservice;

    @PostMapping("/data")
    public void postData(@RequestBody EnergyUsage energyUsage){

        EnergyUsage energyUsage1 = new EnergyUsage();
        Double predictedCarbon = mlservice.callUrl(energyUsage.getElectricityKwh(),energyUsage.getPetrolLiters(),energyUsage.getWastage());
        Double carbonFootprints =  energyService.calculate(energyUsage.getElectricityKwh(), energyUsage.getPetrolLiters(), energyUsage.getWastage() ,energyUsage.getCarbonFootprints());

      energyUsage1.setElectricityKwh(energyUsage.getElectricityKwh());
      energyUsage1.setPetrolLiters(energyUsage.getPetrolLiters());
      energyUsage1.setWastage(energyUsage.getWastage());
      energyUsage1.setCarbonFootprints(carbonFootprints);
      energyUsage1.setPredictedCarbon(predictedCarbon);
        repo.save(energyUsage1);
    }
}
