package com.pdm.parcial_1_dv23003.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.pdm.parcial_1_dv23003.R;
import com.pdm.parcial_1_dv23003.models.Producto;

import java.util.ArrayList;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoVH> {

    private final ArrayList<Producto> data;

    public ProductoAdapter(ArrayList<Producto> data) {
        this.data = data;
    }

    // 1) ViewHolder: guarda referencias a las vistas
    public static class ProductoVH extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDetalle;
        Button btnEliminar;

        public ProductoVH(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDetalle = itemView.findViewById(R.id.tvDetalle);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }

    // 2) Crea la vista (infla el layout del item)
    @NonNull
    @Override
    public ProductoVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_producto, parent, false);
        return new ProductoVH(v);
    }

    // 3) Enlaza datos con la vista (bind)
    @Override
    public void onBindViewHolder(@NonNull ProductoVH holder, int position) {
        Producto p = data.get(position);

        holder.tvNombre.setText(p.getNombre());
        holder.tvDetalle.setText("Precio: $" + p.getPrecio() + " | Stock: " + p.getStock());

        // Evento: click en item (fila completa)
        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(v.getContext(), "Seleccionaste: " + p.getNombre(), Toast.LENGTH_SHORT).show();
        });

        // Botón eliminar dentro2 del item (forma correcta)
        holder.btnEliminar.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            data.remove(pos);
            notifyItemRemoved(pos);
            // si necesitas que se reajusten posiciones visualmente:
            notifyItemRangeChanged(pos, data.size() - pos);
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }
}
