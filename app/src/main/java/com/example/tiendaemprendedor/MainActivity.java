package com.example.tiendaemprendedor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tiendaemprendedor.presentacion.PCategoria;
import com.example.tiendaemprendedor.presentacion.PCliente;
import com.example.tiendaemprendedor.presentacion.PEmprendedor;
import com.example.tiendaemprendedor.presentacion.PProducto;
import com.example.tiendaemprendedor.presentacion.PVenta;

public class MainActivity extends AppCompatActivity{
    Button btnCliente, btnProducto, btnCategoria, btnPerfilEmprendedor, btnVenta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPerfilEmprendedor = findViewById(R.id.btnPerfilEmprendor);
        btnCliente = findViewById(R.id.btnCliente);
        btnProducto = findViewById(R.id.btnProducto);
        btnCategoria = findViewById(R.id.btnCategoria);
        btnVenta = findViewById(R.id.btnVenta);

        btnPerfilEmprendedor.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, PEmprendedor.class);
            startActivity(intent);
        });

        btnCliente.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, PCliente.class);
            startActivity(intent);
        });

        btnProducto.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, PProducto.class);
            startActivity(intent);
        });

        btnCategoria.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, PCategoria.class);
            startActivity(intent);
        });

        btnVenta.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, PVenta.class);
            startActivity(intent);
        });
    }
}