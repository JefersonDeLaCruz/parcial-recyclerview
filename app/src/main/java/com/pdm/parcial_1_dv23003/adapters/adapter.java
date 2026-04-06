package com.pdm.parcial_1_dv23003.adapters;

import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.pdm.parcial_1_dv23003.models.Producto;

import java.util.ArrayList;

public class adapter extends RecyclerView.Adapter<adapter.adapterVH> {


    private final ArrayList<Producto> listaProducto;

    public adapter(ArrayList<Producto> listaProducto) {
        this.listaProducto = listaProducto;
    }

    @NonNull
    @Override
    public adapter.adapterVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull adapter.adapterVH holder, int position) {
        //aqui en este metodo es donde le pasamos la informacion correspondiente a cada vista.
        //supongo que si debemos implementar eventos de bton por ejemplo tendria que ir aqui tambien

        //notese que en los parametros de este metodo estamos haciendo uso de una instancia de la clase statica
        //clase que guarda las referencias de las vistas.

        //tambien tenemos acceso al indice actual de la lista, el cual nos va a servir para claramente referenciar el objeto actual del que vamos a sacar la info para 'inflarla' a las vistas
    }

    @Override
    public int getItemCount() {
        return 0;
        //return lista.size();
    }

    public static class adapterVH extends RecyclerView.ViewHolder {

        //referencias de las vistas cuya info en dinamica o aquellos que son interactivos

        public adapterVH(@NonNull View itemView) {
            //this.btn = findViewById(R.id.btnComprar); por ej.
            super(itemView);
        }
    }
}
