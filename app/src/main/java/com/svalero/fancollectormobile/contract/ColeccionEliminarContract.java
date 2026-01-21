package com.svalero.fancollectormobile.contract;

public interface ColeccionEliminarContract {

    interface View {
        void onColeccionEliminada();
        void onError(String mensaje);
    }

    interface Presenter {
        void eliminarColeccion(long id);
    }

    interface Model {
        interface OnDeleteListener {
            void onDeleteSuccess();
            void onDeleteError(String mensaje);
        }
        void eliminarColeccion(long id, OnDeleteListener listener);
    }
}
