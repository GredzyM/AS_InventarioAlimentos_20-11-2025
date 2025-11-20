package com.example.inventarioalimentos.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.inventarioalimentos.R;
import com.example.inventarioalimentos.database.FoodDbHelper;
import com.example.inventarioalimentos.database.FoodItem;
import com.example.inventarioalimentos.network.ApiClient;
import com.example.inventarioalimentos.network.OpenFoodFactsService;
import com.example.inventarioalimentos.network.OpenFoodFactsResponse;
import com.example.inventarioalimentos.network.Product;
import com.google.android.material.button.MaterialButton;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ApiSearchActivity extends AppCompatActivity {

    private EditText etBarcode;
    private MaterialButton btnSearch, btnSaveProduct;
    private ProgressBar progressBar;
    private TextView tvProductInfo;
    private ImageView ivProduct;
    private View productContainer;
    
    private Product currentProduct;
    private FoodDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_api_search);

        etBarcode = findViewById(R.id.etBarcode);
        btnSearch = findViewById(R.id.btnSearch);
        btnSaveProduct = findViewById(R.id.btnSaveProduct);
        progressBar = findViewById(R.id.progressBar);
        tvProductInfo = findViewById(R.id.tvProductInfo);
        ivProduct = findViewById(R.id.ivProduct);
        productContainer = findViewById(R.id.productContainer);

        dbHelper = new FoodDbHelper(this);
        
        productContainer.setVisibility(View.GONE);
        btnSaveProduct.setEnabled(false);

        btnSearch.setOnClickListener(v -> searchProduct());
        btnSaveProduct.setOnClickListener(v -> saveProduct());
    }

    private void searchProduct() {
        String barcode = etBarcode.getText().toString().trim();
        
        if (TextUtils.isEmpty(barcode)) {
            Toast.makeText(this, "Ingrese un código de barras", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnSearch.setEnabled(false);
        productContainer.setVisibility(View.VISIBLE);
        btnSaveProduct.setEnabled(false);
        currentProduct = null;

        OpenFoodFactsService service = ApiClient.getOpenFoodFactsService();
        Call<OpenFoodFactsResponse> call = service.getProduct(barcode);

        call.enqueue(new Callback<OpenFoodFactsResponse>() {
            @Override
            public void onResponse(Call<OpenFoodFactsResponse> call, Response<OpenFoodFactsResponse> response) {
                progressBar.setVisibility(View.GONE);
                btnSearch.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    Product product = response.body().getProduct();
                    
                    if (product != null && product.getProductName() != null && !product.getProductName().isEmpty()) {
                        currentProduct = product;
                        displayProductInfo(product);
                        btnSaveProduct.setEnabled(true);
                        Toast.makeText(ApiSearchActivity.this, "Producto encontrado", Toast.LENGTH_SHORT).show();
                    } else {
                        tvProductInfo.setText("Producto no encontrado en la base de datos");
                        ivProduct.setVisibility(View.GONE);
                        btnSaveProduct.setEnabled(false);
                    }
                } else {
                    tvProductInfo.setText("Error: No se pudo obtener el producto");
                    ivProduct.setVisibility(View.GONE);
                    btnSaveProduct.setEnabled(false);
                }
            }

            @Override
            public void onFailure(Call<OpenFoodFactsResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnSearch.setEnabled(true);
                tvProductInfo.setText("Error de conexión: " + t.getMessage());
                ivProduct.setVisibility(View.GONE);
                btnSaveProduct.setEnabled(false);
                Toast.makeText(ApiSearchActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayProductInfo(Product product) {
        StringBuilder info = new StringBuilder();
        info.append("Nombre: ").append(product.getProductName() != null ? product.getProductName() : "N/A").append("\n\n");
        
        if (product.getBrands() != null && !product.getBrands().isEmpty()) {
            info.append("Marcas: ").append(product.getBrands()).append("\n");
        }
        
        if (product.getCode() != null && !product.getCode().isEmpty()) {
            info.append("Código: ").append(product.getCode()).append("\n");
        }
        
        if (product.getNovaGroup() != null) {
            info.append("NOVA: ").append(product.getNovaGroup()).append("\n");
        }
        
        if (product.getIngredientsText() != null && !product.getIngredientsText().isEmpty()) {
            info.append("\nIngredientes:\n").append(product.getIngredientsText()).append("\n");
        }
        
        if (product.getNutriments() != null) {
            info.append("\nNutrientes (por 100g):\n");
            if (product.getNutriments().getEnergyKcal() != null) {
                info.append("• Calorías: ").append(product.getNutriments().getEnergyKcal()).append(" kcal\n");
            }
            if (product.getNutriments().getProteins() != null) {
                info.append("• Proteínas: ").append(product.getNutriments().getProteins()).append(" g\n");
            }
            if (product.getNutriments().getFat() != null) {
                info.append("• Grasas: ").append(product.getNutriments().getFat()).append(" g\n");
            }
            if (product.getNutriments().getCarbohydrates() != null) {
                info.append("• Carbohidratos: ").append(product.getNutriments().getCarbohydrates()).append(" g\n");
            }
            if (product.getNutriments().getSugars() != null) {
                info.append("• Azúcares: ").append(product.getNutriments().getSugars()).append(" g\n");
            }
        }

        tvProductInfo.setText(info.toString());

        if (product.getImageUrl() != null && !product.getImageUrl().isEmpty()) {
            loadImage(product.getImageUrl());
        } else {
            ivProduct.setVisibility(View.GONE);
        }
    }

    private void loadImage(String imageUrl) {
        new Thread(() -> {
            try {
                URL url = new URL(imageUrl);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setDoInput(true);
                connection.connect();
                InputStream input = connection.getInputStream();
                Bitmap bitmap = BitmapFactory.decodeStream(input);
                
                runOnUiThread(() -> {
                    ivProduct.setImageBitmap(bitmap);
                    ivProduct.setVisibility(View.VISIBLE);
                });
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> ivProduct.setVisibility(View.GONE));
            }
        }).start();
    }

    private void saveProduct() {
        if (currentProduct == null) {
            Toast.makeText(this, "Busque un producto primero", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            String productName = currentProduct.getProductName() != null ? currentProduct.getProductName() : "Producto sin nombre";
            int quantity = 1;
            SimpleDateFormat sdf = new SimpleDateFormat("yy-MM-dd", Locale.getDefault());
            String expiration = sdf.format(new Date(System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000)));
            String category = currentProduct.getBrands() != null ? currentProduct.getBrands() : "";

            FoodItem item = new FoodItem(productName, quantity, expiration, category);
            long newId = dbHelper.insertFood(item);
            
            if (newId > 0) {
                Toast.makeText(this, "Producto guardado en inventario", Toast.LENGTH_SHORT).show();
                etBarcode.setText("");
                productContainer.setVisibility(View.GONE);
                btnSaveProduct.setEnabled(false);
                currentProduct = null;
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error al guardar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

}
