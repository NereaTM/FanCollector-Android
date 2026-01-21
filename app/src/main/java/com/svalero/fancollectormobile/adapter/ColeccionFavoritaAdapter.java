package com.svalero.fancollectormobile.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.EditText;
import android.widget.TextView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.repository.ColeccionFavoritaEntity;
import com.svalero.fancollectormobile.repository.DatabaseClient;

import java.util.List;
import java.util.concurrent.Executors;

public class ColeccionFavoritaAdapter
        extends RecyclerView.Adapter<ColeccionFavoritaAdapter.ViewHolder> {

    private final List<ColeccionFavoritaEntity> colecciones;
    private final Context context;

    public ColeccionFavoritaAdapter(Context context, List<ColeccionFavoritaEntity> colecciones) {
        this.context = context;
        this.colecciones = colecciones;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_coleccion_favorita, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ColeccionFavoritaEntity coleccion = colecciones.get(position);

        holder.tvNombre.setText(coleccion.getNombre());
        holder.tvCategoria.setText(coleccion.getCategoria());

        holder.itemView.setOnClickListener(v -> mostrarDialogoNotas(coleccion));
    }

    @Override
    public int getItemCount() {
        return colecciones.size();
    }

    private void mostrarDialogoNotas(ColeccionFavoritaEntity coleccion) {
        EditText editText = new EditText(context);
        editText.setText(coleccion.getNotas());

        new AlertDialog.Builder(context)
                .setTitle("Editar notas")
                .setView(editText)
                .setPositiveButton("Guardar", (dialog, which) -> {
                    String nuevasNotas = editText.getText().toString();
                    coleccion.setNotas(nuevasNotas);

                    Executors.newSingleThreadExecutor().execute(() -> {
                        DatabaseClient.getInstance(context)
                                .getDatabase()
                                .coleccionFavoritaDao()
                                .update(coleccion);
                    });
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre;
        TextView tvCategoria;

        ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreFavorita);
            tvCategoria = itemView.findViewById(R.id.tvCategoriaFavorita);
        }
    }
}
