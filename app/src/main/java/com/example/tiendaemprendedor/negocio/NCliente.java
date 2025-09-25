package com.example.tiendaemprendedor.negocio;

import android.content.Context;

import com.example.tiendaemprendedor.datos.DCliente;
import com.example.tiendaemprendedor.models.Cliente;

import java.util.List;

public class NCliente {

    private DCliente dCliente;
    public NCliente(Context context){
        this.dCliente = new DCliente(context);
    }

    public boolean registrarCliente(Cliente cliente) {
        // Aquí se pueden agregar validaciones de negocio antes de guardar
        if (cliente.getNombre() == null || cliente.getNombre().trim().isEmpty()) {
            // Lógica de validación
            return false;
        }
        return dCliente.registrarCliente(cliente);
    }

    public boolean actualizarCliente(Cliente cliente) {
        // Aquí se pueden agregar validaciones de negocio antes de actualizar
        if (cliente.getIdCliente() <= 0) {
            // Lógica de validación
            return false;
        }
        return dCliente.modificarCliente(cliente);
    }

    public boolean eliminarCliente(int idCliente) {
        // Aquí se pueden agregar validaciones de negocio antes de eliminar
        if (idCliente <= 0) {
            // Lógica de validación
            return false;
        }
        return dCliente.eliminarCliente(idCliente);
    }

    public List<Cliente> listarClientes() {
        return dCliente.listarClientes();
    }
}
