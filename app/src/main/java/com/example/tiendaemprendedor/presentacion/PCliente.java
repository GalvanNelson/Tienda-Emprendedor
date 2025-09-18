package com.example.tiendaemprendedor.presentacion;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tiendaemprendedor.R;
import com.example.tiendaemprendedor.models.Cliente;
import com.example.tiendaemprendedor.negocio.NCliente;

import java.util.ArrayList;
import java.util.List;

public class PCliente extends AppCompatActivity {

    private Button btnGuardarCliente, btnactualizarCliente, btnEliminarCliente;
    private EditText edtNombreCliente, edtTelefonoCliente, edtEmailCliente, edtDireccionCliente;
    private ListView lvClientes;
    private NCliente nCliente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.p_cliente);

        // Inicialización de vistas
        btnGuardarCliente = findViewById(R.id.btnGuardarCliente);
        btnactualizarCliente = findViewById(R.id.btnActualizarCliente);
        btnEliminarCliente = findViewById(R.id.btnEliminarCliente);
        edtNombreCliente = findViewById(R.id.edtNombreCliente);
        edtTelefonoCliente = findViewById(R.id.edtTelefonoCliente);
        edtEmailCliente = findViewById(R.id.edtEmailCliente);
        edtDireccionCliente = findViewById(R.id.edtDireccionCliente);
        nCliente = new NCliente(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listarClientes();

        btnGuardarCliente.setOnClickListener(view -> {
            guardarCliente();
            listarClientes();
        });
    }

    private void guardarCliente () {
        String nombre = edtNombreCliente.getText().toString();
        String telefono = edtTelefonoCliente.getText().toString();
        String email = edtEmailCliente.getText().toString();
        String direccion = edtDireccionCliente.getText().toString();

        if (nombre.isEmpty() || telefono.isEmpty() || email.isEmpty() || direccion.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setTelefono(telefono);
        cliente.setEmail(email);
        cliente.setDireccion(direccion);

        boolean exito = nCliente.registrarCliente(cliente);
        if (exito) {
            Toast.makeText(this, "Cliente guardado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreCliente.setText("");
            edtTelefonoCliente.setText("");
            edtEmailCliente.setText("");
            edtDireccionCliente.setText("");
        } else {
            Toast.makeText(this, "Error al guardar el cliente", Toast.LENGTH_SHORT).show();
        }
    }

    public void listarClientes() {
        lvClientes = findViewById(R.id.lvListaClientes);
        nCliente = new NCliente(this);
        List<Cliente> clientes = nCliente.listarClientes();

        // Crear una lista de Strings con el formato "Código - Nombre"
        List<String> clientesString = new ArrayList<>();

        for (Cliente cliente : clientes) {
            clientesString.add(cliente.getIdCliente() + " - " + cliente.getNombre());
        }

        // Convertir la lista de Clientes a una lista de Strings para el ArrayAdapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1, // Layout predefinido para cada ítem
                clientesString);

        lvClientes.setAdapter(adapter);
    }
}