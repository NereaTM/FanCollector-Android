package com.svalero.fancollectormobile.presenter;

import com.svalero.fancollectormobile.contract.ColeccionEliminarContract;
import com.svalero.fancollectormobile.model.ColeccionEliminarModel;

public class ColeccionEliminarPresenter
        implements ColeccionEliminarContract.Presenter {

    private ColeccionEliminarContract.View view;
    private ColeccionEliminarContract.Model model;

    public ColeccionEliminarPresenter(ColeccionEliminarContract.View view) {
        this.view = view;
        this.model = new ColeccionEliminarModel();
    }

    @Override
    public void eliminarColeccion(long id) {
        model.eliminarColeccion(id,
                new ColeccionEliminarContract.Model.OnDeleteListener() {
                    @Override
                    public void onDeleteSuccess() {
                        view.onColeccionEliminada();
                    }

                    @Override
                    public void onDeleteError(String mensaje) {
                        view.onError(mensaje);
                    }
                });
    }
}
