package com.svalero.fancollectormobile.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.contract.ColeccionActualizarContract;
import com.svalero.fancollectormobile.model.Coleccion;
import com.svalero.fancollectormobile.presenter.ColeccionActualizarPresenter;

public class ColeccionEditarActivity extends AppCompatActivity
        implements ColeccionActualizarContract.View {

    private long idColeccion;
    private ColeccionActualizarContract.Presenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_coleccion);

        EditText etNombre = findViewById(R.id.etNombre);
        EditText etDescripcion = findViewById(R.id.etDescripcion);
        EditText etCategoria = findViewById(R.id.etCategoria);
        CheckBox cbPublica = findViewById(R.id.cbPublica);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        idColeccion = getIntent().getLongExtra("id", -1);

        etNombre.setText(getIntent().getStringExtra("nombre"));
        etDescripcion.setText(getIntent().getStringExtra("descripcion"));
        etCategoria.setText(getIntent().getStringExtra("categoria"));
        cbPublica.setChecked(getIntent().getBooleanExtra("esPublica", false));

        presenter = new ColeccionActualizarPresenter(this);

        btnGuardar.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle(getString(R.string.confirmar_edicion))
                    .setMessage(getString(R.string.confirmar_cambios))
                    .setPositiveButton(getString(R.string.si), (dialog, which) -> {
                        Coleccion coleccion = new Coleccion();
                        coleccion.setNombre(etNombre.getText().toString());
                        coleccion.setDescripcion(etDescripcion.getText().toString());
                        coleccion.setCategoria(etCategoria.getText().toString());
                        coleccion.setEsPublica(cbPublica.isChecked());
                        coleccion.setUsableComoPlantilla(false);
                        presenter.actualizarColeccion(idColeccion, coleccion);
                    })
                    .setNegativeButton(getString(R.string.no), null)
                    .show();
        });
    }

    @Override
    public void onColeccionActualizada() {
        Toast.makeText(this, getString(R.string.coleccion_actualizada), Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }

    @Override
    public void onError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }
}
