package com.example.tiendaemprendedor.presentacion;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.tiendaemprendedor.R;
import com.example.tiendaemprendedor.adapter.CategoriaAdapter;
import com.example.tiendaemprendedor.adapter.ProductoAdapter;
import com.example.tiendaemprendedor.negocio.NCategoria;
import com.example.tiendaemprendedor.negocio.NProducto;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

public class PProducto extends AppCompatActivity {
    private Button btnGuardarProducto, btnActualizarProducto, btnEliminarProducto;
    private ImageButton btnCompartirCatalogo;
    private EditText edtNombreProducto, edtPrecio, edtPrecioOferta, edtPrecioMayorista, edtStock;
    private Spinner spCategoria;
    private NProducto nProducto;
    private NCategoria nCategoria;
    private RecyclerView rvListaProductos;
    private String idProductoSeleccionado = null;
    private ArrayList<HashMap<String, String>> listaCategorias; // Guardar la lista de categorías con IDs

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
        btnCompartirCatalogo = findViewById(R.id.btnCompartirCatalogo);
        listaCategorias = new ArrayList<>();
        nProducto = new NProducto(this);
        nCategoria = new NCategoria(this);
        listarProductos();
        cargarCategoriasEnSpinner();

        btnGuardarProducto.setOnClickListener(view -> {
            registrarProducto();
            listarProductos();
        });

        btnActualizarProducto.setOnClickListener(view -> {
            actualizarProducto();
            listarProductos();
        });

        btnEliminarProducto.setOnClickListener(view -> {
            eliminarProducto();
            listarProductos();
        });

        btnCompartirCatalogo.setOnClickListener(view -> {
            compartirCatalogo();
        });

    }

    private void cargarCategoriasEnSpinner() {

        listaCategorias = nCategoria.listarCategorias(); // Guardar la lista para acceder a los IDs
        ArrayList<String> nombresCategorias = new ArrayList<>();

        for (HashMap<String, String> cat : listaCategorias) {
            nombresCategorias.add(cat.get("nombreCategoria"));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, nombresCategorias);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategoria.setAdapter(adapter);
    }

    public void registrarProducto() {
        if (edtNombreProducto.getText().toString().isEmpty() ||
                edtPrecio.getText().toString().isEmpty() ||
                edtStock.getText().toString().isEmpty() ||
                spCategoria.getSelectedItem() == null) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }
        int posicionSeleccionada = spCategoria.getSelectedItemPosition();
        String idCategoria = listaCategorias.get(posicionSeleccionada).get("idCategoria");
        boolean exito = nProducto.registrarProducto(edtNombreProducto.getText().toString(),
                Double.parseDouble(edtPrecio.getText().toString()),
                Integer.parseInt(edtStock.getText().toString()),
                Integer.parseInt(idCategoria));
        if (exito) {
            Toast.makeText(this, "Producto guardado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreProducto.setText("");
            edtPrecio.setText("");
            edtStock.setText("");
        } else {
            Toast.makeText(this, "Error al guardar el producto. Verifica los datos o la categoría.", Toast.LENGTH_SHORT).show();
        }
    }

    public void actualizarProducto() {
        if (idProductoSeleccionado == null) {
            Toast.makeText(this, "Por favor, seleccione un producto para actualizar", Toast.LENGTH_SHORT).show();
            return;
        }
        if (edtNombreProducto.getText().toString().isEmpty() ||
                edtPrecio.getText().toString().isEmpty() ||
                edtStock.getText().toString().isEmpty() ||
                spCategoria.getSelectedItem() == null) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }
        int posicionSeleccionada = spCategoria.getSelectedItemPosition();
        String idCategoria = listaCategorias.get(posicionSeleccionada).get("idCategoria");
        boolean exito = nProducto.actualizarProducto(Integer.parseInt(idProductoSeleccionado),
                edtNombreProducto.getText().toString(),
                Double.parseDouble(edtPrecio.getText().toString()),
                Integer.parseInt(edtStock.getText().toString()),
                Integer.parseInt(idCategoria));
        if (exito) {
            Toast.makeText(this, "Producto actualizado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreProducto.setText("");
            edtPrecio.setText("");
            edtStock.setText("");
            idProductoSeleccionado = null;
        } else {
            Toast.makeText(this, "Error al actualizar el producto. Verifica los datos o la categoría.", Toast.LENGTH_SHORT).show();
        }
    }

    public void eliminarProducto() {
        if (idProductoSeleccionado == null) {
            Toast.makeText(this, "Por favor, seleccione un producto para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean exito = nProducto.eliminarProducto(Integer.parseInt(idProductoSeleccionado));
        if (exito) {
            Toast.makeText(this, "Producto eliminado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreProducto.setText("");
            edtPrecio.setText("");
            edtStock.setText("");
            idProductoSeleccionado = null;
            listarProductos(); // Actualizar la lista después de eliminar
        } else {
            Toast.makeText(this, "Error al eliminar el producto.", Toast.LENGTH_SHORT).show();
        }
    }

    public void listarProductos(){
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
        adapter.setOnSelectItemProducto(producto -> {
            idProductoSeleccionado = producto.get("idProducto");
            edtNombreProducto.setText(producto.get("nombreProducto"));
            edtPrecio.setText(producto.get("precio"));
            edtStock.setText(producto.get("stock"));
        });
        rvListaProductos.setLayoutManager(new LinearLayoutManager(this));
        rvListaProductos.setAdapter(adapter);
    }

    private void compartirCatalogo() {
        ArrayList<HashMap<String, String>> listaProductos = nProducto.listarProducto();
        if (listaProductos == null || listaProductos.isEmpty()) {
            Toast.makeText(this, "No hay productos para compartir", Toast.LENGTH_SHORT).show();
            return;
        }
        PdfDocument pdfDocument = new PdfDocument();
        Paint paint = new Paint();
        int pageWidth = 300;
        int pageHeight = 600;
        int y = 30;
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(pageWidth, pageHeight, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);
        Canvas canvas = page.getCanvas();
        paint.setTextSize(14);
        canvas.drawText("Catálogo de Productos", 60, y, paint);
        y += 30;
        paint.setTextSize(10);
        for (HashMap<String, String> producto : listaProductos) {
            String nombre = producto.get("nombreProducto");
            String precio = producto.get("precio");
            String stock = producto.get("stock");
            canvas.drawText("Producto: " + nombre, 10, y, paint); y += 15;
            canvas.drawText("Precio: S/ " + precio + " | Stock: " + stock, 10, y, paint); y += 20;
            y += 5;
            if (y > pageHeight - 40) break;
        }
        pdfDocument.finishPage(page);
        File pdfFile = new File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "catalogo_productos.pdf");
        try {
            FileOutputStream fos = new FileOutputStream(pdfFile);
            pdfDocument.writeTo(fos);
            fos.close();
        } catch (Exception e) {
            Toast.makeText(this, "Error al crear PDF: " + e.getMessage(), Toast.LENGTH_LONG).show();
            pdfDocument.close();
            return;
        }
        pdfDocument.close();

        if (!pdfFile.exists()) {
            Toast.makeText(this, "No se pudo crear el archivo PDF", Toast.LENGTH_SHORT).show();
            return;
        }

        Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", pdfFile);
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("application/pdf");
        intent.putExtra(Intent.EXTRA_STREAM, uri);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        // No forzar WhatsApp, dejar que el usuario elija la app
        try {
            startActivity(Intent.createChooser(intent, "Compartir catálogo PDF"));
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo compartir el archivo", Toast.LENGTH_SHORT).show();
        }
    }

}