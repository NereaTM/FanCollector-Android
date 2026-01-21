package com.svalero.fancollectormobile.model;

import com.svalero.fancollectormobile.api.ItemApi;
import com.svalero.fancollectormobile.api.ItemApiInterface;
import com.svalero.fancollectormobile.contract.ItemListarContract;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ItemListarModel implements ItemListarContract.Model {

    @Override
    public void loadItemsByColeccion(long idColeccion, OnLoadListener listener) {

        ItemApiInterface api = ItemApi.buildInstance();
        Call<List<Item>> call = api.getItemsByColeccion(idColeccion);

        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<List<Item>> call, Response<List<Item>> response) {
                if (response.isSuccessful()) {
                    listener.onLoadSuccess(response.body());
                } else {
                    listener.onLoadError("Error al cargar items");
                }
            }

            @Override
            public void onFailure(Call<List<Item>> call, Throwable t) {
                listener.onLoadError("No se pudo conectar con el servidor");
            }
        });
    }
}
