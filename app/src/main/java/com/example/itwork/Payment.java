package com.example.itwork;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Payment extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ✅ Get total amount passed from Cart.java
        double totalAmount = getIntent().getDoubleExtra("total_amount", 0);

        // ✅ Display total amount
        TextView tvPaymentTotal = findViewById(R.id.tvPaymentTotal);
        tvPaymentTotal.setText("Total Amount: $" + totalAmount);

        // ✅ ORDER button → go to Realpage
        Button btnOrder = findViewById(R.id.btnSignup);
        btnOrder.setOnClickListener(v -> {
            Intent intent = new Intent(Payment.this, Realpage.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish(); // Close payment screen
        });
    }
}
