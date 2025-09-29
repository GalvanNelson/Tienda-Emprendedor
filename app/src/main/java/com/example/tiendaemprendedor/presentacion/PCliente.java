package com.example.tiendaemprendedor.presentacion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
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
import com.example.tiendaemprendedor.negocio.NCliente;

public class PCliente extends AppCompatActivity{

    private int clienteSeleccionadoId = -1; // Guardar el id del cliente seleccionado
    private Button btnGuardarCliente, btnactualizarCliente, btnEliminarCliente;
    private EditText edtNombreCliente, edtTelefonoCliente, edtEmailCliente, edtDireccionCliente;
    private RecyclerView rvListaClientes;
    private NCliente nCliente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pcliente);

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
            registrarCliente();
            listarClientes();
        });

        btnactualizarCliente.setOnClickListener(view -> {
            // Lógica para actualizar cliente
            actualizarCliente();
            listarClientes();
        });

        btnEliminarCliente.setOnClickListener(view -> {
            eliminarCliente();
        });
    }

    private void registrarCliente () {
      if (edtNombreCliente.getText().toString().isEmpty() ||
              edtTelefonoCliente.getText().toString().isEmpty() ||
              edtEmailCliente.getText().toString().isEmpty() ||
              edtDireccionCliente.getText().toString().isEmpty()) {
          Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
          return;
      }
        boolean exito = nCliente.registrarCliente(
                edtNombreCliente.getText().toString(),
                edtTelefonoCliente.getText().toString(),
                edtEmailCliente.getText().toString(),
                edtDireccionCliente.getText().toString()
        );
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

    public void actualizarCliente() {
        if (clienteSeleccionadoId == -1) {
            Toast.makeText(this, "Por favor, seleccione un cliente para actualizar", Toast.LENGTH_SHORT).show();
            return;
        }
        if (edtNombreCliente.getText().toString().isEmpty() ||
                edtTelefonoCliente.getText().toString().isEmpty() ||
                edtEmailCliente.getText().toString().isEmpty() ||
                edtDireccionCliente.getText().toString().isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean exito = nCliente.actualizarCliente(
                clienteSeleccionadoId,
                edtNombreCliente.getText().toString(),
                edtTelefonoCliente.getText().toString(),
                edtEmailCliente.getText().toString(),
                edtDireccionCliente.getText().toString()
        );
        if (exito) {
            Toast.makeText(this, "Cliente actualizado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreCliente.setText("");
            edtTelefonoCliente.setText("");
            edtEmailCliente.setText("");
            edtDireccionCliente.setText("");
            clienteSeleccionadoId = -1; // Limpiar la selección después de actualizar
        } else {
            Toast.makeText(this, "Error al actualizar el cliente", Toast.LENGTH_SHORT).show();
        }
    }

    public void eliminarCliente() {
        if (clienteSeleccionadoId == -1) {
            Toast.makeText(this, "Por favor, seleccione un cliente para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean exito = nCliente.eliminarCliente(clienteSeleccionadoId);
        if (exito) {
            Toast.makeText(this, "Cliente eliminado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreCliente.setText("");
            edtTelefonoCliente.setText("");
            edtEmailCliente.setText("");
            edtDireccionCliente.setText("");
            clienteSeleccionadoId = -1; // Limpiar la selección después de eliminar
            listarClientes(); // Actualizar la lista después de eliminar
        } else {
            Toast.makeText(this, "Error al eliminar el cliente", Toast.LENGTH_SHORT).show();
        }
    }

    //lista los clientes en el RecyclerView
    public void listarClientes() {
        ClienteAdapter adapter = new ClienteAdapter(nCliente.listarClientes());
        adapter.setOnSelectItemCliente(categoria -> {
            if (categoria != null) {
                clienteSeleccionadoId = Integer.parseInt(categoria.get("idCliente"));
                edtNombreCliente.setText(categoria.get("nombreCliente"));
                edtTelefonoCliente.setText(categoria.get("telefono"));
                edtEmailCliente.setText(categoria.get("email"));
                edtDireccionCliente.setText(categoria.get("direccion"));
            }
        });
        rvListaClientes.setLayoutManager(new LinearLayoutManager(this));
        rvListaClientes.setAdapter(adapter);
    }
}