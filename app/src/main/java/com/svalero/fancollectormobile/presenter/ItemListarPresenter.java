package com.svalero.fancollectormobile.presenter;

import com.svalero.fancollectormobile.contract.ItemListarContract;
import com.svalero.fancollectormobile.model.Item;
import com.svalero.fancollectormobile.model.ItemListarModel;

import java.util.List;

public class ItemListarPresenter implements
        ItemListarContract.Presenter,
        ItemListarContract.Model.OnLoadListener {

    private ItemListarContract.View view;
    private ItemListarContract.Model model;

    public ItemListarPresenter(ItemListarContract.View view) {
        this.view = view;
        this.model = new ItemListarModel();
    }

    @Override
    public void loadItemsByColeccion(long idColeccion) {
        model.loadItemsByColeccion(idColeccion, this);
    }

    @Override
    public void onLoadSuccess(List<Item> items) {
        view.showItems(items);
    }

    @Override
    public void onLoadError(String message) {
        view.showError(message);
    }
}
