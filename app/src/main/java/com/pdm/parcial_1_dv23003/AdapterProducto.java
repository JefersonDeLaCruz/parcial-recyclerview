package com.pdm.parcial_1_dv23003;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.pdm.parcial_1_dv23003.models.Producto;

import java.util.ArrayList;

public class AdapterProducto extends BaseAdapter {

    public static Producto productoCart = null;
    private ArrayList<Producto> listaProducto;
    private LayoutInflater inflater;
    private Context context;

    public AdapterProducto(ArrayList<Producto> listaProducto, Context context) {
        this.listaProducto = listaProducto;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    public void updateData(ArrayList<Producto> newList) {
        this.listaProducto = newList;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return listaProducto.size();
    }

    @Override
    public Object getItem(int i) {
        return listaProducto.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder holder;
        if(view == null){
            holder = new ViewHolder();
            view = inflater.inflate(R.layout.custom_producto, viewGroup, false);
            holder.nombre = view.findViewById(R.id.tvNombre);
            holder.precio = view.findViewById(R.id.tvPrecio);
            holder.categoria = view.findViewById(R.id.tvCategoria);
            holder.imagen = view.findViewById(R.id.ivImagen);
            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }

        Producto producto = listaProducto.get(i);
        holder.imagen.setImageResource(producto.getImagen());
        holder.nombre.setText(producto.getNombre());
        holder.precio.setText("$" + producto.getPrecio());
        holder.categoria.setText(producto.getCategoria());

        view.setOnClickListener(v -> {
            productoCart = producto;
            Toast.makeText(context, "Seleccionado: " + producto.getNombre(), Toast.LENGTH_SHORT).show();
        });

        return view;
    }

    static class ViewHolder {
        TextView nombre;
        TextView precio;
        TextView categoria;
        ImageView imagen;
    }
}
