package com.svalero.fancollectormobile.contract;

import com.svalero.fancollectormobile.model.Coleccion;

public interface ColeccionActualizarContract {

    interface View {
        void onColeccionActualizada();
        void onError(String mensaje);
    }

    interface Presenter {
        void actualizarColeccion(long id, Coleccion coleccion);
    }

    interface Model {
        interface OnUpdateListener {
            void onUpdateSuccess();
            void onUpdateError(String mensaje);
        }
        void actualizarColeccion(long id, Coleccion coleccion, OnUpdateListener listener);
    }
}
