package com.svalero.fancollectormobile.api;

import com.svalero.fancollectormobile.model.Item;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ItemApiInterface {

    @GET("items")
    Call<List<Item>> getItemsByColeccion(@Query("idColeccion") long idColeccion);

    @POST("items")
    Call<Item> crearItem(@Body Item item);

    @PUT("items/{id}")
    Call<Item> updateItem(@Path("id") long id, @Body Item item);

    @DELETE("items/{id}")
    Call<Void> deleteItem(@Path("id") long id);
}
