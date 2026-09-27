package com.example.quiz;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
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

public class MainActivity extends AppCompatActivity {

    private EditText usernm,pass;
    private TextView anim,signup,admin,log;
    //private Button log;
    private Dbhelper dbhelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        usernm = findViewById(R.id.ed1);
        pass = findViewById(R.id.ed2);
        log = findViewById(R.id.go);
        anim = findViewById(R.id.tv2);
        signup = findViewById(R.id.bt2);
        admin = findViewById(R.id.bt3);

        dbhelper = new Dbhelper(this);

        log.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = usernm.getText().toString().trim();
                String password = pass.getText().toString().trim();

                if (username.isEmpty()) {
                    usernm.setError("Username cannot be empty");
                    return;
                }

                if (password.isEmpty()) {
                    pass.setError("Password cannot be empty");
                    return;
                }

                if (dbhelper.validateUser(username, password)) {
                    // Log out all users first, then mark this user as logged in
                    dbhelper.logoutAllUsers();
                    dbhelper.loginUser(username);

                    Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();

                    Intent i11 = new Intent(MainActivity.this, menu.class);
                    startActivity(i11);
                    finish();

                } else {
                    Toast.makeText(MainActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });
        admin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent admin = new Intent(MainActivity.this,com.example.quiz.admin.class);
                startActivity(admin);
            }
        });
       signup.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               Intent register = new Intent(MainActivity.this,com.example.quiz.register.class);
               startActivity(register);
           }
       });
    }

    private boolean isUsernameExists(String username) {
        Cursor cursor = null;
        try {
            cursor = dbhelper.getReadableDatabase().rawQuery(
                    "SELECT * FROM users WHERE username = ?",
                    new String[]{username}
            );

            return cursor.moveToFirst(); // Returns true if the username exists
        } catch (Exception e) {
            Log.e("LoginActivity", "Database error: " + e.getMessage());
            return false;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private boolean isPasswordCorrect(String username, String password) {
        Cursor cursor = null;
        try {
            cursor = dbhelper.getReadableDatabase().rawQuery(
                    "SELECT * FROM users WHERE username = ? AND password = ?",
                    new String[]{username, password}
            );

            return cursor.moveToFirst(); // Returns true if username & password match
        } catch (Exception e) {
            Log.e("LoginActivity", "Database error: " + e.getMessage());
            return false;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
