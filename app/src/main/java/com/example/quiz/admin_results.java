package com.example.quiz;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class admin_results extends AppCompatActivity {
    private TableLayout tableLayout;
    private Dbhelper dbhelper;
    Button exit , view1;
    private boolean isTableVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_results);

        tableLayout = findViewById(R.id.adr);
        dbhelper = new Dbhelper(this);
        exit = findViewById(R.id.tb11);
        view1 = findViewById(R.id.adr2);
        tableLayout.setVisibility(View.GONE);
        view1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isTableVisible) {
                    loadAdminResults(); // Load and show the results table
                    tableLayout.setVisibility(View.VISIBLE);
                    isTableVisible = true;
                }
            }
        });

        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(admin_results.this, MainActivity.class);
                intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // clears back stack
                startActivity(intent1);
            }
        });

    }

    private void loadAdminResults() {
        Cursor cursor = dbhelper.getAllQuizSummaries();

        if (cursor == null || cursor.getCount() == 0) {
            Toast.makeText(this, "No quiz summaries found", Toast.LENGTH_SHORT).show();
            return;
        }

        tableLayout.removeAllViews();

        // Header row
        TableRow headerRow = new TableRow(this);
        headerRow.setPadding(16, 16, 16, 16);

        String[] headers = {"Username", "Total Qs", "Correct", "Score (%)"};

        for (String title : headers) {
            TextView header = new TextView(this);
            header.setText(title);
            header.setTextSize(18);
            header.setPadding(32, 16, 32, 16);
            header.setGravity(Gravity.CENTER);
            header.setTypeface(null, android.graphics.Typeface.BOLD);
            headerRow.addView(header);
        }

        tableLayout.addView(headerRow);

        // Data rows
        while (cursor.moveToNext()) {
            String username = cursor.getString(0);
            int totalQs = cursor.getInt(1);
            int correct = cursor.getInt(2);
            int score = cursor.getInt(3);

            TableRow row = new TableRow(this);

            TextView usernameTV = new TextView(this);
            usernameTV.setText(username);
            usernameTV.setGravity(Gravity.CENTER);
            usernameTV.setPadding(32, 16, 32, 16);

            TextView totalQsTV = new TextView(this);
            totalQsTV.setText(String.valueOf(totalQs));
            totalQsTV.setGravity(Gravity.CENTER);
            totalQsTV.setPadding(32, 16, 32, 16);

            TextView correctTV = new TextView(this);
            correctTV.setText(String.valueOf(correct));
            correctTV.setGravity(Gravity.CENTER);
            correctTV.setPadding(32, 16, 32, 16);

            TextView scoreTV = new TextView(this);
            scoreTV.setText(score + " %");
            scoreTV.setGravity(Gravity.CENTER);
            scoreTV.setPadding(32, 16, 32, 16);

            row.addView(usernameTV);
            row.addView(totalQsTV);
            row.addView(correctTV);
            row.addView(scoreTV);

            tableLayout.addView(row);
        }

        cursor.close();
    }
}


