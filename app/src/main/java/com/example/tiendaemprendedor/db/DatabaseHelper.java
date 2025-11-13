package com.example.tiendaemprendedor.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "TiendaEmprendedor.db";
    //EMPRENDEDOR
    public static final String TABLA_EMPRENDEDOR = "emprendedor";
    public static final String COLUMNA_ID_EMPRENDEDOR = "idEmprendedor";
    public static final String COLUMNA_NOMBRE_PERSONA = "nombrePersona";
    public static final String COLUMNA_NOMBRE_EMPRESA = "nombreEmpresa";
    public static  final String COLUMNA_TELEFONO_EMPRESA = "telefonoEmpresa";
    public static final String COLUMNA_UBICACION = "ubicacion";
    //CLIENTES
    public static final String TABLA_CLIENTES = "clientes";
    public static final String COLUMNA_ID_CLIENTE = "idCliente";
    public static final String COLUMNA_NOMBRE = "nombre";
    public static final String COLUMNA_TELEFONO = "telefono";
    public static final String COLUMNA_EMAIL = "email";
    public static final String COLUMNA_DIRECCION = "direccion";
    //CATEGORIA
    public static final String TABLA_CATEGORIA = "categorias";
    public static final String COLUMNA_ID_CATEGORIA = "idCategoria";
    public static final String COLUMNA_NOMBRE_CATEGORIA = "nombreCategoria";
    public static final String COLUMNA_DESCRIPCION = "descripcion";
    //PRODUCTOS
    public static final String TABLA_PRODUCTOS = "productos";
    public static final String COLUMNA_ID_PRODUCTO = "idProducto";
    public static final String COLUMNA_NOMBRE_PRODUCTO = "nombreProducto";
    public static final String COLUMNA_PRECIO = "precio";
    public static final String COLUMNA_STOCK = "stock";
    public static final String COLUMNA_ID_CATEGORIA_FK = "idCategoria";
    private static final String COLUMNA_PRECIO_OFERTA = "precioOferta";
    private static final String COLUMNA_PRECIO_MAYORISTA = "precioMayorista";

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_EMPRESA_TABLE = "CREATE TABLE " + TABLA_EMPRENDEDOR + "(" +
                COLUMNA_ID_EMPRENDEDOR + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMNA_NOMBRE_PERSONA + " TEXT," +
                COLUMNA_NOMBRE_EMPRESA + " TEXT," +
                COLUMNA_TELEFONO_EMPRESA + " TEXT," +
                COLUMNA_UBICACION + " TEXT" + ")";

        String CREATE_CLIENTES_TABLE = "CREATE TABLE " + TABLA_CLIENTES + "(" +
                COLUMNA_ID_CLIENTE + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMNA_NOMBRE + " TEXT," +
                COLUMNA_TELEFONO + " TEXT," +
                COLUMNA_EMAIL + " TEXT," +
                COLUMNA_DIRECCION + " TEXT" + ")";

        String CREATE_CATEGORIA_TABLE = "CREATE TABLE " + TABLA_CATEGORIA + "(" +
                COLUMNA_ID_CATEGORIA + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMNA_NOMBRE_CATEGORIA + " TEXT," +
                COLUMNA_DESCRIPCION + " TEXT" + ")";

        String CREATE_PRODUCTOS_TABLE = "CREATE TABLE " + TABLA_PRODUCTOS + "(" +
                COLUMNA_ID_PRODUCTO + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMNA_NOMBRE_PRODUCTO + " TEXT," +
                COLUMNA_PRECIO + " REAL," +
                COLUMNA_PRECIO_OFERTA + " REAL," +
                COLUMNA_PRECIO_MAYORISTA + " REAL," +
                COLUMNA_STOCK + " INTEGER," +
                COLUMNA_ID_CATEGORIA_FK + " INTEGER," +
                "FOREIGN KEY(" + COLUMNA_ID_CATEGORIA_FK + ") REFERENCES " + TABLA_CATEGORIA + "(" + COLUMNA_ID_CATEGORIA + "))";

        String CREATE_NOTA_VENTA_TABLE = "CREATE TABLE NotaVenta (" +
                "idNotaVenta INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT," +
                "fecha TEXT NULL," +
                "formaPago TEXT NULL," +
                "precioTotal REAL NULL," +
                "idProducto TEXT NULL," +
                "idCliente INTEGER NULL," +
                "idEmprendedor INTEGER NULL," +
                "FOREIGN KEY (idCliente) REFERENCES clientes(idCliente) ON DELETE NO ACTION ON UPDATE NO ACTION," +
                "FOREIGN KEY (idEmprendedor) REFERENCES emprendedor(idEmprendedor) ON DELETE NO ACTION ON UPDATE NO ACTION" +
                ")";

        String CREATE_DETALLE_VENTA_TABLE = "CREATE TABLE DetalleVenta (" +
                "idDetalleVenta INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT," +
                "cantidad INTEGER NULL," +
                "precioUnitario REAL NULL," +
                "subTotal REAL NULL," +
                "idProducto INTEGER NULL," +
                "idNotaVenta INTEGER NULL," +
                "FOREIGN KEY (idNotaVenta) REFERENCES NotaVenta(idNotaVenta) ON DELETE NO ACTION ON UPDATE NO ACTION," +
                "FOREIGN KEY (idProducto) REFERENCES productos(idProducto) ON DELETE NO ACTION ON UPDATE NO ACTION" +
                ")";

        db.execSQL(CREATE_EMPRESA_TABLE);
        db.execSQL(CREATE_CLIENTES_TABLE);
        db.execSQL(CREATE_CATEGORIA_TABLE);
        db.execSQL(CREATE_PRODUCTOS_TABLE);
        db.execSQL(CREATE_NOTA_VENTA_TABLE);
        db.execSQL(CREATE_DETALLE_VENTA_TABLE);

        // Datos de prueba para Emprendedor
        db.execSQL("INSERT INTO " + TABLA_EMPRENDEDOR + " (" + COLUMNA_NOMBRE_PERSONA + ", " + COLUMNA_NOMBRE_EMPRESA + ", " + COLUMNA_TELEFONO_EMPRESA + ", " + COLUMNA_UBICACION + ") VALUES " +
                "('Ana Torres', 'Tecno ClickClock', '555123456', 'Av. Central 123')");

        // Datos de prueba para Clientes
        db.execSQL("INSERT INTO " + TABLA_CLIENTES + " (" + COLUMNA_NOMBRE + ", " + COLUMNA_TELEFONO + ", " + COLUMNA_EMAIL + ", " + COLUMNA_DIRECCION + ") VALUES " +
                "('Carlos Gómez', '555111222', 'carlos@gmail.com', 'Calle 1 #100')," +
                "('María López', '555333444', 'maria@gmail.com', 'Calle 2 #200')," +
                "('Pedro Sánchez', '555222333', 'pedro@gmail.com', 'Calle 3 #300')," +
                "('Lucía Fernández', '555444555', 'lucia@gmail.com', 'Calle 4 #400')," +
                "('Jorge Ramírez', '555666777', 'jorge@gmail.com', 'Calle 5 #500')," +
                "('Sofía Herrera', '555888999', 'sofia@gmail.com', 'Calle 6 #600')," +
                "('Miguel Torres', '555000111', 'miguel@gmail.com', 'Calle 7 #700')," +
                "('Valeria Castro', '555222444', 'valeria@gmail.com', 'Calle 8 #800')," +
                "('Andrés Ruiz', '555333555', 'andres@gmail.com', 'Calle 9 #900')," +
                "('Paula Medina', '555444666', 'paula@gmail.com', 'Calle 10 #1000')");

        // Datos de prueba para Categorías
        db.execSQL("INSERT INTO " + TABLA_CATEGORIA + " (" + COLUMNA_NOMBRE_CATEGORIA + ", " + COLUMNA_DESCRIPCION + ") VALUES " +
                "('Electrodomésticos', 'Aparatos eléctricos para el hogar')," +
                "('Tecnología', 'Productos electrónicos y de computación')");

        // Datos de prueba para Productos
        db.execSQL("INSERT INTO " + TABLA_PRODUCTOS + " (" + COLUMNA_NOMBRE_PRODUCTO + ", " + COLUMNA_PRECIO + ", "+ COLUMNA_PRECIO_OFERTA +", "+ COLUMNA_PRECIO_MAYORISTA +", "+ COLUMNA_STOCK + ", " + COLUMNA_ID_CATEGORIA_FK + ") VALUES " +
                // Electrodomésticos (idCategoria = 1) - ('Nombre', Precio, PrecioOferta, PrecioMayorista, Stock, idCat)
                "('Refrigerador LG', 12000, 10800, 9600, 5, 1)," +
                "('Microondas Samsung', 2500, 2250, 2000, 10, 1)," +
                "('Licuadora Oster', 900, 810, 720, 15, 1)," +
                "('Aspiradora Philips', 1800, 1620, 1440, 8, 1)," +
                "('Lavadora Whirlpool', 8500, 7650, 6800, 4, 1)," +
                "('Secadora Mabe', 7000, 6300, 5600, 3, 1)," +
                "('Plancha Black+Decker', 400, 360, 320, 20, 1)," +
                "('Cafetera Hamilton', 650, 585, 520, 12, 1)," +
                "('Tostadora Oster', 500, 450, 400, 10, 1)," +
                "('Batidora KitchenAid', 2200, 1980, 1760, 6, 1)," +
                // Tecnología (idCategoria = 2)
                "('Laptop HP', 15000, 13500, 12000, 7, 2)," +
                "('Smartphone Samsung', 9000, 8100, 7200, 15, 2)," +
                "('Tablet Lenovo', 4000, 3600, 3200, 10, 2)," +
                "('Monitor LG 24\"', 3500, 3150, 2800, 8, 2)," +
                "('Teclado Logitech', 600, 540, 480, 25, 2)," +
                "('Mouse Logitech', 350, 315, 280, 30, 2)," +
                "('Impresora Epson', 2500, 2250, 2000, 5, 2)," +
                "('Smartwatch Xiaomi', 1800, 1620, 1440, 12, 2)," +
                "('Audífonos Sony', 1200, 1080, 960, 18, 2)," +
                "('Cámara Canon', 8000, 7200, 6400, 4, 2)");
    }

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_EMPRENDEDOR);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_CLIENTES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_CATEGORIA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_PRODUCTOS);
        db.execSQL("DROP TABLE IF EXISTS NotaVenta");
        db.execSQL("DROP TABLE IF EXISTS DetalleVenta");
        onCreate(db);
    }
}
