package com.example.practice10;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayList<Product> productList = new ArrayList<>();
        productList.add(new Product("Яблоки", "шт"));
        productList.add(new Product("Молоко", "л"));
        productList.add(new Product("Хлеб", "шт"));

        ProductAdapter adapter = new ProductAdapter(this, R.layout.list_item, productList);
        android.widget.ListView listView = findViewById(R.id.listView);
        listView.setAdapter(adapter);
    }
}