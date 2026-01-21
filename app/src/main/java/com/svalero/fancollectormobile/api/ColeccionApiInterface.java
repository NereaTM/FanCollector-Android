package com.svalero.fancollectormobile.api;

import com.svalero.fancollectormobile.model.Coleccion;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ColeccionApiInterface {

    @GET("colecciones")
    Call<List<Coleccion>> getColecciones();

    @POST("colecciones")
    Call<Coleccion> crearColeccion(@Body Coleccion coleccion);

    @DELETE("colecciones/{id}")
    Call<Void> eliminarColeccion(@Path("id") long id);

    @PUT("colecciones/{id}")
    Call<Coleccion> actualizarColeccion(@Path("id") long id, @Body Coleccion coleccion);
}
