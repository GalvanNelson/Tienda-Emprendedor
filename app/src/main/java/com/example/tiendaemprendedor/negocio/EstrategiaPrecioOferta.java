package com.example.tiendaemprendedor.negocio;

public class EstrategiaPrecioOferta implements IEstrategiaPrecio{
    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase * 0.9; // Aplica un descuento del 10% para precios en oferta
    }
}
