package com.example.tiendaemprendedor.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.tiendaemprendedor.R;
import java.util.ArrayList;
import java.util.HashMap;

public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteViewHolder> {
    private ArrayList<HashMap<String, String>> clientes = new ArrayList<>();
    private OnClienteEditListener editListener;

    public ClienteAdapter(ArrayList<HashMap<String, String>> clientes) {
        this.clientes = clientes;
    }

    @Override
    public ClienteViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
        View view = android.view.LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cliente, parent, false);
        return new ClienteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteViewHolder holder, int position) {
        HashMap<String, String> cliente = clientes.get(position);
        holder.codigo.setText(cliente.get("idCliente"));
        holder.nombre.setText(cliente.get("nombreCliente"));
        holder.btnEditar.setOnClickListener(v -> {
            if (editListener != null) {
                editListener.onEditCliente(cliente);
            }
        });
    }

    @Override
    public int getItemCount() {
        return clientes.size();
    }

    public void setOnSelectItemCliente(OnClienteEditListener listener) {
        this.editListener = listener;
    }

    public interface OnClienteEditListener {
        void onEditCliente(HashMap<String, String> cliente);
    }

    public static class ClienteViewHolder extends RecyclerView.ViewHolder {
        TextView nombre, codigo;
        ImageButton btnEditar;

        public ClienteViewHolder(View itemView) {
            super(itemView);
            codigo = itemView.findViewById(R.id.tvCodigo);
            nombre = itemView.findViewById(R.id.tvNombre);
            btnEditar = itemView.findViewById(R.id.btnEditar); // Inicializar btnEditar
        }
    }
}
