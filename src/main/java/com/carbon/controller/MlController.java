package com.carbon.controller;

import com.carbon.service.Mlservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MlController {
    @Autowired
    Mlservice mlservice;
    @GetMapping("/carbon")
    public void getcarbon(@RequestParam Double electricity , @RequestParam Double petrol ,@RequestParam Double wastage) {
        mlservice.callUrl(electricity,petrol,wastage);
    }
}
