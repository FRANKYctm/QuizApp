package com.example.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class register extends AppCompatActivity {
    private EditText editTextUsername, editTextPassword;
    private Button buttonRegister,out1;
    private Dbhelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editTextUsername = findViewById(R.id.reg2);
        editTextPassword = findViewById(R.id.reg3);
        buttonRegister = findViewById(R.id.reg4);
        out1 = findViewById(R.id.reg5);

        // Initialize database helper
        dbHelper = new Dbhelper(this);

        out1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(register.this, MainActivity.class);
                startActivity(intent1);

            }
        });

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editTextUsername.getText().toString();
                String password = editTextPassword.getText().toString();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(register.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (dbHelper.isUsernameTaken(username)) {
                    Toast.makeText(register.this, "Username already exists. Choose another.", Toast.LENGTH_SHORT).show();
                    return;
                }


                if (!isStrongPassword(password)) {
                    editTextPassword.setError("Password must be at least 8 characters long and include uppercase, lowercase, number, and special character.");
                    return;
                }

                // Insert data into database
                long result = dbHelper.insertUser(username, password);

                // Show toast based on result
                if (result != -1) {
                    Toast.makeText(register.this, "Registration successful", Toast.LENGTH_SHORT).show();
                    Intent intent1 = new Intent(register.this, MainActivity.class);
                    startActivity(intent1);
                } else {
                    Toast.makeText(register.this, "Registration failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private boolean isStrongPassword(String password) {
        return password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$");
    }

}
