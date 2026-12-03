package com.example.mobilequizapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private static final String TAG = "ResultActivityLifecycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        Log.d(TAG, "onCreate called");

        TextView tvFinalScore = findViewById(R.id.tvFinalScore);
        TextView tvPerformanceMessage = findViewById(R.id.tvPerformanceMessage);
        Button btnRestartQuiz = findViewById(R.id.btnRestartQuiz);
        Button btnBackHome = findViewById(R.id.btnBackHome);

        String subjectName = getIntent().getStringExtra("SUBJECT_NAME");
        if (subjectName == null || subjectName.trim().isEmpty()) {
            subjectName = "Quiz";
        }

        int score = getIntent().getIntExtra("SCORE", 0);
        int totalQuestions = getIntent().getIntExtra("TOTAL_QUESTIONS", 4);

        tvFinalScore.setText(subjectName + " \n Score: " + score + " / " + totalQuestions);

        if (score == totalQuestions) {
            tvPerformanceMessage.setText("Excellent work! You got every question right.");
        } else if (score >= (totalQuestions + 1) / 2) {
            tvPerformanceMessage.setText("Good job! You have a solid grasp of this subject.");
        } else {
            tvPerformanceMessage.setText("Keep practicing! Try again to improve your score.");
        }

        String finalSubjectName = subjectName;
        btnRestartQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, QuizActivity.class);
            intent.putExtra("SUBJECT_NAME", finalSubjectName);
            startActivity(intent);
            finish();
        });

        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy called");
    }
}