package com.svalero.fancollectormobile.contract;

import com.svalero.fancollectormobile.model.Coleccion;

public interface ColeccionCrearContract {

    interface View {
        void onColeccionCreada();
        void onError(String mensaje);
    }

    interface Presenter {
        void crearColeccion(String nombre, String descripcion, String categoria, boolean esPublica);
    }

    interface Model {
        interface OnCreateListener {
            void onCreateSuccess();
            void onCreateError(String mensaje);
        }
        void crearColeccion(Coleccion coleccion, OnCreateListener listener);
    }
}
