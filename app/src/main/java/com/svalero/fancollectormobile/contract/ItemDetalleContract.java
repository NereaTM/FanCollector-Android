package com.svalero.fancollectormobile.contract;

public interface ItemDetalleContract {

    interface View {
        void onItemEliminado();
        void onError(String mensaje);
    }

    interface Presenter {
        void eliminarItem(long idItem);
    }

    interface Model {
        interface OnDeleteListener {
            void onDeleteSuccess();
            void onDeleteError(String mensaje);
        }

        void eliminarItem(long idItem, OnDeleteListener listener);
    }
}
