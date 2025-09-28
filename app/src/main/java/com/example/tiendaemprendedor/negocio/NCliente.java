package com.example.tiendaemprendedor.negocio;
import android.content.Context;
import com.example.tiendaemprendedor.datos.DCliente;
import java.util.ArrayList;
import java.util.HashMap;

public class NCliente {
    private int idCliente;
    private String nombreCliente;
    private String telefono;
    private String email;
    private String direccion;
    private DCliente dCliente;
    private NCliente nCliente;
    public NCliente(Context context){
        this.dCliente = new DCliente(context);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public DCliente getdCliente() {
        return dCliente;
    }

    public void setdCliente(DCliente dCliente) {
        this.dCliente = dCliente;
    }

    public NCliente getnCliente() {
        return nCliente;
    }

    public void setnCliente(NCliente nCliente) {
        this.nCliente = nCliente;
    }

    public boolean registrarCliente(String nombreCliente, String telefono, String email, String direccion){
        setNombreCliente(nombreCliente);
        setEmail(email);
        setTelefono(telefono);
        setDireccion(direccion);
        return this.dCliente.registrarCliente(getNombreCliente(), getTelefono(), getEmail(), getDireccion());
    }

    public boolean actualizarCliente(int idCliente, String nombreCliente, String telefono, String email, String direccion){
        setIdCliente(idCliente);
        setNombreCliente(nombreCliente);
        setTelefono(telefono);
        setEmail(email);
        setDireccion(direccion);
        return this.dCliente.actualizarCliente(getIdCliente(), getNombreCliente(), getTelefono(), getEmail(), getDireccion());
    }

    public boolean eliminarCliente(int idCliente){
        setIdCliente(idCliente);
        if(getIdCliente() <= 0){
            return false;
        } else {
            return this.dCliente.eliminarCliente(getIdCliente());
        }
    }
    public ArrayList<HashMap<String, String>> listarClientes(){
        return this.dCliente.listarClientes();
    }
}
