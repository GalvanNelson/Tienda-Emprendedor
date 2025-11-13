package com.example.tiendaemprendedor.datos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.tiendaemprendedor.db.DatabaseHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class DProducto {
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;

    public DProducto(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean registrarProducto(String nombreProducto, double precio, double precioOferta, double precioMayorista, int stock, int idCategoria) {
        try {
            database = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put("nombreProducto", nombreProducto);
            values.put("precio", precio);
            values.put("precioOferta", precioOferta);
            values.put("precioMayorista", precioMayorista);
            values.put("stock", stock);
            values.put("idCategoria", idCategoria);

            long result = database.insert("productos", null, values);
            database.close();

            return result != -1; // Retorna true si la inserción fue exitosa
        } catch (Exception e) {
            e.printStackTrace(); // Imprime el error en logcat
            return false; // Retorna false si ocurre una excepción
        }
    }

    public boolean actualizarProducto(int idProducto, String nombreProducto, double precio, double precioOferta, double precioMayorista, int stock, int idCategoria) {
        try {
            database = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put("nombreProducto", nombreProducto);
            values.put("precio", precio);
            values.put("precioOferta", precioOferta);
            values.put("precioMayorista", precioMayorista);
            values.put("stock", stock);
            values.put("idCategoria", idCategoria);

            int rowsAffected = database.update("productos", values, "idProducto = ?", new String[]{String.valueOf(idProducto)});
            database.close();

            return rowsAffected > 0; // Retorna true si al menos una fila fue actualizada
        } catch (Exception e) {
            e.printStackTrace(); // Imprime el error en logcat
            return false; // Retorna false si ocurre una excepción
        }
    }

    public boolean eliminarProducto(int idProducto) {
        try {
            database = dbHelper.getWritableDatabase();
            int rowsAffected = database.delete("productos", "idProducto = ?", new String[]{String.valueOf(idProducto)});
            database.close();

            return rowsAffected > 0; // Retorna true si al menos una fila fue eliminada
        } catch (Exception e) {
            e.printStackTrace(); // Imprime el error en logcat
            return false; // Retorna false si ocurre una excepción
        }
    }

    public ArrayList<HashMap<String, String>> listarProducto() {
        ArrayList<HashMap<String, String>> lista = new ArrayList<>();
        database = dbHelper.getReadableDatabase();
        // Se incluyen las columnas precioOferta y precioMayorista en la consulta
        Cursor cursor = database.rawQuery("SELECT idProducto, nombreProducto, precio, precioOferta, precioMayorista, stock, idCategoria FROM productos", null);

        if (cursor.moveToFirst()) {
            do {
                HashMap<String, String> producto = new HashMap<>();
                producto.put("idProducto", cursor.getString(cursor.getColumnIndexOrThrow("idProducto")));
                producto.put("nombreProducto", cursor.getString(cursor.getColumnIndexOrThrow("nombreProducto")));
                producto.put("precio", cursor.getString(cursor.getColumnIndexOrThrow("precio")));
                producto.put("precioOferta", cursor.getString(cursor.getColumnIndexOrThrow("precioOferta")));
                producto.put("precioMayorista", cursor.getString(cursor.getColumnIndexOrThrow("precioMayorista")));
                producto.put("stock", cursor.getString(cursor.getColumnIndexOrThrow("stock")));
                producto.put("idCategoria", cursor.getString(cursor.getColumnIndexOrThrow("idCategoria")));
                lista.add(producto);
            } while (cursor.moveToNext());
        }
        cursor.close();
        database.close();
        return lista;
    }
}
