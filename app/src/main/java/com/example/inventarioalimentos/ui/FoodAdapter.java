package com.example.inventarioalimentos.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inventarioalimentos.R;
import com.example.inventarioalimentos.database.FoodItem;

import java.util.ArrayList;
import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.FoodViewHolder> {

    public interface OnFoodActionListener {
        void onEdit(FoodItem item);
        void onDelete(FoodItem item);
    }

    private final OnFoodActionListener listener;
    private final List<FoodItem> items = new ArrayList<>();

    public FoodAdapter(OnFoodActionListener listener) {
        this.listener = listener;
    }

    public void updateList(List<FoodItem> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_food, parent, false);
        return new FoodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class FoodViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvName;
        private final TextView tvQuantity;
        private final TextView tvExpiration;
        private final TextView tvCategory;
        private final ImageButton btnEdit;
        private final ImageButton btnDelete;

        FoodViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvFoodName);
            tvQuantity = itemView.findViewById(R.id.tvFoodQuantity);
            tvExpiration = itemView.findViewById(R.id.tvFoodExpiration);
            tvCategory = itemView.findViewById(R.id.tvFoodCategory);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        void bind(FoodItem item) {
            tvName.setText(item.getName());
            tvQuantity.setText("Cantidad: " + item.getQuantity());
            tvExpiration.setText("Vence: " + item.getExpirationDate());
            
            if (item.getCategory() != null && !item.getCategory().isEmpty()) {
                tvCategory.setText("Categoría: " + item.getCategory());
                tvCategory.setVisibility(View.VISIBLE);
            } else {
                tvCategory.setVisibility(View.GONE);
            }

            btnEdit.setOnClickListener(v -> listener.onEdit(item));
            btnDelete.setOnClickListener(v -> listener.onDelete(item));
        }
    }
}
