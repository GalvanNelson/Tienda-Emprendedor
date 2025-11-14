// Java
package com.example.tiendaemprendedor.datos;

import android.content.Context;
import android.util.Log;

import java.util.ArrayList;
import java.util.HashMap;

public class CategoriaDatosProxy implements ICategoriaDatos {
    private static final String TAG = "Proxy";

    private final DCategoria dCategoriaReal;
    private ArrayList<HashMap<String, String>> cacheListaCategorias;

    public CategoriaDatosProxy(Context context) {
        this.dCategoriaReal = new DCategoria(context);
        this.cacheListaCategorias = null;
    }

    @Override
    public ArrayList<HashMap<String, String>> listarCategorias() {
        Log.d(TAG, "listarCategorias() llamado. cache=null? " + (cacheListaCategorias == null));
        if (cacheListaCategorias != null) {
            Log.d(TAG, "Categorías devueltas desde CACHÉ.");
            return new ArrayList<>(cacheListaCategorias); // devolver copia para evitar mutaciones externas
        }

        Log.d(TAG, "Categorías solicitadas a la Base de Datos (Objeto Real).");
        cacheListaCategorias = dCategoriaReal.listarCategorias();
        Log.d(TAG, "Caché cargada con " + cacheListaCategorias.size() + " elementos.");
        return new ArrayList<>(cacheListaCategorias);
    }

    @Override
    public boolean registrarCategoria(String nombreCategoria, String descripcion) {
        boolean exito = dCategoriaReal.registrarCategoria(nombreCategoria, descripcion);
        if (exito) {
            cacheListaCategorias = null;
            Log.d(TAG, "Caché de categorías invalidada por REGISTRO.");
        }
        return exito;
    }

    @Override
    public boolean actualizarCategoria(int idCategoria, String nombreCategoria, String descripcion) {
        boolean exito = dCategoriaReal.actualizarCategoria(idCategoria, nombreCategoria, descripcion);
        if (exito) {
            cacheListaCategorias = null;
            Log.d(TAG, "Caché de categorías invalidada por ACTUALIZACIÓN.");
        }
        return exito;
    }

    @Override
    public boolean eliminarCategoria(int idCategoria) {
        boolean exito = dCategoriaReal.eliminarCategoria(idCategoria);
        if (exito) {
            cacheListaCategorias = null;
            Log.d(TAG, "Caché de categorías invalidada por ELIMINACIÓN.");
        }
        return exito;
    }
}
