package com.example.tiendaemprendedor.presentacion;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaemprendedor.R;
import com.example.tiendaemprendedor.adapter.ProductoAdapter;
import com.example.tiendaemprendedor.negocio.NCliente;
import com.example.tiendaemprendedor.negocio.NEmprendedor;
import com.example.tiendaemprendedor.negocio.NProducto;

import java.util.ArrayList;
import java.util.HashMap;

public class PVenta extends AppCompatActivity {
    private ArrayList<HashMap<String, String>> listaClientes; // Guardar la lista de categorías con IDs
    private NProducto nProducto;
    private NEmprendedor nEmprendedor;
    private NCliente nCliente;
    private String idProductoSeleccionado = null;
    private TextView tvEmpresa;
    private Spinner spCliente;
    private RecyclerView rvProductos;
    private Button btnConfirmar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pventa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        nProducto = new NProducto(this);
        nEmprendedor = new NEmprendedor(this);
        nCliente = new NCliente(this);

        listaClientes = new ArrayList<>();
        tvEmpresa = findViewById(R.id.tvEmpresa);
        spCliente = findViewById(R.id.spCliente);
        rvProductos = findViewById(R.id.rvProductos);
        btnConfirmar = findViewById(R.id.btnConfirmar);

        listarProductos();
        nombreEmprendedor();
        cargarClientesEnSpinner();
        cargarMetodoPago();

        btnConfirmar.setOnClickListener(view -> {
            // Lógica para confirmar la venta
            Toast.makeText(this, "En manteniento", Toast.LENGTH_SHORT).show();
        });
    }

    private void nombreEmprendedor() {
        // Suponiendo que tienes un método para obtener el emprendedor actual
        HashMap<String, String> infoEmprendedor = nEmprendedor.mostrarInformacionEmprendedor();
        if (infoEmprendedor != null) {
            tvEmpresa.setText("Empresa: " + infoEmprendedor.get("nombreEmpresa"));
        }
    }

    private void cargarClientesEnSpinner() {
        listaClientes = nCliente.listarClientes();
        ArrayList<String> nombreCliente = new ArrayList<>();

        for (HashMap<String, String> cat : listaClientes) {
            nombreCliente.add(cat.get("nombreCliente"));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, nombreCliente);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCliente.setAdapter(adapter);
    }

    private void cargarMetodoPago() {
        String[] metodos = {"Efectivo", "Tarjeta", "QR"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, metodos);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Spinner spMetodoPago = findViewById(R.id.spMetodoPago);
        spMetodoPago.setAdapter(adapter);
    }

    private void listarProductos(){

        ArrayList<HashMap<String, String>> listaProductos = null;
        try {
            listaProductos = nProducto.listarProducto();
        } catch (Exception e) {
            Toast.makeText(this, "Error al obtener productos: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
            return;
        }
        if (listaProductos == null) {
            Toast.makeText(this, "No se pudo obtener la lista de productos.", Toast.LENGTH_LONG).show();
            return;
        }
        if (listaProductos.isEmpty()) {
            Toast.makeText(this, "No hay productos registrados.", Toast.LENGTH_SHORT).show();
        }
        ProductoAdapter adapter = new ProductoAdapter();
        adapter.setProductos(listaProductos);
        rvProductos.setLayoutManager(new LinearLayoutManager(this));
        rvProductos.setAdapter(adapter);
    }

}