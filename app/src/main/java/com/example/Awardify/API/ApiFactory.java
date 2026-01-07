package com.example.Awardify.API;

import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiFactory {
    private static final String BASE_URL="https://api.poiskkino.dev/v1.4/person/";
    private static final Retrofit retrofit = new Retrofit.Builder().baseUrl(BASE_URL)
            .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
            .addConverterFactory(GsonConverterFactory.create()).build();
    public static final ApiService ApiMovie = retrofit.create(ApiService.class);

}
