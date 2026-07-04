package com.test.techmasterquiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView txtCategory, txtScore, txtPercentage, txtMessage, txtCorrect, txtWrong;
    Button btnRetry, btnHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        txtCategory = findViewById(R.id.txtCategory);
        txtScore = findViewById(R.id.txtScore);
        txtPercentage = findViewById(R.id.txtPercentage);
        txtMessage = findViewById(R.id.txtMessage);
        txtCorrect = findViewById(R.id.txtCorrect);
        txtWrong = findViewById(R.id.txtWrong);
        btnRetry = findViewById(R.id.btnRetry);
        btnHome = findViewById(R.id.btnHome);

        Intent intent = getIntent();

        String category = intent.getStringExtra("category");
        int score = intent.getIntExtra("score",0);
        int total = intent.getIntExtra("total",0);

        txtCategory.setText("Category : " + category);
        txtScore.setText("Score : " + score + " / " + total);

        int percentage = (score * 100) / total;
        txtPercentage.setText("Percentage : " + percentage + "%");
        if (percentage >= 80) {

            txtPercentage.setTextColor(Color.parseColor("#2E7D32"));

        }
        else if (percentage >= 50) {

            txtPercentage.setTextColor(Color.parseColor("#F9A825"));

        }
        else {

            txtPercentage.setTextColor(Color.RED);

        }
        int wrong = total - score;

        txtCorrect.setText("✔ Correct : " + score);

        txtWrong.setText("❌ Wrong : " + wrong);
        btnRetry.setOnClickListener(v -> {

            Intent i = new Intent(ResultActivity.this,
                    QuizSelectionActivity.class);

            startActivity(i);
            finish();

        });

        btnHome.setOnClickListener(v -> {

            Intent i = new Intent(ResultActivity.this,
                    MainActivity.class);

            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            startActivity(i);
            finish();

        });

    }
}