package com.example.tiendaemprendedor.datos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.tiendaemprendedor.db.DatabaseHelper;
import java.util.ArrayList;
import java.util.HashMap;

public class DCliente {

    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;
    public DCliente(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean registrarCliente(String nombreCliente, String telefono, String email, String direccion) {
        try {
            database = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMNA_NOMBRE, nombreCliente);
            values.put(DatabaseHelper.COLUMNA_TELEFONO, telefono);
            values.put(DatabaseHelper.COLUMNA_EMAIL, email);
            values.put(DatabaseHelper.COLUMNA_DIRECCION, direccion);

            long result = database.insert(DatabaseHelper.TABLA_CLIENTES, null, values);
            database.close();

            return result != -1; // Retorna true si la inserción fue exitosa
        } catch (Exception e) {
            e.printStackTrace(); // Imprime el error en logcat
            return false; // Retorna false si ocurre una excepción
        }
    }

    public boolean actualizarCliente(int idCliente, String nombreCliente, String telefono, String email, String direccion) {
        try {
            database = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMNA_NOMBRE, nombreCliente);
            values.put(DatabaseHelper.COLUMNA_TELEFONO, telefono);
            values.put(DatabaseHelper.COLUMNA_EMAIL, email);
            values.put(DatabaseHelper.COLUMNA_DIRECCION, direccion);

            int rowsAffected = database.update(
                DatabaseHelper.TABLA_CLIENTES,
                values,
                DatabaseHelper.COLUMNA_ID_CLIENTE + " = ?",
                new String[]{ String.valueOf(idCliente) }
            );
            database.close();

            return rowsAffected > 0; // Retorna true si al menos una fila fue actualizada
        } catch (Exception e) {
            e.printStackTrace(); // Imprime el error en logcat
            return false; // Retorna false si ocurre una excepción
        }
    }

    public boolean eliminarCliente(int idCliente) {
        try {
            database = dbHelper.getWritableDatabase();
            int rowsAffected = database.delete(
                DatabaseHelper.TABLA_CLIENTES,
                DatabaseHelper.COLUMNA_ID_CLIENTE + " = ?",
                new String[]{ String.valueOf(idCliente) }
            );
            database.close();

            return rowsAffected > 0; // Retorna true si al menos una fila fue eliminada
        } catch (Exception e) {
            e.printStackTrace(); // Imprime el error en logcat
            return false; // Retorna false si ocurre una excepción
        }
    }

    public ArrayList<HashMap<String, String>> listarClientes() {
        ArrayList<HashMap<String, String>> listaClientes = new ArrayList<>();
        try {
            database = dbHelper.getReadableDatabase();
            Cursor cursor = database.query(
                DatabaseHelper.TABLA_CLIENTES,
                null, // Selecciona todas las columnas
                null,
                null,
                null,
                null,
                null
            );

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    HashMap<String, String> cliente = new HashMap<>();
                    cliente.put("idCliente", String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_ID_CLIENTE))));
                    cliente.put("nombreCliente", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_NOMBRE)));
                    cliente.put("telefono", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_TELEFONO)));
                    cliente.put("email", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_EMAIL)));
                    cliente.put("direccion", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_DIRECCION)));

                    listaClientes.add(cliente);
                } while (cursor.moveToNext());
                cursor.close();
            }
            database.close();
        } catch (Exception e) {
            e.printStackTrace(); // Imprime el error en logcat
        }
        return listaClientes;
    }
}
