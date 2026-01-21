package com.svalero.fancollectormobile.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.adapter.ColeccionAdapter;
import com.svalero.fancollectormobile.contract.ColeccionListarContract;
import com.svalero.fancollectormobile.model.Coleccion;
import com.svalero.fancollectormobile.presenter.ColeccionListarPresenter;
import com.svalero.fancollectormobile.util.MenuUtils;

import java.util.ArrayList;
import java.util.List;

public class ColeccionActivity extends AppCompatActivity
        implements ColeccionListarContract.View {

    private List<Coleccion> lista;
    private ColeccionAdapter adapter;
    private ColeccionListarPresenter presenter;

    private Button btnCrearColeccion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coleccion);

        btnCrearColeccion = findViewById(R.id.btnCrearColeccion);
        btnCrearColeccion.setOnClickListener(v -> {
            Intent intent = new Intent(ColeccionActivity.this, ColeccionCrearActivity.class);
            startActivity(intent);
        });

        lista = new ArrayList<>();
        adapter = new ColeccionAdapter(lista);

        RecyclerView recyclerView = findViewById(R.id.recyclerColecciones);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        presenter = new ColeccionListarPresenter(this);
        presenter.loadColecciones();
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadColecciones();
    }

    @Override
    public void showColecciones(List<Coleccion> colecciones) {
        lista.clear();
        lista.addAll(colecciones);
        adapter.notifyDataSetChanged();
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        return MenuUtils.onCreateOptionsMenu(this, menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menu_favoritas) {
            Intent intent = new Intent(this, ColeccionesFavoritasActivity.class);
            startActivity(intent);
            return true;
        }

        if (MenuUtils.onOptionsItemSelected(this, item)) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
