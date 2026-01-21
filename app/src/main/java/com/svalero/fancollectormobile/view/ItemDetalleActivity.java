package com.svalero.fancollectormobile.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.contract.ItemDetalleContract;
import com.svalero.fancollectormobile.presenter.ItemDetallePresenter;

public class ItemDetalleActivity extends AppCompatActivity implements ItemDetalleContract.View {

    private long idItem;
    private long idColeccion;

    private ItemDetallePresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_item);

        idItem = getIntent().getLongExtra("id", -1);
        idColeccion = getIntent().getLongExtra("idColeccion", -1);

        String nombre = getIntent().getStringExtra("nombre");
        String descripcion = getIntent().getStringExtra("descripcion");
        String tipo = getIntent().getStringExtra("tipo");
        String rareza = getIntent().getStringExtra("rareza");
        int anio = getIntent().getIntExtra("anio", 0);

        TextView tvNombre = findViewById(R.id.tvNombreItemDetalle);
        TextView tvDescripcion = findViewById(R.id.tvDescripcionItemDetalle);
        TextView tvTipo = findViewById(R.id.tvTipoItemDetalle);
        TextView tvRareza = findViewById(R.id.tvRarezaItemDetalle);
        TextView tvAnio = findViewById(R.id.tvAnioItemDetalle);

        tvNombre.setText(nombre);
        tvDescripcion.setText(descripcion);
        tvTipo.setText(tipo);
        tvRareza.setText(rareza);
        tvAnio.setText(String.valueOf(anio));

        presenter = new ItemDetallePresenter(this);

        Button btnEditar = findViewById(R.id.btnEditarItem);
        Button btnEliminar = findViewById(R.id.btnEliminarItem);

        btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(this, ItemCrearActivity.class);
            intent.putExtra("idItem", idItem);
            intent.putExtra("idColeccion", idColeccion);
            intent.putExtra("nombre", nombre);
            intent.putExtra("descripcion", descripcion);
            intent.putExtra("tipo", tipo);
            intent.putExtra("rareza", rareza);
            intent.putExtra("anio", anio);
            startActivityForResult(intent, 4);
        });

        btnEliminar.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle(getString(R.string.eliminar_item))
                    .setMessage(getString(R.string.confirmar_eliminar_item))
                    .setPositiveButton(getString(R.string.si), (dialog, which) -> {
                        presenter.eliminarItem(idItem);
                    })
                    .setNegativeButton(getString(R.string.no), null)
                    .show();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 4 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }

    @Override
    public void onItemEliminado() {
        Toast.makeText(this, getString(R.string.item_eliminado), Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }

    @Override
    public void onError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }
}
