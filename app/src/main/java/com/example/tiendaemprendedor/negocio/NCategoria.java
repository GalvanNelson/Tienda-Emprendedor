package com.example.tiendaemprendedor.negocio;

import android.content.Context;

import com.example.tiendaemprendedor.datos.ICategoriaDatos;
import com.example.tiendaemprendedor.datos.CategoriaDatosProxy;


import java.util.ArrayList;
import java.util.HashMap;

public class NCategoria {
    private int idCategoria;
    private String nombreCategoria;
    private String descripcion;
    private ICategoriaDatos dCategoria;

    public NCategoria(Context context) {
        this.dCategoria = new CategoriaDatosProxy(context);
    }

    public NCategoria(int idCategoria, String nombreCategoria, String descripcion) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.descripcion = descripcion;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean registrarCategoria(String nombreCategoria, String descripcion) {
        setNombreCategoria(nombreCategoria);
        setDescripcion(descripcion);
        // Aquí se pueden agregar validaciones de negocio antes de guardar
        if (getNombreCategoria() == null || getNombreCategoria().trim().isEmpty()) {
            return false;
        }
        return dCategoria.registrarCategoria(getNombreCategoria(), getDescripcion());
    }

    public boolean actualizarCategoria(int idCategoria, String nombreCategoria, String descripcion) {
        setIdCategoria(idCategoria);
        setNombreCategoria(nombreCategoria);
        setDescripcion(descripcion);
        // Aquí se pueden agregar validaciones de negocio antes de actualizar
        if (getIdCategoria() <= 0 || getNombreCategoria() == null || getNombreCategoria().trim().isEmpty()) {
            return false;
        }
        return dCategoria.actualizarCategoria(getIdCategoria(), getNombreCategoria(), getDescripcion());
    }


    public boolean eliminarCategoria(int idCategoria) {
        setIdCategoria(idCategoria);
        // Aquí se pueden agregar validaciones de negocio antes de eliminar
        if (getIdCategoria() <= 0) {
            return false;
        }
        return dCategoria.eliminarCategoria(getIdCategoria());
    }

    public ArrayList<HashMap<String, String>> listarCategorias() {
        return dCategoria.listarCategorias();
    }
}
