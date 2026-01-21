package com.svalero.fancollectormobile.model;

import com.svalero.fancollectormobile.api.ItemApi;
import com.svalero.fancollectormobile.api.ItemApiInterface;
import com.svalero.fancollectormobile.contract.ItemCrearContract;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ItemCrearModel implements ItemCrearContract.Model {

    @Override
    public void crearItem(Item item, OnCreateListener listener) {
        ItemApiInterface api = ItemApi.buildInstance();
        Call<Item> call = api.crearItem(item);

        call.enqueue(new Callback<Item>() {
            @Override
            public void onResponse(Call<Item> call, Response<Item> response) {
                if (response.isSuccessful()) {
                    listener.onCreateSuccess();
                } else {
                    listener.onCreateError("Error al crear item (HTTP " + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<Item> call, Throwable t) {
                listener.onCreateError("No se ha podido conectar con el servidor");
            }
        });
    }

    @Override
    public void editarItem(long idItem, Item item, OnCreateListener listener) {
        ItemApiInterface api = ItemApi.buildInstance();
        Call<Item> call = api.updateItem(idItem, item);

        call.enqueue(new Callback<Item>() {
            @Override
            public void onResponse(Call<Item> call, Response<Item> response) {
                if (response.isSuccessful()) {
                    listener.onCreateSuccess();
                } else {
                    listener.onCreateError("Error al actualizar item (HTTP " + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<Item> call, Throwable t) {
                listener.onCreateError("No se ha podido conectar con el servidor");
            }
        });
    }
}
