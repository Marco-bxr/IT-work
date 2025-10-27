package com.example.itwork;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Realpage extends AppCompatActivity {

    // Quantities
    private int qty = 0, qtyA = 0, qtyB = 0, qtyC = 0, qtyD = 0, qtyE = 0;

    // Views
    private TextView tvQuantity, tvQuantityA, tvQuantityB, tvQuantityC, tvQuantityD, tvQuantityE;
    private LinearLayout bottomCartBar;
    private TextView tvCartInfo;
    private Button btnCheckout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_realpage);

        // 🔹 Vanilla
        ImageButton btnMinus = findViewById(R.id.btnMinus);
        ImageButton btnPlus = findViewById(R.id.btnPlus);
        tvQuantity = findViewById(R.id.tvQuantity);

        // 🔹 Chocolate
        ImageButton btnMinusA = findViewById(R.id.btnMinusA);
        ImageButton btnPlusA = findViewById(R.id.btnPlusA);
        tvQuantityA = findViewById(R.id.tvQuantityA);

        // 🔹 Banana
        ImageButton btnMinusB = findViewById(R.id.btnMinusB);
        ImageButton btnPlusB = findViewById(R.id.btnPlusB);
        tvQuantityB = findViewById(R.id.tvQuantityB);

        // 🔹 Strawberry
        ImageButton btnMinusC = findViewById(R.id.btnMinusC);
        ImageButton btnPlusC = findViewById(R.id.btnPlusC);
        tvQuantityC = findViewById(R.id.tvQuantityC);

        // 🔹 Ember
        ImageButton btnMinusD = findViewById(R.id.btnMinusD);
        ImageButton btnPlusD = findViewById(R.id.btnPlusD);
        tvQuantityD = findViewById(R.id.tvQuantityD);

        // 🔹 Birthday
        ImageButton btnMinusE = findViewById(R.id.btnMinusE);
        ImageButton btnPlusE = findViewById(R.id.btnPlusE);
        tvQuantityE = findViewById(R.id.tvQuantityE);

        // Bottom Cart
        bottomCartBar = findViewById(R.id.bottomCartBar);
        tvCartInfo = findViewById(R.id.tvCartInfo);
        btnCheckout = findViewById(R.id.btnCheckout);

        // 🧮 Vanilla
        btnMinus.setOnClickListener(v -> updateQuantity(--qty, tvQuantity));
        btnPlus.setOnClickListener(v -> updateQuantity(++qty, tvQuantity));

        // 🧮 Chocolate
        btnMinusA.setOnClickListener(v -> updateQuantity(--qtyA, tvQuantityA));
        btnPlusA.setOnClickListener(v -> updateQuantity(++qtyA, tvQuantityA));

        // 🧮 Banana
        btnMinusB.setOnClickListener(v -> updateQuantity(--qtyB, tvQuantityB));
        btnPlusB.setOnClickListener(v -> updateQuantity(++qtyB, tvQuantityB));

        // 🧮 Strawberry
        btnMinusC.setOnClickListener(v -> updateQuantity(--qtyC, tvQuantityC));
        btnPlusC.setOnClickListener(v -> updateQuantity(++qtyC, tvQuantityC));

        // 🧮 Ember
        btnMinusD.setOnClickListener(v -> updateQuantity(--qtyD, tvQuantityD));
        btnPlusD.setOnClickListener(v -> updateQuantity(++qtyD, tvQuantityD));

        // 🧮 Birthday
        btnMinusE.setOnClickListener(v -> updateQuantity(--qtyE, tvQuantityE));
        btnPlusE.setOnClickListener(v -> updateQuantity(++qtyE, tvQuantityE));

        // 🛒 Checkout
        btnCheckout.setOnClickListener(v -> {
            ArrayList<CartItem> cartItems = new ArrayList<>();
            if (qty > 0) cartItems.add(new CartItem("Vanilla", qty, 10));
            if (qtyA > 0) cartItems.add(new CartItem("Chocolate Cake", qtyA, 10));
            if (qtyB > 0) cartItems.add(new CartItem("Strawberry Cake", qtyB, 7));
            if (qtyC > 0) cartItems.add(new CartItem("Banana Cake", qtyC, 14));
            if (qtyD > 0) cartItems.add(new CartItem("Ember Cake", qtyD, 17));
            if (qtyE > 0) cartItems.add(new CartItem("Birthday Cake", qtyE, 15));

            Intent intent = new Intent(Realpage.this, Cart.class);
            intent.putExtra("cart_items", cartItems);
            startActivity(intent);
        });
    }

    private void updateQuantity(int value, TextView textView) {
        if (value < 0) value = 0;
        textView.setText(String.valueOf(value));
        updateCartBar();
    }

    private void updateCartBar() {
        int totalQty = qty + qtyA + qtyB + qtyC + qtyD + qtyE;
        if (totalQty > 0) {
            bottomCartBar.setVisibility(View.VISIBLE);
            tvCartInfo.setText(totalQty + " items in cart");
        } else {
            bottomCartBar.setVisibility(View.GONE);
        }
    }
}
