package com.svalero.fancollectormobile.presenter;

import com.svalero.fancollectormobile.contract.ItemDetalleContract;
import com.svalero.fancollectormobile.model.ItemDetalleModel;

public class ItemDetallePresenter implements
        ItemDetalleContract.Presenter,
        ItemDetalleContract.Model.OnDeleteListener {

    private ItemDetalleContract.View view;
    private ItemDetalleContract.Model model;

    public ItemDetallePresenter(ItemDetalleContract.View view) {
        this.view = view;
        this.model = new ItemDetalleModel();
    }

    @Override
    public void eliminarItem(long idItem) {
        model.eliminarItem(idItem, this);
    }

    @Override
    public void onDeleteSuccess() {
        view.onItemEliminado();
    }

    @Override
    public void onDeleteError(String mensaje) {
        view.onError(mensaje);
    }
}
