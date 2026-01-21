package com.svalero.fancollectormobile.contract;

import com.svalero.fancollectormobile.model.Item;

public interface ItemCrearContract {

    interface View {
        void onItemCreado();
        void onError(String mensaje);
        void onValidationError(String mensaje);
    }

    interface Presenter {

        void crearItem(long idColeccion,
                       String nombre,
                       String descripcion,
                       String imagenUrl,
                       String tipo,
                       String rareza,
                       int anioLanzamiento);

        void editarItem(long idItem,
                        long idColeccion,
                        String nombre,
                        String descripcion,
                        String imagenUrl,
                        String tipo,
                        String rareza,
                        int anioLanzamiento);
    }

    interface Model {
        interface OnCreateListener {
            void onCreateSuccess();
            void onCreateError(String mensaje);
        }

        void crearItem(Item item, OnCreateListener listener);

        void editarItem(long idItem, Item item, OnCreateListener listener);
    }
}
