package com.svalero.fancollectormobile.presenter;

import com.svalero.fancollectormobile.contract.ColeccionListarContract;
import com.svalero.fancollectormobile.model.Coleccion;
import com.svalero.fancollectormobile.model.ColeccionListarModel;

import java.util.List;

public class ColeccionListarPresenter implements
        ColeccionListarContract.Presenter,
        ColeccionListarContract.Model.OnLoadListener {

    private ColeccionListarContract.View view;
    private ColeccionListarContract.Model model;

    public ColeccionListarPresenter(ColeccionListarContract.View view) {
        this.view = view;
        this.model = new ColeccionListarModel();
    }

    @Override
    public void loadColecciones() {
        model.loadColecciones(this);
    }

    @Override
    public void onLoadSuccess(List<Coleccion> colecciones) {
        view.showColecciones(colecciones);
    }

    @Override
    public void onLoadError(String message) {
        view.showError(message);
    }
}
