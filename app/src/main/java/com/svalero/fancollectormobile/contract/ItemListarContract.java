package com.svalero.fancollectormobile.contract;

import com.svalero.fancollectormobile.model.Item;
import java.util.List;

public interface ItemListarContract {

    interface Model {
        interface OnLoadListener {
            void onLoadSuccess(List<Item> items);
            void onLoadError(String message);
        }
        void loadItemsByColeccion(long idColeccion, OnLoadListener listener);
    }

    interface View {
        void showItems(List<Item> items);
        void showError(String message);
    }

    interface Presenter {
        void loadItemsByColeccion(long idColeccion);
    }
}
