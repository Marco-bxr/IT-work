package com.example.itwork;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnLogin, btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnLogin = findViewById(R.id.button);  // LOG IN buttondrtgr
        btnSignup = findViewById(R.id.btnOrder); // SIGN UP button

        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Loginpage.class);
            startActivity(intent);
        });

        btnSignup.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Signuppage.class);
            startActivity(intent);
        });
    }
}
