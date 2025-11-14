package com.example.tiendaemprendedor.datos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.tiendaemprendedor.db.DatabaseHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class DCategoria implements ICategoriaDatos {
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;

    public DCategoria(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    @Override
    public boolean registrarCategoria(String nombreCategoria, String descripcion) {
        database = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombreCategoria", nombreCategoria); // Asegúrate de que la columna "nombre" exista en tu tabla
        values.put("descripcion", descripcion); // Asegúrate de que la columna "descripcion" exista en tu tabla

        long result = database.insert("categorias", null, values);
        database.close();

        return result != -1; // Retorna true si la inserción fue exitosa
    }
    @Override
    public boolean actualizarCategoria(int idCategoria, String nombreCategoria, String descripcion) {
        database = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombreCategoria", nombreCategoria);
        values.put("descripcion", descripcion);

        int rowsAffected = database.update("categorias", values, "idCategoria = ?", new String[]{String.valueOf(idCategoria)});
        database.close();

        return rowsAffected > 0; // Retorna true si se actualizó al menos una fila
    }
    @Override
    public boolean eliminarCategoria(int idCategoria) {
        database = dbHelper.getWritableDatabase();
        int rowsDeleted = database.delete("categorias", "idCategoria = ?", new String[]{String.valueOf(idCategoria)});
        database.close();
        return rowsDeleted > 0; // Retorna true si se eliminó al menos una fila
    }
    @Override
    public ArrayList<HashMap<String, String>> listarCategorias() {
        ArrayList<HashMap<String, String>> lista = new ArrayList<>();
        database = dbHelper.getReadableDatabase();
        Cursor cursor = database.rawQuery("SELECT * FROM categorias", null);

        if (cursor.moveToFirst()) {
            do {
                HashMap<String, String> categoria = new HashMap<>();
                categoria.put("idCategoria", cursor.getString(cursor.getColumnIndexOrThrow("idCategoria")));
                categoria.put("nombreCategoria", cursor.getString(cursor.getColumnIndexOrThrow("nombreCategoria")));
                categoria.put("descripcion", cursor.getString(cursor.getColumnIndexOrThrow("descripcion")));
                lista.add(categoria);
            } while (cursor.moveToNext());
        }
        cursor.close();
        database.close();
        return lista;
    }
}
