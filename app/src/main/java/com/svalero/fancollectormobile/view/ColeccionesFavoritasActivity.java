package com.svalero.fancollectormobile.view;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.adapter.ColeccionFavoritaAdapter;
import com.svalero.fancollectormobile.repository.ColeccionFavoritaEntity;
import com.svalero.fancollectormobile.repository.DatabaseClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class ColeccionesFavoritasActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ColeccionFavoritaAdapter adapter;
    private List<ColeccionFavoritaEntity> colecciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_colecciones_favoritas);

        recyclerView = findViewById(R.id.recyclerFavoritas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        colecciones = new ArrayList<>();
        adapter = new ColeccionFavoritaAdapter(this, colecciones);
        recyclerView.setAdapter(adapter);

        cargarFavoritas();
    }

    private void cargarFavoritas() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<ColeccionFavoritaEntity> result =
                    DatabaseClient.getInstance(this)
                            .getDatabase()
                            .coleccionFavoritaDao()
                            .findAll();

            runOnUiThread(() -> {
                colecciones.clear();
                colecciones.addAll(result);
                adapter.notifyDataSetChanged();
            });
        });
    }
}
