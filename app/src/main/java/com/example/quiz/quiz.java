package com.example.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.os.CountDownTimer;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class quiz extends AppCompatActivity {

    private TextView questionTextView, tim;
    private RadioGroup optionsRadioGroup;
    Button nextButton;
    private String[][] questions;
    private int[] correctAnswers;
    private int currentQuestionIndex = 0;
    private int score = 0, scores = 0;
    String username;

    private CountDownTimer countDownTimer;   // keep reference to timer
    private boolean submitted = false;       // prevent duplicate submissions

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        questionTextView = findViewById(R.id.edd1);
        optionsRadioGroup = findViewById(R.id.rgg);
        nextButton = findViewById(R.id.nxt);
        tim = findViewById(R.id.time);

        // Get logged in user
        Dbhelper dbhelper = new Dbhelper(this);
        username = dbhelper.getLoggedInUsername();

        if (username == null) {
            Toast.makeText(this, "No user is logged in.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Start countdown timer (1 minute)
        countDownTimer = new CountDownTimer(60000, 1000) {
            public void onTick(long millisUntilFinished) {
                tim.setText("Time left: " + millisUntilFinished / 1000 + "s");
            }

            public void onFinish() {
                autoSubmit(); // only runs if not already submitted
            }
        }.start();

        nextButton.setOnClickListener(this::onClick);

        // Initialize questions
        questions = new String[][]{
                {"Question 1:\nWhich one of the following is not a core building block of Android?", "Activity", "Intent", "Service", "Firebase Authentication"},
                {"Question 2:\nWhich one among these is not a datatype?", "Swing", "int", "boolean", "char"},
                {"Question 3:\nWhat is an activity in Android?", "A kind of message that is passed to the components", "A frame or window in java that represents GUI", "Object", "ActionEvent"},
                {"Question 4:\nWhich of the following is both an activity and fragment lifecycle method", "onPause()", "OnDestroyView()", "OnClickListener()", "OnDetach()"},
                {"Question 5:\nHow many types of intent do we have in Android?", "4", "7", "2", "3"},
                {"Question 6:\nDefine an android toast", "A frame or window in java that represents GUI", "Provides feedback to the user about the operation being performed", "a subclass of an activity", "view element"},
                {"Question 7:\nWhat is Bundle used for in Android?", "to connect the android studio to the internet", "to track the process", "to assign values", "to pass the required data to various sub folders"},
                {"Question 8:\nHow are layouts placed in Android", "by declaring them in the MainActivity?", "They are placed as XML files", "by putting them in a container", "placed like tertiary placements"},
                {"Question 9:\nWhich of the following are primary languages for Android app development?", "C++ and C#", "C and Java", "Kotlin and R", "Java and Kotlin"},
                {"Question 10\nMost Android versions have been named after?", "meat", "either starch or vegies", "either sweets or desserts", "Andy Rubin"},
                {"Question 11\nWhat is GUI in full?", "Graphic user interface", "Gamma used it", "gaming user interface", "Gray Under it"},
        };

        correctAnswers = new int[]{4, 1, 2, 1, 3, 2, 4, 2, 4, 3, 1}; // Correct option index for each question
        displayQuestion();
    }

    public void onClick(View v) {
        if (v.getId() == R.id.nxt) {
            onNextButtonClick();
        }
    }

    private void onNextButtonClick() {
        checkAnswer(); // mark current question
        currentQuestionIndex++;

        if (currentQuestionIndex < questions.length) {
            displayQuestion();
        } else {
            autoSubmit(); // manual finish
        }
    }

    private void displayQuestion() {
        questionTextView.setText(questions[currentQuestionIndex][0]);
        optionsRadioGroup.removeAllViews();

        for (int i = 1; i <= 4; i++) {
            RadioButton radioButton = new RadioButton(this);
            radioButton.setText(questions[currentQuestionIndex][i]);
            optionsRadioGroup.addView(radioButton);
        }
    }

    private void checkAnswer() {
        int checkedRadioButtonId = optionsRadioGroup.getCheckedRadioButtonId();

        if (checkedRadioButtonId == -1) {
            // No option selected → counts as wrong
            return;
        }

        RadioButton selectedRadioButton = findViewById(checkedRadioButtonId);
        int selectedAnswerIndex = optionsRadioGroup.indexOfChild(selectedRadioButton) + 1;
        int correctAnswerIndex = correctAnswers[currentQuestionIndex];

        if (selectedAnswerIndex == correctAnswerIndex) {
            scores++;
        }
    }

    private void autoSubmit() {
        if (submitted) return; // prevent duplicate
        submitted = true;

        if (countDownTimer != null) {
            countDownTimer.cancel(); // stop timer
        }

        int totalQuestions = questions.length;
        score = (int) ((scores * 100.0f) / totalQuestions);
        String recommendation;

        if(score >= 80)
        {
            recommendation =
                    "AI Feedback: Excellent understanding of Android Development concepts.";
        }
        else if(score >= 60)
        {
            recommendation =
                    "AI Feedback: Good understanding. More practice on Activities, Intents and Layouts is recommended.";
        }
        else
        {
            recommendation =
                    "AI Feedback: Revision of Android fundamentals is recommended before retaking the quiz.";
        }

        Dbhelper db = new Dbhelper(quiz.this);
        db.insertOrUpdateResult(username, score);
        db.insertQuizSummary(username, totalQuestions, scores, score);

        Toast.makeText(quiz.this, "Quiz Completed. Score: " + score, Toast.LENGTH_LONG).show();

        Intent intent = new Intent(quiz.this, results.class);
        intent.putExtra("feedback", recommendation);
        startActivity(intent);
        finish();
    }
}
