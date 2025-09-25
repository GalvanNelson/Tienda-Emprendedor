package com.example.tiendaemprendedor.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaemprendedor.R;
import com.example.tiendaemprendedor.models.Cliente;
import com.example.tiendaemprendedor.presentacion.PCliente;

import java.util.List;

public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteViewHolder> {
    private List<Cliente> clientes;
    private OnClienteEditListener editListener;

    public interface OnClienteEditListener {
        void onClienteEdit(Cliente cliente);
    }

    public ClienteAdapter(List<Cliente> clientes, OnClienteEditListener editListener) {
        this.clientes = clientes;
        this.editListener = editListener;
    }

    @Override
    public ClienteViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
        View view = android.view.LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cliente, parent, false);
        return new ClienteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteViewHolder holder, int position) {
        Cliente cliente = clientes.get(position);
        holder.nombre.setText(cliente.getNombre());
        holder.codigo.setText(String.valueOf(cliente.getIdCliente()));

        // Configurar los botones de editar y eliminar
        holder.btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (editListener != null) {
                    editListener.onClienteEdit(cliente);
                }
            }
        });
        holder.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                android.widget.Toast.makeText(v.getContext(), "Eliminar presionado", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return clientes.size();
    }

    public static class ClienteViewHolder extends RecyclerView.ViewHolder {
        TextView nombre, codigo;
        ImageButton btnEditar, btnEliminar;

        public ClienteViewHolder(View itemView) {
            super(itemView);
            codigo = itemView.findViewById(R.id.tvCodigo);
            nombre = itemView.findViewById(R.id.tvNombre);
            btnEditar = itemView.findViewById(R.id.btnEditar); // Inicializar btnEditar
            btnEliminar = itemView.findViewById(R.id.btnEliminar); // Inicializar btnEliminar
        }
    }
}
