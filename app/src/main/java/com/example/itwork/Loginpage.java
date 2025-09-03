package com.example.itwork;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Loginpage extends AppCompatActivity {

    EditText username, password;
    Button loginBtn, signupRedirectBtn;
    DatabaseHelper DB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginpage);

        // Initialize
        username = findViewById(R.id.editName);
        password = findViewById(R.id.editEmail);
        loginBtn = findViewById(R.id.button);
        signupRedirectBtn = findViewById(R.id.button2);
        DB = new DatabaseHelper(this);

        // Login Button
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = username.getText().toString().trim();
                String pass = password.getText().toString().trim();

                if (TextUtils.isEmpty(user) || TextUtils.isEmpty(pass)) {
                    Toast.makeText(Loginpage.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    Boolean checkuserpass = DB.checkusernamepassword(user, pass);
                    if (checkuserpass) {
                        Toast.makeText(Loginpage.this, "Login Successful", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getApplicationContext(), Realpage.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(Loginpage.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        // Redirect to Signup
        signupRedirectBtn.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), Signuppage.class);
            startActivity(intent);
            finish();
        });
    }
}