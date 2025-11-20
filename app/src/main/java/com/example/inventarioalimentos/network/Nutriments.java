package com.example.inventarioalimentos.network;

import com.google.gson.annotations.SerializedName;

public class Nutriments {
    
    @SerializedName("energy-kcal_100g")
    private Double energyKcal;
    
    @SerializedName("fat_100g")
    private Double fat;
    
    @SerializedName("carbohydrates_100g")
    private Double carbohydrates;
    
    @SerializedName("proteins_100g")
    private Double proteins;
    
    @SerializedName("sugars_100g")
    private Double sugars;

    public Double getEnergyKcal() {
        return energyKcal;
    }

    public Double getFat() {
        return fat;
    }

    public Double getCarbohydrates() {
        return carbohydrates;
    }

    public Double getProteins() {
        return proteins;
    }

    public Double getSugars() {
        return sugars;
    }
}
