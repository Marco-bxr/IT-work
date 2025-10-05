package com.example.itwork;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class Cart extends AppCompatActivity {

    private RecyclerView recyclerCart;
    private CartAdapter cartAdapter;
    private TextView tvTotalAmount;
    private Button btnPayment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);  // ✅ correctly linked to activity_cart.xml

        recyclerCart = findViewById(R.id.recyclerCart);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        btnPayment = findViewById(R.id.btnPayment);

        // ✅ Safely receive cart items
        ArrayList<CartItem> cartItems =
                (ArrayList<CartItem>) getIntent().getSerializableExtra("cart_items");

        if (cartItems == null) {
            cartItems = new ArrayList<>();
        }

        // ✅ Setup RecyclerView
        recyclerCart.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(cartItems);
        recyclerCart.setAdapter(cartAdapter);

        // ✅ Show total amount
        double totalAmount = cartAdapter.getCartTotal();
        tvTotalAmount.setText("Total: $" + totalAmount);

        // ✅ Payment button action
        btnPayment.setOnClickListener(v -> {
            Intent intent = new Intent(Cart.this, Payment.class);
            intent.putExtra("total_amount", totalAmount);
            startActivity(intent);
        });
    }
}
