package com.test.techmasterquiz;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class QuizSelectionActivity extends AppCompatActivity {

    Button javaBtn, androidBtn, dsaBtn, aptitudeBtn, randomBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_selection);

        javaBtn = findViewById(R.id.javaBtn);
        androidBtn = findViewById(R.id.androidBtn);
        dsaBtn = findViewById(R.id.dsaBtn);
        aptitudeBtn = findViewById(R.id.aptitudeBtn);
        randomBtn = findViewById(R.id.randomBtn);

        javaBtn.setOnClickListener(v -> openQuiz("Java"));
        androidBtn.setOnClickListener(v -> openQuiz("Android"));
        dsaBtn.setOnClickListener(v -> openQuiz("DSA"));
        aptitudeBtn.setOnClickListener(v -> openQuiz("Aptitude"));
        randomBtn.setOnClickListener(v -> openQuiz("Random"));
    }

    private void openQuiz(String category) {

        Intent intent = new Intent(
                QuizSelectionActivity.this,
                QuizActivity.class);

        intent.putExtra("category", category);

        startActivity(intent);
    }
}