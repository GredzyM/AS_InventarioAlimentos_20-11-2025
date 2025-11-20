package com.example.inventarioalimentos.network;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String BASE_URL_OPENFOODFACTS = "https://world.openfoodfacts.org/";
    private static final String BASE_URL_REQRES = "https://reqres.in/";
    
    private static Retrofit retrofitOpenFoodFacts;
    private static Retrofit retrofitReqres;

    private ApiClient() {
    }

    private static Retrofit getRetrofitOpenFoodFactsInstance() {
        if (retrofitOpenFoodFacts == null) {
            OkHttpClient client = new OkHttpClient.Builder().build();

            retrofitOpenFoodFacts = new Retrofit.Builder()
                    .baseUrl(BASE_URL_OPENFOODFACTS)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofitOpenFoodFacts;
    }

    private static Retrofit getRetrofitReqresInstance() {
        if (retrofitReqres == null) {
            OkHttpClient client = new OkHttpClient.Builder().build();

            retrofitReqres = new Retrofit.Builder()
                    .baseUrl(BASE_URL_REQRES)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofitReqres;
    }

    public static OpenFoodFactsService getOpenFoodFactsService() {
        return getRetrofitOpenFoodFactsInstance().create(OpenFoodFactsService.class);
    }

    public static ReqresService getReqresService() {
        return getRetrofitReqresInstance().create(ReqresService.class);
    }
}
