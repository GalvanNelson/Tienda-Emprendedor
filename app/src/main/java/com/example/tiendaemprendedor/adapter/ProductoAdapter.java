package com.example.tiendaemprendedor.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaemprendedor.R;

import java.util.ArrayList;
import java.util.HashMap;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {
    private ArrayList<HashMap<String, String>> productos = new ArrayList<>();
    private ProductoAdapter.OnProductoEditListener editListener;

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull android.view.ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProductoViewHolder holder, int position) {
        HashMap<String, String> producto = productos.get(position);
        holder.tvIdProducto.setText("codigo: " + producto.get("idProducto"));
        holder.tvNombreProducto.setText("nombre: " + producto.get("nombreProducto"));
        holder.tvPrecio.setText("precio normal: " + producto.get("precio") + " Bs.");
        // Nuevos precios si están disponibles
        String precioOferta = producto.get("precioOferta");
        String precioMayorista = producto.get("precioMayorista");
        holder.tvPrecioOferta.setText("precio oferta: " + (precioOferta != null ? precioOferta + " Bs. -10%" : "N/D"));
        holder.tvPrecioMayorista.setText("precio mayorista: " + (precioMayorista != null ? precioMayorista + " Bs. -20%" : "N/D"));
        holder.tvStock.setText("stock: " + producto.get("stock"));
        holder.tvNombreCategoria.setText("categoria: " + producto.get("nombreCategoria"));
        holder.btnEditar.setOnClickListener(v -> {
            if (editListener != null) {
                editListener.onEditProducto(producto);
            }
        });
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    public void setOnSelectItemProducto(ProductoAdapter.OnProductoEditListener listener) {
        this.editListener = listener;
    }

    public void setProductos(ArrayList<HashMap<String, String>> productos) {
        this.productos = productos;
        notifyDataSetChanged();
    }

    public interface OnProductoEditListener {
        void onEditProducto(HashMap<String, String> producto);
    }

    public static class ProductoViewHolder extends RecyclerView.ViewHolder {
        TextView tvIdProducto, tvNombreProducto, tvPrecio, tvPrecioOferta, tvPrecioMayorista, tvStock, tvNombreCategoria;
        ImageButton btnEditar;
        public ProductoViewHolder(android.view.View itemView) {
            super(itemView);
            tvIdProducto = itemView.findViewById(R.id.tvIdProducto);
            tvNombreProducto = itemView.findViewById(R.id.tvNombreProducto);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            tvPrecioOferta = itemView.findViewById(R.id.tvPrecioOferta);
            tvPrecioMayorista = itemView.findViewById(R.id.tvPrecioMayorista);
            tvStock = itemView.findViewById(R.id.tvStock);
            tvNombreCategoria = itemView.findViewById(R.id.tvNombreCategoria);
            btnEditar = itemView.findViewById(R.id.btnEditar);
        }
    }
}
