package com.example.tiendaemprendedor.datos;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.tiendaemprendedor.db.DatabaseHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class DEmprendedor {
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;
    public DEmprendedor(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean registrarEmprendedor(String nombrePersona, String nombreEmpresa, String telefono, String ubicacion) {
        try {
            database = dbHelper.getWritableDatabase();
            android.content.ContentValues values = new android.content.ContentValues();
            values.put(DatabaseHelper.COLUMNA_NOMBRE_PERSONA, nombrePersona);
            values.put(DatabaseHelper.COLUMNA_NOMBRE_EMPRESA, nombreEmpresa);
            values.put(DatabaseHelper.COLUMNA_TELEFONO_EMPRESA, telefono);
            values.put(DatabaseHelper.COLUMNA_UBICACION, ubicacion);
            long resultado = database.insert(DatabaseHelper.TABLA_EMPRENDEDOR, null, values);
            database.close();
            return resultado != -1; // Retorna true si la inserción fue exitosa
        } catch (Exception e) {
            e.printStackTrace(); // Imprime el error en logcat
            return false; // Retorna false si ocurre una excepción
        }
    }

    public HashMap<String, String> informacionEmprendedor() {
        HashMap<String, String> emprendedor = null;
        database = dbHelper.getReadableDatabase();
        Cursor cursor = database.query(DatabaseHelper.TABLA_EMPRENDEDOR, null, null, null, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            emprendedor = new HashMap<>();
            emprendedor.put("idEmprendor", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_ID_EMPRENDEDOR)));
            emprendedor.put("nombrePersona", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_NOMBRE_PERSONA)));
            emprendedor.put("nombreEmpresa", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_NOMBRE_EMPRESA)));
            emprendedor.put("telefonoEmpresa", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_TELEFONO_EMPRESA)));
            emprendedor.put("ubicacion", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMNA_UBICACION)));
        }
        if (cursor != null) cursor.close();
        database.close();
        return emprendedor;
    }
}
