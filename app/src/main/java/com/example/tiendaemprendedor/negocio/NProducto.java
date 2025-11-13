package com.example.tiendaemprendedor.negocio;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.tiendaemprendedor.datos.DCategoria;
import com.example.tiendaemprendedor.datos.DProducto;

import java.util.ArrayList;
import java.util.HashMap;

public class NProducto {
    private  int idProducto;
    private String nombreProducto;
    private double precio;
    private double precioOferta;
    private double precioMayorista;
    private DProducto dProducto;
    private int stock;
    private int idCategoria;
    private NCategoria nCategoria;
    private final EstrategiaPrecioNormal ESTRATEGIA_NORMAL;
    private final EstrategiaPrecioOferta ESTRATEGIA_OFERTA;
    private final EstrategiaPrecioMayorista ESTRATEGIA_MAYORISTA;
    public NProducto(Context context){
        this.dProducto = new DProducto(context);
        this.nCategoria = new NCategoria(context); // Inicialización correcta
        this.ESTRATEGIA_NORMAL = new EstrategiaPrecioNormal();
        this.ESTRATEGIA_OFERTA = new EstrategiaPrecioOferta();
        this.ESTRATEGIA_MAYORISTA = new EstrategiaPrecioMayorista();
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

    public double getPrecioOferta() {
        return precioOferta;
    }

    public void setPrecioOferta(double precioOferta) {
        this.precioOferta = precioOferta;
    }

    public double getPrecioMayorista() {
        return precioMayorista;
    }

    public void setPrecioMayorista(double precioMayorista) {
        this.precioMayorista = precioMayorista;
    }

    public boolean registrarProducto(String nombreProducto, double precio, int stock, int idCategoria){
        double precioNormalCalc = this.ESTRATEGIA_NORMAL.calcularPrecio(precio);
        double precioOfertaCalc = this.ESTRATEGIA_OFERTA.calcularPrecio(precio);
        double precioMayoristaCalc = this.ESTRATEGIA_MAYORISTA.calcularPrecio(precio);

        setNombreProducto(nombreProducto);
        setPrecio(precioNormalCalc);
        setStock(stock);
        setIdCategoria(idCategoria);
        setPrecioOferta(precioOfertaCalc);
        setPrecioMayorista(precioMayoristaCalc);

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
        return dProducto.registrarProducto(getNombreProducto(), getPrecio(), getPrecioOferta(), getPrecioMayorista(), getStock(), getIdCategoria());
    }

    public boolean actualizarProducto(int idProducto, String nombreProducto, double precio, int stock, int idCategoria){
        double precioNormalCalc = this.ESTRATEGIA_NORMAL.calcularPrecio(precio);
        double precioOfertaCalc = this.ESTRATEGIA_OFERTA.calcularPrecio(precio);
        double precioMayoristaCalc = this.ESTRATEGIA_MAYORISTA.calcularPrecio(precio);
        setIdProducto(idProducto);
        setNombreProducto(nombreProducto);
        setPrecio(precioNormalCalc);
        setPrecioOferta(precioOfertaCalc);
        setPrecioMayorista(precioMayoristaCalc);
        setStock(stock);
        setIdCategoria(idCategoria);
        if(getIdProducto() <= 0){
            return false;
        }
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
        return dProducto.actualizarProducto(getIdProducto(), getNombreProducto(), getPrecio(), getPrecioOferta(), getPrecioMayorista(), getStock(), getIdCategoria());
    }

    public boolean eliminarProducto(int idProducto){
        setIdProducto(idProducto);
        if(getIdProducto() <= 0){
            return false;
        }
        return dProducto.eliminarProducto(getIdProducto());
    }

    public ArrayList<HashMap<String, String>> listarProducto(){
        ArrayList<HashMap<String, String>> productos = dProducto.listarProducto();
        ArrayList<HashMap<String, String>> categorias = nCategoria.listarCategorias();
        HashMap<String, String> categoriasMap = new HashMap<>();
        for (HashMap<String, String> cat : categorias) {
            categoriasMap.put(cat.get("idCategoria"), cat.get("nombreCategoria"));
        }
        for (HashMap<String, String> prod : productos) {
            String idCat = prod.get("idCategoria");
            prod.put("nombreCategoria", categoriasMap.getOrDefault(idCat, "Desconocida"));
        }
        return productos;
    }
}
