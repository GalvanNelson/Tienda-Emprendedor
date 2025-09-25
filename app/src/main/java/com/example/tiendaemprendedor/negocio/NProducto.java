package com.example.tiendaemprendedor.negocio;

import android.content.Context;

import com.example.tiendaemprendedor.datos.DCategoria;
import com.example.tiendaemprendedor.datos.DProducto;

public class NProducto {
    private  int idProducto;
    private String nombreProducto;
    private double precio;
    private int stock;
    private int idCategoria;
    private DProducto dProducto;
    public NProducto(Context context){
        this.dProducto = new DProducto(context);
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public boolean registrarProducto(String nombreProducto, double precio, int stock, int idCategoria){
        setNombreProducto(nombreProducto);
        setPrecio(precio);
        setStock(stock);
        setIdCategoria(idCategoria);
        if(getNombreProducto() == null || getNombreProducto().trim().isEmpty()){
            return false;
        }
        if(getPrecio() <= 0){
            return false;
        }
        if(getStock() < 0){
            return false;
        }
        if(getIdCategoria() <= 0){
            return false;
        }
        return dProducto.registrarProducto(getNombreProducto(), getPrecio(), getStock(), getIdCategoria());
    }
}
