package com.example.tiendaemprendedor.negocio;

import android.content.Context;

import com.example.tiendaemprendedor.datos.DEmprendedor;

import java.util.ArrayList;
import java.util.HashMap;

public class NEmprendedor {
    private int idEmprendedor;
    private String nombrePersona;
    private String nombreEmpresa;
    private String telefono;
    private String ubicacion;
    private DEmprendedor dEmprendedor;
    public NEmprendedor(Context context){
        this.dEmprendedor = new DEmprendedor(context);
    }
    public NEmprendedor(int idEmprendedor, String nombrePersona, String nombreEmpresa, String telefono, String ubicacion) {
        this.idEmprendedor = idEmprendedor;
        this.nombrePersona = nombrePersona;
        this.nombreEmpresa = nombreEmpresa;
        this.telefono = telefono;
        this.ubicacion = ubicacion;
    }

    public int getIdEmprendedor() {
        return idEmprendedor;
    }

    public void setIdEmprendedor(int idEmprendedor) {
        this.idEmprendedor = idEmprendedor;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public DEmprendedor getdEmprendedor() {
        return dEmprendedor;
    }

    public void setdEmprendedor(DEmprendedor dEmprendedor) {
        this.dEmprendedor = dEmprendedor;
    }

    public boolean registrarEmprendedor(String nombrePersona, String nombreEmpresa, String telefono, String ubicacion) {
        setNombrePersona(nombrePersona);
        setNombreEmpresa(nombreEmpresa);
        setTelefono(telefono);
        setUbicacion(ubicacion);
        // Aquí se pueden agregar validaciones de negocio antes de guardar
        if (getNombrePersona() == null || getNombrePersona().trim().isEmpty()) {
            return false;
        }
        return dEmprendedor.registrarEmprendedor(getNombrePersona(), getNombreEmpresa(), getTelefono(), getUbicacion());
    }

    public HashMap<String, String> mostrarInformacionEmprendedor() {
        return dEmprendedor.informacionEmprendedor();
    }
}
