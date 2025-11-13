package com.example.tiendaemprendedor.negocio;

public class EstrategiaPrecioMayorista implements IEstrategiaPrecio{
    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase * 0.8; // Aplica un descuento del 20% para precios mayoristas
    }
}
