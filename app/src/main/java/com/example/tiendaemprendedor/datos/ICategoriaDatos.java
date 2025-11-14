package com.example.tiendaemprendedor.datos;

import java.util.ArrayList;
import java.util.HashMap;

public interface ICategoriaDatos {
    boolean registrarCategoria(String nombreCategoria, String descripcion);
    boolean actualizarCategoria(int idCategoria, String nombreCategoria, String descripcion);
    boolean eliminarCategoria(int idCategoria);
    ArrayList<HashMap<String, String>> listarCategorias();
}
