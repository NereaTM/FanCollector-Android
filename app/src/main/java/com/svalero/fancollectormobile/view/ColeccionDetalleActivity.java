package com.svalero.fancollectormobile.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.adapter.ItemAdapter;
import com.svalero.fancollectormobile.contract.ColeccionEliminarContract;
import com.svalero.fancollectormobile.contract.ItemListarContract;
import com.svalero.fancollectormobile.model.Item;
import com.svalero.fancollectormobile.presenter.ColeccionEliminarPresenter;
import com.svalero.fancollectormobile.presenter.ItemListarPresenter;
import com.svalero.fancollectormobile.repository.ColeccionFavoritaEntity;
import com.svalero.fancollectormobile.repository.DatabaseClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class ColeccionDetalleActivity extends AppCompatActivity
        implements ColeccionEliminarContract.View,
        ItemListarContract.View {

    private long idColeccion;
    private boolean esFavorita = false;

    private ColeccionEliminarContract.Presenter deletePresenter;

    private RecyclerView recyclerItems;
    private ItemAdapter itemAdapter;
    private List<Item> listaItems;
    private ItemListarPresenter itemPresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_coleccion);

        idColeccion = getIntent().getLongExtra("id", -1);

        TextView tvNombre = findViewById(R.id.tvNombreDetalle);
        TextView tvDescripcion = findViewById(R.id.tvDescripcionDetalle);
        TextView tvCategoria = findViewById(R.id.tvCategoriaDetalle);

        tvNombre.setText(getIntent().getStringExtra("nombre"));
        tvDescripcion.setText(getIntent().getStringExtra("descripcion"));
        tvCategoria.setText(getIntent().getStringExtra("categoria"));

        deletePresenter = new ColeccionEliminarPresenter(this);

        Button btnActualizar = findViewById(R.id.btnActualizarColeccion);
        Button btnEliminar = findViewById(R.id.btnEliminarColeccion);
        Button btnCrearItem = findViewById(R.id.btnCrearItem);

        btnActualizar.setOnClickListener(v -> {
            Intent intent = new Intent(this, ColeccionEditarActivity.class);
            intent.putExtra("id", idColeccion);
            intent.putExtra("nombre", getIntent().getStringExtra("nombre"));
            intent.putExtra("descripcion", getIntent().getStringExtra("descripcion"));
            intent.putExtra("categoria", getIntent().getStringExtra("categoria"));
            intent.putExtra("esPublica", getIntent().getBooleanExtra("esPublica", false));
            startActivityForResult(intent, 1);
        });

        btnEliminar.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Eliminar colección")
                    .setMessage("¿Estás seguro de que quieres eliminar esta colección?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        if (idColeccion != -1) {
                            deletePresenter.eliminarColeccion(idColeccion);
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        btnCrearItem.setOnClickListener(v -> {
            Intent intent = new Intent(this, ItemCrearActivity.class);
            intent.putExtra("idColeccion", idColeccion);
            startActivityForResult(intent, 2);
        });

        recyclerItems = findViewById(R.id.recyclerItems);
        listaItems = new ArrayList<>();
        itemAdapter = new ItemAdapter(listaItems);
        recyclerItems.setLayoutManager(new LinearLayoutManager(this));
        recyclerItems.setAdapter(itemAdapter);

        itemPresenter = new ItemListarPresenter(this);
        itemPresenter.loadItemsByColeccion(idColeccion);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_coleccion_detalle, menu);

        MenuItem itemFavorita = menu.findItem(R.id.action_favorita);

        Executors.newSingleThreadExecutor().execute(() -> {
            ColeccionFavoritaEntity existente =
                    DatabaseClient.getInstance(this)
                            .getDatabase()
                            .coleccionFavoritaDao()
                            .findByColeccionId(idColeccion);

            esFavorita = (existente != null);

            runOnUiThread(() -> {
                if (esFavorita) {
                    itemFavorita.setTitle(getString(R.string.menu_favorita_remove));
                } else {
                    itemFavorita.setTitle(getString(R.string.menu_favorita_add));
                }
            });
        });

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_favorita) {
            toggleColeccionFavorita();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void toggleColeccionFavorita() {
        Executors.newSingleThreadExecutor().execute(() -> {

            ColeccionFavoritaEntity existente =
                    DatabaseClient.getInstance(this)
                            .getDatabase()
                            .coleccionFavoritaDao()
                            .findByColeccionId(idColeccion);

            if (existente != null) {
                DatabaseClient.getInstance(this)
                        .getDatabase()
                        .coleccionFavoritaDao()
                        .deleteByColeccionId(idColeccion);

                esFavorita = false;

                runOnUiThread(() -> {
                    Toast.makeText(this, getString(R.string.menu_favorita_remove), Toast.LENGTH_SHORT).show();
                    invalidateOptionsMenu();
                });
                return;
            }

            ColeccionFavoritaEntity favorita = new ColeccionFavoritaEntity();
            favorita.setColeccionId(idColeccion);
            favorita.setNombre(getIntent().getStringExtra("nombre"));
            favorita.setDescripcion(getIntent().getStringExtra("descripcion"));
            favorita.setCategoria(getIntent().getStringExtra("categoria"));
            favorita.setEsPublica(getIntent().getBooleanExtra("esPublica", false));
            favorita.setFechaGuardado(System.currentTimeMillis());

            DatabaseClient.getInstance(this)
                    .getDatabase()
                    .coleccionFavoritaDao()
                    .insert(favorita);

            esFavorita = true;

            runOnUiThread(() -> {
                Toast.makeText(this, getString(R.string.menu_favorita_add), Toast.LENGTH_SHORT).show();
                invalidateOptionsMenu();
            });
        });
    }

    @Override
    public void onError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showItems(List<Item> items) {
        listaItems.clear();
        listaItems.addAll(items);
        itemAdapter.notifyDataSetChanged();
    }

    @Override
    public void onColeccionEliminada() {
        Toast.makeText(this, "Colección eliminada", Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {
            finish();
            return;
        }

        if (requestCode == 2 && resultCode == RESULT_OK) {
            itemPresenter.loadItemsByColeccion(idColeccion);
            return;
        }

        if (requestCode == 3 && resultCode == RESULT_OK) {
            itemPresenter.loadItemsByColeccion(idColeccion);
        }
    }
}
