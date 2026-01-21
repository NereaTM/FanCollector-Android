package com.svalero.fancollectormobile.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.contract.ColeccionCrearContract;
import com.svalero.fancollectormobile.presenter.ColeccionCrearPresenter;

public class ColeccionCrearActivity extends AppCompatActivity
        implements ColeccionCrearContract.View {

    private EditText etNombre, etDescripcion, etCategoria;
    private CheckBox cbPublica;
    private Button btnGuardar;

    private ColeccionCrearContract.Presenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_coleccion);

        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        etCategoria = findViewById(R.id.etCategoria);
        cbPublica = findViewById(R.id.cbPublica);
        btnGuardar = findViewById(R.id.btnGuardar);

        presenter = new ColeccionCrearPresenter(this);

        btnGuardar.setOnClickListener(v -> {
            presenter.crearColeccion(
                    etNombre.getText().toString(),
                    etDescripcion.getText().toString(),
                    etCategoria.getText().toString(),
                    cbPublica.isChecked()
            );
        });
    }

    @Override
    public void onColeccionCreada() {
        Toast.makeText(this, "Colección creada correctamente", Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void onError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }
}
