package com.example.inventarioalimentos.network;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ReqresService {
    
    @POST("api/users")
    Call<ReqresResponse> createUser(@Body ReqresRequest request);
}
