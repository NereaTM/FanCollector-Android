package com.svalero.fancollectormobile.presenter;

import com.svalero.fancollectormobile.contract.ColeccionCrearContract;
import com.svalero.fancollectormobile.model.Coleccion;
import com.svalero.fancollectormobile.model.ColeccionCrearModel;

public class ColeccionCrearPresenter
        implements ColeccionCrearContract.Presenter {

    private ColeccionCrearContract.View view;
    private ColeccionCrearContract.Model model;

    public ColeccionCrearPresenter(ColeccionCrearContract.View view) {
        this.view = view;
        this.model = new ColeccionCrearModel();
    }

    @Override
    public void crearColeccion(String nombre, String descripcion, String categoria, boolean esPublica) {

        if (nombre.isEmpty()) {
            view.onError("El nombre es obligatorio");
            return;
        }

        Coleccion coleccion = new Coleccion();
        coleccion.setIdCreador(1);
        coleccion.setNombre(nombre);
        coleccion.setDescripcion(descripcion);
        coleccion.setCategoria(categoria);
        coleccion.setEsPublica(esPublica);
        coleccion.setUsableComoPlantilla(false);

        model.crearColeccion(coleccion, new ColeccionCrearContract.Model.OnCreateListener() {
            @Override
            public void onCreateSuccess() {
                view.onColeccionCreada();
            }

            @Override
            public void onCreateError(String mensaje) {
                view.onError(mensaje);
            }
        });
    }
}
