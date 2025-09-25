package com.example.tiendaemprendedor.presentacion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaemprendedor.R;
import com.example.tiendaemprendedor.adapter.ClienteAdapter;
import com.example.tiendaemprendedor.models.Cliente;
import com.example.tiendaemprendedor.negocio.NCliente;

import java.util.ArrayList;
import java.util.List;

public class PCliente extends AppCompatActivity implements ClienteAdapter.OnClienteEditListener {

    private int clienteSeleccionadoId = -1; // Guardar el id del cliente seleccionado
    private Button btnGuardarCliente, btnactualizarCliente, btnEliminarCliente;
    private EditText edtNombreCliente, edtTelefonoCliente, edtEmailCliente, edtDireccionCliente;
    private ListView lvClientes;
    private RecyclerView rvListaClientes;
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
        rvListaClientes = findViewById(R.id.rvListaClientes);
        nCliente = new NCliente(this);
        //muestra la lista de clientes cuando se habre la pantalla de clientes
        listarClientes();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //guarda el cliente y actualiza la lista
        btnGuardarCliente.setOnClickListener(view -> {
            guardarCliente();
            listarClientes();
        });

        btnactualizarCliente.setOnClickListener(view -> {
            // Lógica para actualizar cliente
            actualizarCliente();
        });

        btnEliminarCliente.setOnClickListener(view -> {
            eliminarCliente();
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

    // carga los datos del cliente seleccionado en los campos de texto para su edición
    @Override
    public void onClienteEdit(Cliente cliente) {
        clienteSeleccionadoId = cliente.getIdCliente(); // Guardar el id seleccionado
        edtNombreCliente.setText(cliente.getNombre());
        edtTelefonoCliente.setText(cliente.getTelefono());
        edtEmailCliente.setText(cliente.getEmail());
        edtDireccionCliente.setText(cliente.getDireccion());
    }

    public void actualizarCliente() {
        String nombre = edtNombreCliente.getText().toString();
        String telefono = edtTelefonoCliente.getText().toString();
        String email = edtEmailCliente.getText().toString();
        String direccion = edtDireccionCliente.getText().toString();

        if (nombre.isEmpty() || telefono.isEmpty() || email.isEmpty() || direccion.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (clienteSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un cliente para actualizar", Toast.LENGTH_SHORT).show();
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setIdCliente(clienteSeleccionadoId); // Usar el id guardado
        cliente.setNombre(nombre);
        cliente.setTelefono(telefono);
        cliente.setEmail(email);
        cliente.setDireccion(direccion);

        boolean exito = nCliente.actualizarCliente(cliente);
        if (exito) {
            Toast.makeText(this, "Cliente actualizado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreCliente.setText("");
            edtTelefonoCliente.setText("");
            edtEmailCliente.setText("");
            edtDireccionCliente.setText("");
            clienteSeleccionadoId = -1; // Reiniciar el id seleccionado
            listarClientes(); // Actualiza la lista después de la actualización
        } else {
            Toast.makeText(this, "Error al actualizar el cliente", Toast.LENGTH_SHORT).show();
        }
    }

    public void eliminarCliente() {
        if (clienteSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un cliente para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean exito = nCliente.eliminarCliente(clienteSeleccionadoId);
        if (exito) {
            Toast.makeText(this, "Cliente eliminado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreCliente.setText("");
            edtTelefonoCliente.setText("");
            edtEmailCliente.setText("");
            edtDireccionCliente.setText("");
            clienteSeleccionadoId = -1; // Reiniciar el id seleccionado
            listarClientes(); // Actualiza la lista después de la eliminación
        } else {
            Toast.makeText(this, "Error al eliminar el cliente", Toast.LENGTH_SHORT).show();
        }
    }

    //lista los clientes en el RecyclerView
    public void listarClientes() {
        ClienteAdapter adapter = new ClienteAdapter(nCliente.listarClientes(), this);
        rvListaClientes.setLayoutManager(new LinearLayoutManager(this));
        rvListaClientes.setAdapter(adapter);
    }
}