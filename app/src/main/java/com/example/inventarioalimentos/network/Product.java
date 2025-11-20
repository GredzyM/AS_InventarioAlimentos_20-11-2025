package com.example.inventarioalimentos.network;

import com.google.gson.annotations.SerializedName;

public class Product {
    
    @SerializedName("product_name")
    private String productName;
    
    @SerializedName("ingredients_text")
    private String ingredientsText;
    
    @SerializedName("image_url")
    private String imageUrl;
    
    @SerializedName("nutriments")
    private Nutriments nutriments;
    
    @SerializedName("brands")
    private String brands;
    
    @SerializedName("nova_group")
    private Integer novaGroup;
    
    @SerializedName("code")
    private String code;

    public String getProductName() {
        return productName;
    }

    public String getIngredientsText() {
        return ingredientsText;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Nutriments getNutriments() {
        return nutriments;
    }

    public String getBrands() {
        return brands;
    }

    public Integer getNovaGroup() {
        return novaGroup;
    }

    public String getCode() {
        return code;
    }
}
