package com.example.itwork;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Loginpage extends AppCompatActivity {

    EditText editUsername, editPassword;
    Button btnLogin;
    TextView forgotPassword;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_loginpage);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Bind UI elements
        editUsername = findViewById(R.id.editName); // Username field
        editPassword = findViewById(R.id.editEmail); // Password field
        btnLogin = findViewById(R.id.button); // "LOG IN" button
        forgotPassword = findViewById(R.id.textView5); // Forgot password text

        dbHelper = new DatabaseHelper(this);

        // Login button click
        btnLogin.setOnClickListener(v -> {
            String username = editUsername.getText().toString().trim();
            String password = editPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (checkUser(username, password)) {
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
                // TODO: Start next activity here
            } else {
                Toast.makeText(this, "INCORRECT PASSWORD", Toast.LENGTH_SHORT).show();
            }
        });

        // Forgot password click
        forgotPassword.setOnClickListener(v -> {
            String username = editUsername.getText().toString().trim();
            if (username.isEmpty()) {
                Toast.makeText(this, "Enter your username first", Toast.LENGTH_SHORT).show();
                return;
            }

            String storedPassword = getPasswordByUsername(username);
            if (storedPassword != null) {
                Toast.makeText(this, "Your Password: " + storedPassword, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Username not found", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Check if user exists with matching password
    private boolean checkUser(String username, String password) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT * FROM users WHERE username = ? AND password = ?";
        Cursor cursor = db.rawQuery(query, new String[]{username, password});

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Get password for forgot password
    private String getPasswordByUsername(String username) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT password FROM users WHERE username = ?";
        Cursor cursor = db.rawQuery(query, new String[]{username});

        if (cursor.moveToFirst()) {
            String pass = cursor.getString(0);
            cursor.close();
            return pass;
        }
        cursor.close();
        return null;
    }
}
