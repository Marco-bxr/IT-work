package com.example.itwork;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Signuppage extends AppCompatActivity {

    EditText editName, editUsername, editPassword, editConfirmPassword;
    Button btnSignup;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signuppage);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Bind UI
        editName = findViewById(R.id.editName);
        editUsername = findViewById(R.id.editEmail); // Username field in your XML
        editPassword = findViewById(R.id.edit_text_id); // Password field in XML
        editConfirmPassword = findViewById(R.id.open_search_view_edit_text); // Confirm Password
        btnSignup = findViewById(R.id.button); // "LOG IN" button in XML (should rename to Sign Up)


        dbHelper = new DatabaseHelper(this);

        btnSignup.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String username = editUsername.getText().toString().trim();
            String password = editPassword.getText().toString().trim();
            String confirmPassword = editConfirmPassword.getText().toString().trim();

            if (name.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put("name", name);
            values.put("username", username);
            values.put("password", password);

            long result = db.insert("users", null, values);
            if (result != -1) {
                Toast.makeText(this, "Sign Up Successful!", Toast.LENGTH_SHORT).show();
                finish(); // Close signup page
            } else {
                Toast.makeText(this, "Error saving user", Toast.LENGTH_SHORT).show();
            }
        });

        btnSignup.setOnClickListener(v -> {
            Intent intent = new Intent(Signuppage.this, Loginpage.class);
            startActivity(intent);
        });
    }
}
