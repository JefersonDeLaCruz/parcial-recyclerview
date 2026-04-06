package com.pdm.parcial_1_dv23003;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pdm.parcial_1_dv23003.models.Producto;
import com.pdm.parcial_1_dv23003.models.Venta;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ListView lvProductos;
    private ListView lvCarrito;
    private Spinner spCategorias;
    private ArrayList<Producto> listaProductos;
    private AdapterProducto adapter;
    private ArrayAdapter<Venta> adapterVenta;
    private Button btnAdd;
    private Button btnRecycler;
    private EditText etCantidad;
    private TextView tvTotal;
    private ArrayAdapter<String> adapterCat;
    private ArrayList<String> listaCategorias;
    public static ArrayList<Venta> listaVenta = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupData();
        setupListeners();
    }

    private void initViews(){
        lvProductos = findViewById(R.id.lvProducto);
        lvCarrito = findViewById(R.id.lvCart);
        btnAdd = findViewById(R.id.btnAgregar);
        etCantidad = findViewById(R.id.etCantidad);
        tvTotal = findViewById(R.id.tvTotal);
        spCategorias = findViewById(R.id.spCategorias);
        btnRecycler = findViewById(R.id.btnRecycler);
    }

    private void setupData(){
        listaProductos = new ArrayList<>();
        listaProductos.add(new Producto("Coca Cola", 1.25, "Bebida", R.drawable.pr));
        listaProductos.add(new Producto("Sopa Maruchan", 0.85, "Comida", R.drawable.pr));
        listaProductos.add(new Producto("Galletas", 0.50, "Snack", R.drawable.pr));
        listaProductos.add(new Producto("Pepsi", 1.10, "Bebida", R.drawable.pr));
        listaProductos.add(new Producto("Papas Lay's", 1.00, "Snack", R.drawable.pr));

        adapter = new AdapterProducto(listaProductos, this);
        lvProductos.setAdapter(adapter);

        listaVenta = new ArrayList<>();
        adapterVenta = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaVenta);
        lvCarrito.setAdapter(adapterVenta);

        listaCategorias = new ArrayList<>();
        listaCategorias.add("Todas");
        listaCategorias.add("Bebida");
        listaCategorias.add("Comida");
        listaCategorias.add("Snack");

        adapterCat = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, listaCategorias);
        spCategorias.setAdapter(adapterCat);

        actualizarTotal();
    }

    private void setupListeners(){
        btnAdd.setOnClickListener(v -> addToCart());

        spCategorias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String catSeleccionada = listaCategorias.get(position);
                filtrarProductos(catSeleccionada);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        lvCarrito.setOnItemLongClickListener((parent, view, position, id) -> {
            listaVenta.remove(position);
            adapterVenta.notifyDataSetChanged();
            actualizarTotal();
            Toast.makeText(MainActivity.this, "Producto eliminado", Toast.LENGTH_SHORT).show();
            return true;
        });

        btnRecycler.setOnClickListener(v -> {
            Intent intent = new Intent(this, RecyclerActivity.class);
            startActivity(intent);
        });
    }

    private void filtrarProductos(String categoria) {
        if (categoria.equals("Todas")) {
            adapter.updateData(listaProductos);
        } else {
            ArrayList<Producto> filtrada = new ArrayList<>();
            for (Producto p : listaProductos) {
                if (p.getCategoria().equalsIgnoreCase(categoria)) {
                    filtrada.add(p);
                }
            }
            adapter.updateData(filtrada);
        }
    }

    private void addToCart(){
        String cantStr = etCantidad.getText().toString();
        if(cantStr.isEmpty() || cantStr.equals("0")){
            Toast.makeText(this, "Ingrese una cantidad válida", Toast.LENGTH_SHORT).show();
            return;
        }

        if(AdapterProducto.productoCart == null){
            Toast.makeText(this, "Seleccione un producto primero", Toast.LENGTH_SHORT).show();
            return;
        }

        int cantidad = Integer.parseInt(cantStr);
        Producto p = AdapterProducto.productoCart;
        
        // Evitar duplicados
        boolean existe = false;
        for (Venta v : listaVenta) {
            if (v.getProducto().getNombre().equals(p.getNombre())) {
                v.setCantidad(v.getCantidad() + cantidad);
                v.setSubTotal(v.getProducto().getPrecio() * v.getCantidad());
                existe = true;
                break;
            }
        }

        if (!existe) {
            listaVenta.add(new Venta(p, cantidad));
        }

        adapterVenta.notifyDataSetChanged();
        etCantidad.setText("");
        AdapterProducto.productoCart = null;
        actualizarTotal();
        Toast.makeText(this, "Agregado al carrito", Toast.LENGTH_SHORT).show();
    }

    private void actualizarTotal(){
        double subtotalGral = 0;
        for (Venta v : listaVenta) {
            subtotalGral += v.getSubTotal();
        }

        double descuento = 0;
        if (subtotalGral > 30) {
            descuento = subtotalGral * 0.10;
        } else if (subtotalGral > 20) {
            descuento = subtotalGral * 0.05;
        }

        double total = subtotalGral - descuento;
        
        String textoTotal = String.format(Locale.getDefault(), 
                "Subtotal: $%.2f\nDescuento: $%.2f\nTotal: $%.2f", 
                subtotalGral, descuento, total);
        
        tvTotal.setText(textoTotal);
    }
}
