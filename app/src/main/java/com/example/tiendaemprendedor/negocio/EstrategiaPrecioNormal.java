package com.example.tiendaemprendedor.negocio;

public class EstrategiaPrecioNormal implements IEstrategiaPrecio{
    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase;
    }
}
