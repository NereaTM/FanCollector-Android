package com.svalero.fancollectormobile.presenter;

import com.svalero.fancollectormobile.contract.ItemCrearContract;
import com.svalero.fancollectormobile.model.Item;
import com.svalero.fancollectormobile.model.ItemCrearModel;

public class ItemCrearPresenter implements ItemCrearContract.Presenter,
        ItemCrearContract.Model.OnCreateListener {

    private final ItemCrearContract.View view;
    private final ItemCrearContract.Model model;

    public ItemCrearPresenter(ItemCrearContract.View view) {
        this.view = view;
        this.model = new ItemCrearModel();
    }

    @Override
    public void crearItem(long idColeccion, String nombre, String descripcion,
                          String imagenUrl, String tipo, String rareza, int anioLanzamiento) {

        if (nombre == null || nombre.trim().isEmpty()) {
            view.onValidationError("El nombre es obligatorio");
            return;
        }

        Item item = construirItem(idColeccion, nombre, descripcion,
                imagenUrl, tipo, rareza, anioLanzamiento);

        model.crearItem(item, this);
    }

    @Override
    public void editarItem(long idItem, long idColeccion, String nombre,
                           String descripcion, String imagenUrl,
                           String tipo, String rareza, int anioLanzamiento) {

        if (idItem <= 0) {
            view.onValidationError("Item inválido");
            return;
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            view.onValidationError("El nombre es obligatorio");
            return;
        }

        Item item = construirItem(idColeccion, nombre, descripcion,
                imagenUrl, tipo, rareza, anioLanzamiento);

        model.editarItem(idItem, item, this);
    }

    private Item construirItem(long idColeccion, String nombre, String descripcion,
                               String imagenUrl, String tipo, String rareza, int anio) {

        Item item = new Item();
        item.setIdColeccion(idColeccion);
        item.setNombre(nombre.trim());
        item.setDescripcion(descripcion != null ? descripcion.trim() : "");
        item.setImagenUrl(imagenUrl != null ? imagenUrl.trim() : "");
        item.setTipo(tipo != null ? tipo.trim() : "");
        item.setRareza(rareza != null ? rareza.trim() : "");
        item.setAnioLanzamiento(anio);
        return item;
    }

    @Override
    public void onCreateSuccess() {
        view.onItemCreado();
    }

    @Override
    public void onCreateError(String mensaje) {
        view.onError(mensaje);
    }
}
