package com.example.tiendaemprendedor.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "TiendaEmprendedor.db";
    public static final String TABLA_CLIENTES = "clientes";
    public static final String COLUMNA_ID_CLIENTE = "idCliente";
    public static final String COLUMNA_NOMBRE = "nombre";
    public static final String COLUMNA_TELEFONO = "telefono";
    public static final String COLUMNA_EMAIL = "email";
    public static final String COLUMNA_DIRECCION = "direccion";
    public static final String TABLA_CATEGORIA = "categorias";
    public static final String COLUMNA_ID_CATEGORIA = "idCategoria";
    public static final String COLUMNA_NOMBRE_CATEGORIA = "nombreCategoria";
    public static final String COLUMNA_DESCRIPCION = "descripcion";
    public static final String TABLA_PRODUCTOS = "productos";
    public static final String COLUMNA_ID_PRODUCTO = "idProducto";
    public static final String COLUMNA_NOMBRE_PRODUCTO = "nombreProducto";
    public static final String COLUMNA_PRECIO = "precio";
    public static final String COLUMNA_STOCK = "stock";
    public static final String COLUMNA_ID_CATEGORIA_FK = "idCategoria";

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_CLIENTES_TABLE = "CREATE TABLE " + TABLA_CLIENTES + "("
                + COLUMNA_ID_CLIENTE + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMNA_NOMBRE + " TEXT,"
                + COLUMNA_TELEFONO + " TEXT,"
                + COLUMNA_EMAIL + " TEXT,"
                + COLUMNA_DIRECCION + " TEXT" + ")";

        String CREATE_CATEGORIA_TABLE = "CREATE TABLE " + TABLA_CATEGORIA + "("
                + COLUMNA_ID_CATEGORIA + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMNA_NOMBRE_CATEGORIA + " TEXT,"
                + COLUMNA_DESCRIPCION + " TEXT" + ")";

        String CREATE_PRODUCTOS_TABLE = "CREATE TABLE " + TABLA_PRODUCTOS + "("
                + COLUMNA_ID_PRODUCTO + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMNA_NOMBRE_PRODUCTO + " TEXT,"
                + COLUMNA_PRECIO + " REAL,"
                + COLUMNA_STOCK + " INTEGER,"
                + COLUMNA_ID_CATEGORIA_FK + " INTEGER,"
                + "FOREIGN KEY(" + COLUMNA_ID_CATEGORIA_FK + ") REFERENCES " + TABLA_CATEGORIA + "(" + COLUMNA_ID_CATEGORIA + "))";

        db.execSQL(CREATE_CLIENTES_TABLE);
        db.execSQL(CREATE_CATEGORIA_TABLE);
        db.execSQL(CREATE_PRODUCTOS_TABLE);
    }

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_CLIENTES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_CATEGORIA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_PRODUCTOS);
        onCreate(db);
    }
}
