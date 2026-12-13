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

public class admin extends AppCompatActivity {

   private EditText nm, ps;
    private Button bt,exit;
    private Dbhelper dbhelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        nm = findViewById(R.id.hd2);
        ps = findViewById(R.id.hd3);
        bt = findViewById(R.id.hd4);
        exit = findViewById(R.id.hd5);

        dbhelper = new Dbhelper(this);

        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = nm.getText().toString().trim();
                String password = ps.getText().toString().trim();

                if (username.isEmpty()) {
                    nm.setError("Username cannot be empty");
                    return;
                }

                if (password.isEmpty()) {
                    ps.setError("Password cannot be empty");
                    return;
                }

                if (dbhelper.validateAdmin(username, password)) {
                    Toast.makeText(admin.this, "Admin login successful", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(admin.this, admin_results.class); // Ensure AdminResults exists
                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(admin.this, "Invalid admin credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });
        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent =
                        new Intent(
                                admin.this,
                                MainActivity.class);

                startActivity(intent);

                finish();
            }
        });
    }
}
