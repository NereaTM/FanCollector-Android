package com.svalero.fancollectormobile.model;

import com.svalero.fancollectormobile.api.ColeccionApi;
import com.svalero.fancollectormobile.api.ColeccionApiInterface;
import com.svalero.fancollectormobile.contract.ColeccionEliminarContract;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ColeccionEliminarModel
        implements ColeccionEliminarContract.Model {

    @Override
    public void eliminarColeccion(long id, OnDeleteListener listener) {

        ColeccionApiInterface api = ColeccionApi.buildInstance();
        Call<Void> call = api.eliminarColeccion(id);

        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    listener.onDeleteSuccess();
                } else {
                    listener.onDeleteError("Error al borrar");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                listener.onDeleteError("No se pudo conectar");
            }
        });
    }
}
