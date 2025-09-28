package com.example.tiendaemprendedor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tiendaemprendedor.presentacion.PCategoria;
import com.example.tiendaemprendedor.presentacion.PCliente;
import com.example.tiendaemprendedor.presentacion.PEmprendedor;
import com.example.tiendaemprendedor.presentacion.PProducto;

public class MainActivity extends AppCompatActivity{
    Button btnCliente, btnProducto, btnCategoria, btnPerfilEmprendedor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPerfilEmprendedor = findViewById(R.id.btnPerfilEmprendor);
        btnCliente = findViewById(R.id.btnCliente);
        btnProducto = findViewById(R.id.btnProducto);
        btnCategoria = findViewById(R.id.btnCategoria);

        btnPerfilEmprendedor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, PEmprendedor.class);
                startActivity(intent);
            }
        });

        btnCliente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, PCliente.class);
                startActivity(intent);
            }
        });

        btnProducto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, PProducto.class);
                startActivity(intent);
            }
        });

        btnCategoria.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, PCategoria.class);
                startActivity(intent);
            }
        });
    }
}