package com.svalero.fancollectormobile.model;

import com.svalero.fancollectormobile.api.ColeccionApi;
import com.svalero.fancollectormobile.api.ColeccionApiInterface;
import com.svalero.fancollectormobile.contract.ColeccionActualizarContract;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ColeccionActualizarModel
        implements ColeccionActualizarContract.Model {

    @Override
    public void actualizarColeccion(long id, Coleccion coleccion, OnUpdateListener listener) {
        ColeccionApiInterface api = ColeccionApi.buildInstance();
        api.actualizarColeccion(id, coleccion).enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Coleccion> call, Response<Coleccion> response) {
                if (response.isSuccessful()) listener.onUpdateSuccess();
                else listener.onUpdateError("Error al actualizar");
            }

            @Override
            public void onFailure(Call<Coleccion> call, Throwable t) {
                listener.onUpdateError("No se pudo conectar");
            }
        });
    }
}
