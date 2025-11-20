package com.example.inventarioalimentos.network;

import com.google.gson.annotations.SerializedName;

public class OpenFoodFactsResponse {
    
    @SerializedName("status")
    private Integer status;
    
    @SerializedName("product")
    private Product product;

    public Integer getStatus() {
        return status;
    }

    public Product getProduct() {
        return product;
    }
}
