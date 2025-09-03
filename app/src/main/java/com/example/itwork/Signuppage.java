package com.example.itwork;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Signuppage extends AppCompatActivity {

    EditText name, username, password, confirmPassword;
    Button signupBtn, loginRedirectBtn;
    DatabaseHelper DB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signuppage);

        // Initialize
        name = findViewById(R.id.editName);
        username = findViewById(R.id.editEmail);
        password = findViewById(R.id.edit_text_id);
        confirmPassword = findViewById(R.id.open_search_view_edit_text);
        signupBtn = findViewById(R.id.button);
        loginRedirectBtn = findViewById(R.id.button2);
        DB = new DatabaseHelper(this);

        // Signup Button
        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = username.getText().toString().trim();
                String pass = password.getText().toString().trim();
                String repass = confirmPassword.getText().toString().trim();

                if (TextUtils.isEmpty(user) || TextUtils.isEmpty(pass) || TextUtils.isEmpty(repass)) {
                    Toast.makeText(Signuppage.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    if (pass.equals(repass)) {
                        Boolean checkUser = DB.checkusername(user);
                        if (!checkUser) {
                            Boolean insert = DB.insertData(user, pass);
                            if (insert) {
                                Toast.makeText(Signuppage.this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(getApplicationContext(), Loginpage.class);
                                startActivity(intent);
                                finish();
                            } else {
                                Toast.makeText(Signuppage.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(Signuppage.this, "User already exists! Please login", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(Signuppage.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        // Redirect to Login
        loginRedirectBtn.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), Loginpage.class);
            startActivity(intent);
            finish();
        });
    }
}