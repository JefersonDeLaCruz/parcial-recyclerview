package com.pdm.parcial_1_dv23003;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.pdm.parcial_1_dv23003.adapters.ProductoAdapter;
import com.pdm.parcial_1_dv23003.models.Producto;

import java.util.ArrayList;

public class RecyclerActivity extends AppCompatActivity {

    private RecyclerView rvProductos;
    private ProductoAdapter adapter;
    private ArrayList<Producto> productos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recycler);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvProductos = findViewById(R.id.rvProductos);

        // 1) Datos
        productos = new ArrayList<>();
        productos.add(new Producto("Martillo", 6.50, 10));
        productos.add(new Producto("Cemento 42.5 KG", 8.75, 40));
        productos.add(new Producto("Clavos 2\"", 3.50, 100));

        // 2) LayoutManager
        rvProductos.setLayoutManager(new LinearLayoutManager(this));

        // 3) Adapter
        adapter = new ProductoAdapter(productos);
        rvProductos.setAdapter(adapter);
    }
}
