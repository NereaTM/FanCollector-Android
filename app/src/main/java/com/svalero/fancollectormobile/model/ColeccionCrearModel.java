package com.svalero.fancollectormobile.model;

import com.svalero.fancollectormobile.api.ColeccionApi;
import com.svalero.fancollectormobile.api.ColeccionApiInterface;
import com.svalero.fancollectormobile.contract.ColeccionCrearContract;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ColeccionCrearModel implements ColeccionCrearContract.Model {

    @Override
    public void crearColeccion(Coleccion coleccion, OnCreateListener listener) {

        ColeccionApiInterface api = ColeccionApi.buildInstance();
        Call<Coleccion> call = api.crearColeccion(coleccion);

        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Coleccion> call, Response<Coleccion> response) {
                if (response.code() == 200 || response.code() == 201) {
                    listener.onCreateSuccess();
                } else {
                    listener.onCreateError("Error al crear la colección");
                }
            }

            @Override
            public void onFailure(Call<Coleccion> call, Throwable t) {
                listener.onCreateError("No se ha podido conectar con el servidor");
            }
        });
    }
}
