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
import com.example.tiendaemprendedor.adapter.CategoriaAdapter;
import com.example.tiendaemprendedor.negocio.NCategoria;

public class PCategoria extends AppCompatActivity{
    private Button btnGuardarCategoria, btnActualizarCategoria, btnEliminarCategoria;
    private EditText edtNombreCategoria, edtDescripcion;
    private RecyclerView rvListaCategorias;
    NCategoria nCategoria;
    private String idCategoriaSeleccionada = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pcategoria);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnGuardarCategoria = findViewById(R.id.btnGuardarCategoria);
        btnActualizarCategoria = findViewById(R.id.btnActualizarCategoria);
        btnEliminarCategoria = findViewById(R.id.btnEliminarCategoria);
        edtNombreCategoria = findViewById(R.id.edtNombreCategoria);
        edtDescripcion = findViewById(R.id.edtDescripcion);
        rvListaCategorias = findViewById(R.id.rvListaCategorias);
        nCategoria = new NCategoria(this);

        listarCategorias();

        //guarda el cliente y actualiza la lista
        btnGuardarCategoria.setOnClickListener(view -> {
            registrarCategoria();
            listarCategorias();
        });

        btnActualizarCategoria.setOnClickListener(view -> {
            actuazarCategoria();
            listarCategorias();
        });

        btnEliminarCategoria.setOnClickListener(view->{
            eliminarCategoria();
        });
    }

    public void registrarCategoria(){
        if (edtNombreCategoria.getText().toString().isEmpty() || edtDescripcion.getText().toString().isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean exito = nCategoria.registrarCategoria(edtNombreCategoria.getText().toString(), edtDescripcion.getText().toString());
        if (exito) {
            Toast.makeText(this, "Cliente guardado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreCategoria.setText("");
            edtDescripcion.setText("");
        } else {
            Toast.makeText(this, "Error al guardar el cliente", Toast.LENGTH_SHORT).show();
        };
    }

    public void actuazarCategoria(){
        if (idCategoriaSeleccionada == null) {
            Toast.makeText(this, "Por favor, seleccione una categoría para actualizar", Toast.LENGTH_SHORT).show();
            return;
        }
        if (edtNombreCategoria.getText().toString().isEmpty() || edtDescripcion.getText().toString().isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean exito = nCategoria.actualizarCategoria(Integer.parseInt(idCategoriaSeleccionada), edtNombreCategoria.getText().toString(), edtDescripcion.getText().toString());
        if (exito) {
            Toast.makeText(this, "Categoría actualizada exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreCategoria.setText("");
            edtDescripcion.setText("");
            idCategoriaSeleccionada = null; // Limpiar la selección después de actualizar
        } else {
            Toast.makeText(this, "Error al actualizar la categoría", Toast.LENGTH_SHORT).show();
        }

    }

    public void eliminarCategoria(){
        if (idCategoriaSeleccionada == null) {
            Toast.makeText(this, "Por favor, seleccione una categoría para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean exito = nCategoria.eliminarCategoria(Integer.parseInt(idCategoriaSeleccionada));
        if (exito) {
            Toast.makeText(this, "Categoría eliminada exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreCategoria.setText("");
            edtDescripcion.setText("");
            idCategoriaSeleccionada = null; // Limpiar la selección después de eliminar
            listarCategorias(); // Actualizar la lista después de eliminar
        } else {
            Toast.makeText(this, "Error al eliminar la categoría", Toast.LENGTH_SHORT).show();
        }
    }

    public void listarCategorias() {
        CategoriaAdapter adapter = new CategoriaAdapter(nCategoria.listarCategorias());
        adapter.setOnSelectItemCategoria(categoria -> {
            // Cargar los datos seleccionados en los EditText
            idCategoriaSeleccionada = categoria.get("idCategoria");
            edtNombreCategoria.setText(categoria.get("nombreCategoria"));
            edtDescripcion.setText(categoria.get("descripcion"));
        });
        rvListaCategorias.setLayoutManager(new LinearLayoutManager(this));
        rvListaCategorias.setAdapter(adapter);
    }
}