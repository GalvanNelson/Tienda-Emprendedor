package com.example.tiendaemprendedor.datos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.tiendaemprendedor.db.DatabaseHelper;
import com.example.tiendaemprendedor.negocio.NCliente;
import com.example.tiendaemprendedor.models.Cliente;


import java.util.ArrayList;
import java.util.List;

public class DCliente {

    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;


    public DCliente(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean registrarCliente(Cliente Cliente) {
        database = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMNA_NOMBRE, Cliente.getNombre());
        values.put(DatabaseHelper.COLUMNA_TELEFONO, Cliente.getTelefono());
        values.put(DatabaseHelper.COLUMNA_EMAIL, Cliente.getEmail());
        values.put("direccion", Cliente.getDireccion()); // Asegúrate de que la columna "direccion" exista en tu tabla

        long result = database.insert(DatabaseHelper.TABLA_CLIENTES, null, values);
        database.close();
        return result != -1; // Retorna true si la inserción fue exitosa
    }

    public boolean modificarCliente(Cliente cliente) {
        database = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMNA_NOMBRE, cliente.getNombre());
        values.put(DatabaseHelper.COLUMNA_TELEFONO, cliente.getTelefono());
        values.put(DatabaseHelper.COLUMNA_EMAIL, cliente.getEmail());
        values.put(DatabaseHelper.COLUMNA_DIRECCION, cliente.getDireccion());

        int rowsAffected = database.update(
            DatabaseHelper.TABLA_CLIENTES,
            values,
            DatabaseHelper.COLUMNA_ID_CLIENTE + " = ?",
            new String[]{ String.valueOf(cliente.getIdCliente()) }
        );

        database.close();
        return rowsAffected > 0; // Retorna true si la actualización fue exitosa
    }

    public boolean eliminarCliente(int idCliente) {
        database = dbHelper.getWritableDatabase();
        int rowsAffected = database.delete(
            DatabaseHelper.TABLA_CLIENTES,
            DatabaseHelper.COLUMNA_ID_CATEGORIA + " = ?",
            new String[]{ String.valueOf(idCliente) }
        );
        database.close();
        return rowsAffected > 0; // Retorna true si la eliminación fue exitosa
    }

    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        database = dbHelper.getReadableDatabase();

        String[] columnas = {
            DatabaseHelper.COLUMNA_ID_CLIENTE,
            DatabaseHelper.COLUMNA_NOMBRE,
            DatabaseHelper.COLUMNA_TELEFONO,
            DatabaseHelper.COLUMNA_EMAIL,
            DatabaseHelper.COLUMNA_DIRECCION
        };

        Cursor cursor = database.query(
            DatabaseHelper.TABLA_CLIENTES,
            columnas,
            null,
            null,
            null,
            null,
            null
        );

        if (cursor.moveToFirst()) {
            do {
                Cliente cliente = new Cliente();
                cliente.setIdCliente( cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_ID_CLIENTE)) );
                cliente.setNombre( cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_NOMBRE)) );
                cliente.setTelefono( cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_TELEFONO)) );
                cliente.setEmail( cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_EMAIL)) );
                cliente.setDireccion( cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_DIRECCION)) );

                clientes.add(cliente);
            } while (cursor.moveToNext());
        }

        cursor.close();
        database.close();
        return clientes;
    }
}
