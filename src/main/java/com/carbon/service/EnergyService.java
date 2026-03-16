package com.carbon.service;

import org.springframework.stereotype.Service;

@Service
public class EnergyService {
    public Double calculate(Double electricity,Double petrol, Double wastage ,Double carbon){

        Double current= electricity*.92;
        Double petro=petrol*.52;
        Double wast=wastage*.10;
        return  carbon = current+petro+wast;
    }
}
