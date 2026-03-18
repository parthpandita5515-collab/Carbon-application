package com.carbon.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Mlservice {
    @Value("${ml.url}")
    private String url;
    private final RestTemplate restTemplate = new RestTemplate();
    public Double callUrl(Double electricity, Double petrolLiter , Double wastage){
 return restTemplate.getForObject(url+"?electricity="+electricity + "&petrol="+petrolLiter +"&wastage="+wastage,Double.class);
    }
}
