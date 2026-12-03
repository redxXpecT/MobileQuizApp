package com.example.mobilequizapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SubjectGridActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_grid);

        RecyclerView rvSubjectsGrid = findViewById(R.id.rvSubjectsGrid);
        rvSubjectsGrid.setLayoutManager(new GridLayoutManager(this, 2));

        List<Subject> subjects = QuestionBank.getSubjects();
        SubjectAdapter adapter = new SubjectAdapter(this, subjects);
        rvSubjectsGrid.setAdapter(adapter);
    }
}