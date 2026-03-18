package com.carbon.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class EnergyUsage {
    private Double electricityKwh;
    private Double petrolLiters;
    private Double wastage;
    private Double carbonFootprints;
    private Double predictedCarbon;
    private Double suggestedElectricity;
    private Double suggestedPetrol;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
}
