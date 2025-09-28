package com.example.tiendaemprendedor.presentacion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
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
import com.example.tiendaemprendedor.adapter.CategoriaAdapter;
import com.example.tiendaemprendedor.negocio.NCliente;
import com.example.tiendaemprendedor.negocio.NEmprendedor;

import java.util.HashMap;

public class PEmprendedor extends AppCompatActivity {
    private int emprendedorSeleccionadoId = -1; // Guardar el id del emprendedor seleccionado
    private Button btnGuardarEmprendedor, btnActualizarEmprendedor, btnEliminarEmprendedor;
    private EditText edtNombrePersona, edtNombreEmprendedor, edtTelefonoEmprendedor, edtUbicacionEmprendedor;
    private TextView tvIdEmprendedor, tvNombrePersona, tvNombreEmpresa, tvTelefonoEmprendedor, tvUbicacionEmprendedor;
    private NEmprendedor nEmprendedor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pemprendedor);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnGuardarEmprendedor = findViewById(R.id.btnGuardarEmprendedor);
        btnActualizarEmprendedor = findViewById(R.id.btnActualizarEmprendedor);
        btnEliminarEmprendedor = findViewById(R.id.btnEliminarEmprendedor);
        edtNombrePersona = findViewById(R.id.edtNombrePersona);
        edtNombreEmprendedor = findViewById(R.id.edtNombreEmprendor);
        edtTelefonoEmprendedor = findViewById(R.id.edtTelefonoEmpresa);
        edtUbicacionEmprendedor = findViewById(R.id.edtUbicacionEmpresa);
        tvIdEmprendedor = findViewById(R.id.tvIdEmprendedor);
        tvNombrePersona = findViewById(R.id.tvNombrePersona);
        tvNombreEmpresa = findViewById(R.id.tvNombreEmpresa);
        tvTelefonoEmprendedor = findViewById(R.id.tvTelefonoEmprendedor);
        tvUbicacionEmprendedor = findViewById(R.id.tvUbicacionEmprendedor);

        nEmprendedor = new NEmprendedor(this);

        cargarInformacionEmprendedor();

        btnGuardarEmprendedor.setOnClickListener(view -> {
            registrarEmpresario();
        });
    }

    public void registrarEmpresario(){
        if (edtNombrePersona.getText().toString().isEmpty() ||
            edtNombreEmprendedor.getText().toString().isEmpty() ||
            edtTelefonoEmprendedor.getText().toString().isEmpty() ||
            edtUbicacionEmprendedor.getText().toString().isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean exito = nEmprendedor.registrarEmprendedor(
                edtNombrePersona.getText().toString(),
                edtNombreEmprendedor.getText().toString(),
                edtTelefonoEmprendedor.getText().toString(),
                edtUbicacionEmprendedor.getText().toString()
        );
        if (exito) {
            Toast.makeText(this, "Emprendedor registrado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombrePersona.setText("");
            edtNombreEmprendedor.setText("");
            edtTelefonoEmprendedor.setText("");
            edtUbicacionEmprendedor.setText("");
            cargarInformacionEmprendedor();
        } else {
            Toast.makeText(this, "Error al registrar el emprendedor", Toast.LENGTH_SHORT).show();
        }
    }

    public void cargarInformacionEmprendedor() {
        // Suponiendo que mostrarInformacionEmprendedor() retorna un HashMap<String, String>
        HashMap<String, String> infoEmprendedor = nEmprendedor.mostrarInformacionEmprendedor();
        if (infoEmprendedor != null) {
            tvIdEmprendedor.setText("ID: " + infoEmprendedor.get("idEmprendor"));
            tvNombrePersona.setText("Nombre Persona: " + infoEmprendedor.get("nombrePersona"));
            tvNombreEmpresa.setText("Nombre Empresa: " + infoEmprendedor.get("nombreEmpresa"));
            tvTelefonoEmprendedor.setText("Teléfono: " + infoEmprendedor.get("telefonoEmpresa"));
            tvUbicacionEmprendedor.setText("Ubicación: " + infoEmprendedor.get("ubicacion"));
            btnGuardarEmprendedor.setEnabled(false);
            btnActualizarEmprendedor.setEnabled(false);
            btnEliminarEmprendedor.setEnabled(false);
        } else {
            Toast.makeText(this, "No se encontró información del emprendedor", Toast.LENGTH_SHORT).show();
        }
    }
}