package com.svalero.fancollectormobile.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.model.Item;
import com.svalero.fancollectormobile.view.ItemDetalleActivity;

import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder> {

    private List<Item> items;

    public ItemAdapter(List<Item> items) {
        this.items = items;
    }

    @Override
    public ItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_item, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ItemViewHolder holder, int position) {
        Item item = items.get(position);
        holder.tvNombre.setText(item.getNombre());
        holder.tvDescripcion.setText(item.getDescripcion());

        holder.itemView.setOnClickListener(v -> {
            Context context = v.getContext();

            if (context instanceof Activity) {
                Intent intent = new Intent(context, ItemDetalleActivity.class);
                intent.putExtra("id", item.getId());
                intent.putExtra("nombre", item.getNombre());
                intent.putExtra("descripcion", item.getDescripcion());
                intent.putExtra("tipo", item.getTipo());
                intent.putExtra("rareza", item.getRareza());
                intent.putExtra("anio", item.getAnioLanzamiento());

                ((Activity) context).startActivityForResult(intent, 3);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ItemViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombre;
        TextView tvDescripcion;

        ItemViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreItem);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcionItem);
        }
    }
}
