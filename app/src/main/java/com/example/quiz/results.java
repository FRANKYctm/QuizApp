package com.example.quiz;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class results extends AppCompatActivity {

    private TableLayout tableLayout;
    private Button ex1;
    private Dbhelper dbhelper;
    private TextView feedbackText,scoreLabel,levelLabel,predictionLabel;
    private ProgressBar resultProgress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_results);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tableLayout = findViewById(R.id.tb);
        dbhelper = new Dbhelper(this);
        ex1 = findViewById(R.id.tb11);
        feedbackText = findViewById(R.id.feedback);
        resultProgress = findViewById(R.id.resultProgress);

        scoreLabel = findViewById(R.id.scoreLabel);

        levelLabel = findViewById(R.id.levelLabel);
        predictionLabel = findViewById(R.id.predictionLabel);
        String feedback =
                getIntent().getStringExtra("feedback");

        if(feedback != null)
        {
            feedbackText.setText(feedback);
        }

        ex1.setOnClickListener(v -> {
            Intent i3 = new Intent(results.this, menu.class);
            startActivity(i3);
        });

        loadResults();
    }

    private void loadResults() {
        Cursor cursor = dbhelper.getResultsForLoggedInUser();

        if (cursor == null || cursor.getCount() == 0) {
            Toast.makeText(this, "No results found for logged-in user", Toast.LENGTH_SHORT).show();
            return;
        }

        tableLayout.removeAllViews();

        // Header
        TableRow headerRow = new TableRow(this);
        headerRow.setPadding(16, 16, 16, 16);

        TextView usernameHeader = new TextView(this);
        usernameHeader.setText("Username");
        usernameHeader.setTextSize(18);
        usernameHeader.setPadding(32, 16, 32, 16);
        usernameHeader.setGravity(Gravity.CENTER);
        usernameHeader.setTypeface(null, android.graphics.Typeface.BOLD);

        TextView scoreHeader = new TextView(this);
        scoreHeader.setText("Score");
        scoreHeader.setTextSize(18);
        scoreHeader.setPadding(32, 16, 32, 16);
        scoreHeader.setGravity(Gravity.CENTER);
        scoreHeader.setTypeface(null, android.graphics.Typeface.BOLD);

        headerRow.addView(usernameHeader);
        headerRow.addView(scoreHeader);
        tableLayout.addView(headerRow);

        while (cursor.moveToNext()) {

            String username = cursor.getString(0);
            int score = cursor.getInt(1);
            resultProgress.setProgress(score);

            scoreLabel.setText(score + "%");

            String level;

            if(score >= 85)
            {
                level = "EXPERT";
            }
            else if(score >= 70)
            {
                level = "ADVANCED";
            }
            else if(score >= 50)
            {
                level = "INTERMEDIATE";
            }
            else
            {
                level = "BEGINNER";
            }

            levelLabel.setText(level);
            int prediction = dbhelper.getPredictedScore(username);

            String futureLevel;
            if(prediction >= 85)
            {
                futureLevel = "EXPERT";
            }
            else if(prediction >= 70)
            {
                futureLevel = "ADVANCED";
            }
            else if(prediction >= 50)
            {
                futureLevel = "INTERMEDIATE";
            }
            else
            {
                futureLevel = "BEGINNER";
            }
            predictionLabel.setText(
                    "ML Predicted Next Score: "
                            + prediction
                            + "%\nFuture Level: "
                            + futureLevel);


            String feedback;
            if(score >= 80)
            {
                feedback =
                        "Excellent understanding of Android Development concepts.";
            }
            else if(score >= 60)
            {
                feedback =
                        "Good understanding. More practice on Activities, Intents and Layouts is recommended.";
            }
            else
            {
                feedback =
                        "Revision of Android fundamentals is recommended before retaking the quiz.";
            }

            feedbackText.setText(
                    "AI Feedback\n\n" + feedback
            );

            TableRow row = new TableRow(this);

            TextView userText = new TextView(this);
            userText.setText(username);
            userText.setPadding(32,16,32,16);
            userText.setGravity(Gravity.CENTER);

            TextView scoreText = new TextView(this);
            scoreText.setText(score + " %");
            scoreText.setPadding(32,16,32,16);
            scoreText.setGravity(Gravity.CENTER);

            row.addView(userText);
            row.addView(scoreText);

            tableLayout.addView(row);
        }
        cursor.close();
    }
}