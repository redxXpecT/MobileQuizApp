package com.example.mobilequizapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private static final String TAG = "QuizActivityLifecycle";

    private TextView tvQuestionCounter;
    private TextView tvQuestionText;
    private ProgressBar progressBarQuiz;
    private RadioGroup rgOptions;
    private RadioButton rbOption0, rbOption1, rbOption2, rbOption3;
    private Button btnNextQuestion;

    private String subjectName;
    private List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);
        Log.d(TAG, "onCreate called");

        tvQuestionCounter = findViewById(R.id.tvQuestionCounter);
        tvQuestionText = findViewById(R.id.tvQuestionText);
        progressBarQuiz = findViewById(R.id.progressBarQuiz);
        rgOptions = findViewById(R.id.rgOptions);
        rbOption0 = findViewById(R.id.rbOption0);
        rbOption1 = findViewById(R.id.rbOption1);
        rbOption2 = findViewById(R.id.rbOption2);
        rbOption3 = findViewById(R.id.rbOption3);
        btnNextQuestion = findViewById(R.id.btnNextQuestion);

        subjectName = getIntent().getStringExtra("SUBJECT_NAME");
        if (subjectName == null || subjectName.trim().isEmpty()) {
            subjectName = "OOP";
        }

        loadQuestions();
        displayQuestion();

        btnNextQuestion.setOnClickListener(v -> handleNextClick());
    }

    private void loadQuestions() {
        questionList = QuestionBank.getSubjectByName(subjectName).getQuestions();
    }

    private void displayQuestion() {
        Question current = questionList.get(currentQuestionIndex);
        String[] opts = current.getOptions();

        tvQuestionCounter.setText(subjectName + " • Question " + (currentQuestionIndex + 1) + " of " + questionList.size());
        progressBarQuiz.setMax(questionList.size());
        progressBarQuiz.setProgress(currentQuestionIndex + 1);

        tvQuestionText.setText(current.getQuestionText());
        rbOption0.setText(opts[0]);
        rbOption1.setText(opts[1]);
        rbOption2.setText(opts[2]);
        rbOption3.setText(opts[3]);

        rgOptions.clearCheck();

        if (currentQuestionIndex == questionList.size() - 1) {
            btnNextQuestion.setText("Submit Quiz");
        } else {
            btnNextQuestion.setText("Next Question");
        }
    }

    private void handleNextClick() {
        int selectedId = rgOptions.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select an answer first", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedIndex = -1;
        if (selectedId == R.id.rbOption0) selectedIndex = 0;
        else if (selectedId == R.id.rbOption1) selectedIndex = 1;
        else if (selectedId == R.id.rbOption2) selectedIndex = 2;
        else if (selectedId == R.id.rbOption3) selectedIndex = 3;

        Question current = questionList.get(currentQuestionIndex);
        if (selectedIndex == current.getCorrectOptionIndex()) {
            score++;
        }

        currentQuestionIndex++;
        if (currentQuestionIndex < questionList.size()) {
            displayQuestion();
        } else {
            Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
            intent.putExtra("SUBJECT_NAME", subjectName);
            intent.putExtra("SCORE", score);
            intent.putExtra("TOTAL_QUESTIONS", questionList.size());
            startActivity(intent);
            finish();
        }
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