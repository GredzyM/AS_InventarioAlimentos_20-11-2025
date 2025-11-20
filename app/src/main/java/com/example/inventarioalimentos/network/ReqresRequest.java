package com.example.inventarioalimentos.network;

import com.google.gson.annotations.SerializedName;

public class ReqresRequest {
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("job")
    private String job;

    public ReqresRequest(String name, String job) {
        this.name = name;
        this.job = job;
    }

    public String getName() {
        return name;
    }

    public String getJob() {
        return job;
    }
}
