package com.svalero.fancollectormobile.contract;

import com.svalero.fancollectormobile.model.Coleccion;
import java.util.List;

public interface ColeccionListarContract {

    interface Model {
        interface OnLoadListener {
            void onLoadSuccess(List<Coleccion> colecciones);
            void onLoadError(String message);
        }
        void loadColecciones(OnLoadListener listener);
    }

    interface View {
        void showColecciones(List<Coleccion> colecciones);
        void showError(String message);
    }

    interface Presenter {
        void loadColecciones();
    }
}
