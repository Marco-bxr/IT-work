package com.example.itwork;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Realpage extends AppCompatActivity {

    // Quantities
    private int qtyA = 0; // Vanilla
    private int qtyB = 0; // Chocolate
    private int qtyC = 0; // Strawberry
    private int qtyD = 0; // Banana
    private int qtyE = 0; // Ember

    // Views
    private TextView tvQuantityA, tvQuantityB, tvQuantityC, tvQuantityD, tvQuantityE;
    private Button btnCheckout;
    private LinearLayout bottomCartBar;
    private TextView tvCartInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_realpage);

        // Vanilla (A)
        Button btnMinusA = findViewById(R.id.btnMinusA);
        Button btnPlusA = findViewById(R.id.btnPlusA);
        tvQuantityA = findViewById(R.id.tvQuantityA);

        // Chocolate (B)
        Button btnMinusB = findViewById(R.id.btnMinusB);
        Button btnPlusB = findViewById(R.id.btnPlusB);
        tvQuantityB = findViewById(R.id.tvQuantityB);

        // Strawberry (C)
        Button btnMinusC = findViewById(R.id.btnMinusC);
        Button btnPlusC = findViewById(R.id.btnPlusC);
        tvQuantityC = findViewById(R.id.tvQuantityC);

        // Banana (D)
        Button btnMinusD = findViewById(R.id.btnMinusD);
        Button btnPlusD = findViewById(R.id.btnPlusD);
        tvQuantityD = findViewById(R.id.tvQuantityD);

        // Ember (E)
        Button btnMinusE = findViewById(R.id.btnMinusE);
        Button btnPlusE = findViewById(R.id.btnPlusE);
        tvQuantityE = findViewById(R.id.tvQuantityE);

        // Bottom Cart Bar
        bottomCartBar = findViewById(R.id.bottomCartBar);
        tvCartInfo = findViewById(R.id.tvCartInfo);

        // Checkout Button
        btnCheckout = findViewById(R.id.btnCheckout);

        // Vanilla buttons
        btnMinusA.setOnClickListener(v -> {
            if (qtyA > 0) qtyA--;
            tvQuantityA.setText(String.valueOf(qtyA));
            updateCartBar();
        });
        btnPlusA.setOnClickListener(v -> {
            qtyA++;
            tvQuantityA.setText(String.valueOf(qtyA));
            updateCartBar();
        });

        // Chocolate buttons
        btnMinusB.setOnClickListener(v -> {
            if (qtyB > 0) qtyB--;
            tvQuantityB.setText(String.valueOf(qtyB));
            updateCartBar();
        });
        btnPlusB.setOnClickListener(v -> {
            qtyB++;
            tvQuantityB.setText(String.valueOf(qtyB));
            updateCartBar();
        });

        // Strawberry buttons
        btnMinusC.setOnClickListener(v -> {
            if (qtyC > 0) qtyC--;
            tvQuantityC.setText(String.valueOf(qtyC));
            updateCartBar();
        });
        btnPlusC.setOnClickListener(v -> {
            qtyC++;
            tvQuantityC.setText(String.valueOf(qtyC));
            updateCartBar();
        });

        // Banana buttons
        btnMinusD.setOnClickListener(v -> {
            if (qtyD > 0) qtyD--;
            tvQuantityD.setText(String.valueOf(qtyD));
            updateCartBar();
        });
        btnPlusD.setOnClickListener(v -> {
            qtyD++;
            tvQuantityD.setText(String.valueOf(qtyD));
            updateCartBar();
        });

        // Ember buttons
        btnMinusE.setOnClickListener(v -> {
            if (qtyE > 0) qtyE--;
            tvQuantityE.setText(String.valueOf(qtyE));
            updateCartBar();
        });
        btnPlusE.setOnClickListener(v -> {
            qtyE++;
            tvQuantityE.setText(String.valueOf(qtyE));
            updateCartBar();
        });

        // Checkout button logic
        btnCheckout.setOnClickListener(v -> {
            ArrayList<CartItem> cartItems = new ArrayList<>();

            if (qtyA > 0) cartItems.add(new CartItem("Vanilla", qtyA, 10));
            if (qtyB > 0) cartItems.add(new CartItem("Chocolate Cake", qtyB, 10));
            if (qtyC > 0) cartItems.add(new CartItem("Strawberry Cake", qtyC, 7));
            if (qtyD > 0) cartItems.add(new CartItem("Banana Cake", qtyD, 14));
            if (qtyE > 0) cartItems.add(new CartItem("Ember Cake", qtyE, 17));

            Intent intent = new Intent(Realpage.this, cart.class);
            intent.putExtra("cart_items", cartItems);
            startActivity(intent);
        });
    }

    private void updateCartBar() {
        int totalQty = qtyA + qtyB + qtyC + qtyD + qtyE;

        if (totalQty > 0) {
            bottomCartBar.setVisibility(View.VISIBLE);
            tvCartInfo.setText(totalQty + " items in cart");
        } else {
            bottomCartBar.setVisibility(View.GONE);
        }
    }
}
