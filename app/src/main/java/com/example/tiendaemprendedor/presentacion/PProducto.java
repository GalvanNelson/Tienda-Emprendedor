package com.example.tiendaemprendedor.presentacion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaemprendedor.R;
import com.example.tiendaemprendedor.negocio.NCategoria;

import java.util.ArrayList;
import java.util.HashMap;

import android.widget.ArrayAdapter;

public class PProducto extends AppCompatActivity {
    private Button btnGuardarProducto, btnActualizarProducto, btnEliminarProducto;
    private EditText edtNombreProducto, edtPrecio, edtStock;
    private Spinner spCategoria;
    private RecyclerView rvListaProductos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pproducto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnGuardarProducto = findViewById(R.id.btnGuardarProducto);
        btnActualizarProducto = findViewById(R.id.btnActualizarProducto);
        btnEliminarProducto = findViewById(R.id.btnEliminarProducto);
        edtNombreProducto = findViewById(R.id.edtNombreProducto);
        edtPrecio = findViewById(R.id.edtPrecio);
        edtStock = findViewById(R.id.edtStock);
        spCategoria = findViewById(R.id.spCategoria);
        rvListaProductos = findViewById(R.id.rvListaProductos);
        cargarCategoriasEnSpinner();
    }

    private void cargarCategoriasEnSpinner() {
        NCategoria nCategoria = new NCategoria(this);
        ArrayList<HashMap<String, String>> listaCategorias = nCategoria.listarCategorias();
        ArrayList<String> nombresCategorias = new ArrayList<>();
        for (HashMap<String, String> cat : listaCategorias) {
            nombresCategorias.add(cat.get("nombreCategoria"));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, nombresCategorias);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategoria.setAdapter(adapter);
    }


}