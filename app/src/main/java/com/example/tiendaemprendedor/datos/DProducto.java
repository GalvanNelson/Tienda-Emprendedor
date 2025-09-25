package com.example.tiendaemprendedor.datos;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.example.tiendaemprendedor.db.DatabaseHelper;

public class DProducto {
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;

    public DProducto(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean registrarProducto(String nombreProducto, double precio, int stock, int idCategoria) {
        database = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombreProducto", nombreProducto);
        values.put("precio", precio);
        values.put("stock", stock);
        values.put("idCategoria", idCategoria);

        long result = database.insert("productos", null, values);
        database.close();

        return result != -1; // Retorna true si la inserción fue exitosa
    }
}
