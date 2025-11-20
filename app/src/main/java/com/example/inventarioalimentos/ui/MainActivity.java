package com.example.inventarioalimentos.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inventarioalimentos.R;
import com.example.inventarioalimentos.database.FoodDbHelper;
import com.example.inventarioalimentos.database.FoodItem;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity implements FoodAdapter.OnFoodActionListener {

    private RecyclerView recyclerFoods;
    private FoodAdapter adapter;
    private FoodDbHelper dbHelper;
    private FloatingActionButton fabAdd;
    private MaterialButton btnSearchApi;
    
    private long editingFoodId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerFoods = findViewById(R.id.recyclerFoods);
        fabAdd = findViewById(R.id.fabAdd);
        btnSearchApi = findViewById(R.id.btnSearchApi);

        dbHelper = new FoodDbHelper(this);
        adapter = new FoodAdapter(this);
        
        recyclerFoods.setLayoutManager(new LinearLayoutManager(this));
        recyclerFoods.setAdapter(adapter);

        loadFoods();

        fabAdd.setOnClickListener(v -> showAddEditDialog(null));
        btnSearchApi.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ApiSearchActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFoods();
    }

    private void loadFoods() {
        List<FoodItem> foods = dbHelper.getAllFoods();
        adapter.updateList(foods);
    }

    private void showAddEditDialog(FoodItem item) {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_edit, null);
        
        EditText etName = dialogView.findViewById(R.id.etName);
        EditText etQuantity = dialogView.findViewById(R.id.etQuantity);
        EditText etExpiration = dialogView.findViewById(R.id.etExpiration);
        EditText etCategory = dialogView.findViewById(R.id.etCategory);

        String dialogTitle = "Agregar Alimento";
        if (item != null) {
            dialogTitle = "Editar Alimento";
            editingFoodId = item.getId();
            etName.setText(item.getName());
            etQuantity.setText(String.valueOf(item.getQuantity()));
            etExpiration.setText(item.getExpirationDate());
            etCategory.setText(item.getCategory() != null ? item.getCategory() : "");
        } else {
            editingFoodId = -1;
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(dialogTitle)
                .setView(dialogView)
                .setPositiveButton("Guardar", (d, which) -> {
                    String name = etName.getText().toString().trim();
                    String quantityStr = etQuantity.getText().toString().trim();
                    String expiration = etExpiration.getText().toString().trim();
                    String category = etCategory.getText().toString().trim();

                    if (TextUtils.isEmpty(name) || TextUtils.isEmpty(quantityStr) || TextUtils.isEmpty(expiration)) {
                        Toast.makeText(this, "Complete todos los campos obligatorios", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    try {
                        int quantity = Integer.parseInt(quantityStr);
                        FoodItem foodItem = new FoodItem(name, quantity, expiration, category);
                        
                        if (editingFoodId > 0) {
                            foodItem.setId(editingFoodId);
                            int rows = dbHelper.updateFood(foodItem);
                            if (rows > 0) {
                                Toast.makeText(this, "Alimento actualizado", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            long newId = dbHelper.insertFood(foodItem);
                            if (newId > 0) {
                                Toast.makeText(this, "Alimento guardado", Toast.LENGTH_SHORT).show();
                            }
                        }
                        loadFoods();
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "La cantidad debe ser un número", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .create();

        dialog.show();
    }

    @Override
    public void onEdit(FoodItem item) {
        showAddEditDialog(item);
    }

    @Override
    public void onDelete(FoodItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar")
                .setMessage("¿Eliminar \"" + item.getName() + "\"?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    int rows = dbHelper.deleteFood(item.getId());
                    if (rows > 0) {
                        Toast.makeText(this, "Alimento eliminado", Toast.LENGTH_SHORT).show();
                        loadFoods();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
