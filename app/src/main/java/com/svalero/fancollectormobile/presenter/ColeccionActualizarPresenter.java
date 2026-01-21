package com.svalero.fancollectormobile.presenter;

import com.svalero.fancollectormobile.contract.ColeccionActualizarContract;
import com.svalero.fancollectormobile.model.Coleccion;
import com.svalero.fancollectormobile.model.ColeccionActualizarModel;

public class ColeccionActualizarPresenter
        implements ColeccionActualizarContract.Presenter {

    private ColeccionActualizarContract.View view;
    private ColeccionActualizarContract.Model model;

    public ColeccionActualizarPresenter(ColeccionActualizarContract.View view) {
        this.view = view;
        this.model = new ColeccionActualizarModel();
    }

    @Override
    public void actualizarColeccion(long id, Coleccion coleccion) {
        model.actualizarColeccion(id, coleccion,
                new ColeccionActualizarContract.Model.OnUpdateListener() {
                    @Override
                    public void onUpdateSuccess() {
                        view.onColeccionActualizada();
                    }

                    @Override
                    public void onUpdateError(String mensaje) {
                        view.onError(mensaje);
                    }
                });
    }
}
