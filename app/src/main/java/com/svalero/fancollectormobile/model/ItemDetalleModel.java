package com.svalero.fancollectormobile.model;

import com.svalero.fancollectormobile.api.ItemApi;
import com.svalero.fancollectormobile.api.ItemApiInterface;
import com.svalero.fancollectormobile.contract.ItemDetalleContract;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ItemDetalleModel implements ItemDetalleContract.Model {

    @Override
    public void eliminarItem(long idItem, OnDeleteListener listener) {

        ItemApiInterface api = ItemApi.buildInstance();
        Call<Void> call = api.deleteItem(idItem);

        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    listener.onDeleteSuccess();
                } else {
                    listener.onDeleteError("No se pudo eliminar el item");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                listener.onDeleteError("Error de conexión");
            }
        });
    }
}
