package com.example.itwork;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class cart extends AppCompatActivity {

    private RecyclerView recyclerCart;
    private CartAdapter cartAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerCart = findViewById(R.id.recyclerCart);

        // Receive cart items from intent
        ArrayList<CartItem> cartItems =
                (ArrayList<CartItem>) getIntent().getSerializableExtra("cart_items");

        if (cartItems == null) {
            cartItems = new ArrayList<>(); // avoid null crash
        }

        // Setup RecyclerView
        recyclerCart.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(cartItems);
        recyclerCart.setAdapter(cartAdapter);
    }
}
