package com.svalero.fancollectormobile.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.model.Coleccion;
import com.svalero.fancollectormobile.view.ColeccionDetalleActivity;

import java.util.List;

public class ColeccionAdapter extends RecyclerView.Adapter<ColeccionAdapter.ColeccionViewHolder> {

    private List<Coleccion> colecciones;

    public ColeccionAdapter(List<Coleccion> colecciones) {
        this.colecciones = colecciones;
    }

    @Override
    public ColeccionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_coleccion, parent, false);
        return new ColeccionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ColeccionViewHolder holder, int position) {
        Coleccion coleccion = colecciones.get(position);
        holder.tvNombre.setText(coleccion.getNombre());
        holder.tvDescripcion.setText(coleccion.getDescripcion());

        holder.itemView.setOnClickListener(v -> {
            Context context = v.getContext();
            Intent intent = new Intent(context, ColeccionDetalleActivity.class);

            intent.putExtra("id", coleccion.getId());
            intent.putExtra("nombre", coleccion.getNombre());
            intent.putExtra("descripcion", coleccion.getDescripcion());
            intent.putExtra("categoria", coleccion.getCategoria());
            intent.putExtra("esPublica", coleccion.isEsPublica());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return colecciones.size();
    }

    static class ColeccionViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombre;
        TextView tvDescripcion;

        public ColeccionViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
        }
    }
}
