package com.svalero.fancollectormobile.model;

import com.svalero.fancollectormobile.api.ColeccionApi;
import com.svalero.fancollectormobile.api.ColeccionApiInterface;
import com.svalero.fancollectormobile.contract.ColeccionListarContract;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ColeccionListarModel implements ColeccionListarContract.Model {

    @Override
    public void loadColecciones(OnLoadListener listener) {

        ColeccionApiInterface coleccionApi = ColeccionApi.buildInstance();
        Call<List<Coleccion>> call = coleccionApi.getColecciones();

        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<List<Coleccion>> call, Response<List<Coleccion>> response) {
                if (response.code() == 200) {
                    List<Coleccion> colecciones = response.body();
                    listener.onLoadSuccess(colecciones);
                } else if (response.code() == 500) {
                    listener.onLoadError("Error interno del servidor");
                }
            }

            @Override
            public void onFailure(Call<List<Coleccion>> call, Throwable t) {
                listener.onLoadError("No se ha podido conectar con el servidor");
            }
        });
    }
}
