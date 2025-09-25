package com.example.tiendaemprendedor.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaemprendedor.R;

import java.util.ArrayList;
import java.util.HashMap;

public class CategoriaAdapter extends RecyclerView.Adapter<CategoriaAdapter.CategoriaViewHolder> {
    private ArrayList<HashMap<String, String>> categorias = new ArrayList<>();
    private OnCategoriaEditListener editListener;

    public CategoriaAdapter(ArrayList<HashMap<String, String>> categorias) {
        this.categorias = categorias;
    }

    @NonNull
    @Override
    public CategoriaAdapter.CategoriaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_categoria, parent, false);
        return new CategoriaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoriaAdapter.CategoriaViewHolder holder, int position) {
        HashMap<String, String> categoria = categorias.get(position);
        holder.tvIdCategoria.setText(categoria.get("idCategoria"));
        holder.tvNombreCategoria.setText(categoria.get("nombreCategoria"));
        holder.btnEditar.setOnClickListener(v -> {
            if (editListener != null) {
                editListener.onEditCategoria(categoria);
            }
        });
    }

    @Override
    public int getItemCount() {
        return categorias.size();
    }

    public void setOnSelectItemCategoria(OnCategoriaEditListener listener) {
        this.editListener = listener;
    }

    public interface OnCategoriaEditListener {
        void onEditCategoria(HashMap<String, String> categoria);
    }

    public class CategoriaViewHolder extends RecyclerView.ViewHolder {
        TextView tvIdCategoria, tvNombreCategoria;
        ImageButton btnEditar;
        public CategoriaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIdCategoria = itemView.findViewById(R.id.tvIdCategoria);
            tvNombreCategoria = itemView.findViewById(R.id.tvNombreCategoria);
            btnEditar = itemView.findViewById(R.id.btnEditar);
        }
    }
}
