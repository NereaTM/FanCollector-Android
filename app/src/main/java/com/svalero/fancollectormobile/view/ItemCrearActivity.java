package com.svalero.fancollectormobile.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.contract.ItemCrearContract;
import com.svalero.fancollectormobile.presenter.ItemCrearPresenter;

public class ItemCrearActivity extends AppCompatActivity implements ItemCrearContract.View {

    private long idColeccion;
    private long idItem;
    private boolean modoEditar;

    private ItemCrearContract.Presenter presenter;

    private EditText etNombre, etDescripcion, etImagenUrl, etAnio;
    private Spinner spTipo, spRareza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_item);

        idColeccion = getIntent().getLongExtra("idColeccion", -1);
        idItem = getIntent().getLongExtra("idItem", -1);
        modoEditar = idItem != -1;

        presenter = new ItemCrearPresenter(this);

        etNombre = findViewById(R.id.etNombreItem);
        etDescripcion = findViewById(R.id.etDescripcionItem);
        etImagenUrl = findViewById(R.id.etImagenUrlItem);
        etAnio = findViewById(R.id.etAnioItem);

        spTipo = findViewById(R.id.spTipoItem);
        spRareza = findViewById(R.id.spRarezaItem);

        ArrayAdapter<CharSequence> adapterTipo =
                ArrayAdapter.createFromResource(this, R.array.tipos_item, android.R.layout.simple_spinner_item);
        adapterTipo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTipo.setAdapter(adapterTipo);

        ArrayAdapter<CharSequence> adapterRareza =
                ArrayAdapter.createFromResource(this, R.array.rareza_item, android.R.layout.simple_spinner_item);
        adapterRareza.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spRareza.setAdapter(adapterRareza);

        if (modoEditar) {
            setTitle(getString(R.string.editar_item));
            etNombre.setText(getIntent().getStringExtra("nombre"));
            etDescripcion.setText(getIntent().getStringExtra("descripcion"));
            etImagenUrl.setText(getIntent().getStringExtra("imagenUrl"));
            etAnio.setText(String.valueOf(getIntent().getIntExtra("anio", 0)));
            spTipo.setSelection(adapterTipo.getPosition(getIntent().getStringExtra("tipo")));
            spRareza.setSelection(adapterRareza.getPosition(getIntent().getStringExtra("rareza")));
        }

        Button btnGuardar = findViewById(R.id.btnGuardarItem);
        btnGuardar.setOnClickListener(v -> {

            final int anio = etAnio.getText().toString().trim().isEmpty()
                    ? 0
                    : Integer.parseInt(etAnio.getText().toString().trim());

            final String tipo = spTipo.getSelectedItem().toString();
            final String rareza = spRareza.getSelectedItem().toString();

            if (modoEditar) {
                new AlertDialog.Builder(this)
                        .setTitle(getString(R.string.confirmar_edicion))
                        .setMessage(getString(R.string.confirmar_cambios))
                        .setPositiveButton(getString(R.string.si), (dialog, which) -> {
                            presenter.editarItem(
                                    idItem,
                                    idColeccion,
                                    etNombre.getText().toString(),
                                    etDescripcion.getText().toString(),
                                    etImagenUrl.getText().toString(),
                                    tipo,
                                    rareza,
                                    anio
                            );
                        })
                        .setNegativeButton(getString(R.string.no), null)
                        .show();
            } else {
                presenter.crearItem(
                        idColeccion,
                        etNombre.getText().toString(),
                        etDescripcion.getText().toString(),
                        etImagenUrl.getText().toString(),
                        tipo,
                        rareza,
                        anio
                );
            }
        });
    }

    @Override
    public void onItemCreado() {
        Toast.makeText(
                this,
                getString(modoEditar ? R.string.item_actualizado : R.string.item_creado),
                Toast.LENGTH_SHORT
        ).show();
        setResult(RESULT_OK, new Intent());
        finish();
    }

    @Override
    public void onError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onValidationError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }
}
