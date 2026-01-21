package com.svalero.fancollectormobile.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ColeccionApi {

    public static ColeccionApiInterface buildInstance() {

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://10.0.2.2:8080/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit.create(ColeccionApiInterface.class);
    }
}