package com.test.techmasterquiz;
import java.util.Collections;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.os.CountDownTimer;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.OnBackPressedCallback;
import com.test.techmasterquiz.data.QuestionData;
import com.test.techmasterquiz.model.Question;

import java.util.ArrayList;

public class QuizActivity extends AppCompatActivity {

    private TextView txtQuestionNo, txtQuestion;
    private ProgressBar progressBar;
    private RadioGroup radioGroup;
    private RadioButton rb1, rb2, rb3, rb4;
    private Button btnSubmit;
    private TextView txtTimer;

    private CountDownTimer countDownTimer;

    private long timeLeft = 15000;


    private ArrayList<Question> questionList;
    private int currentIndex = 0;
    private int score = 0;
    private boolean answered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        txtQuestionNo = findViewById(R.id.txtQuestionNo);
        txtQuestion = findViewById(R.id.txtQuestion);
        progressBar = findViewById(R.id.progressBar);
        radioGroup = findViewById(R.id.radioGroup);
        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        rb4 = findViewById(R.id.rb4);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtTimer = findViewById(R.id.txtTimer);
        String category = getIntent().getStringExtra("category");
        switch (category) {

            case "Java":
                questionList = QuestionData.getJavaQuestions();
                break;

            case "Android":
                questionList = QuestionData.getAndroidQuestions();
                break;

            case "DSA":
                questionList = QuestionData.getDSAQuestions();
                break;

            case "Aptitude":
                questionList = QuestionData.getAptitudeQuestions();
                break;

            default:
                questionList = QuestionData.getRandomQuestions();
        }

        progressBar.setMax(questionList.size());
        Collections.shuffle(questionList);
        loadQuestion();
        startTimer();
        btnSubmit.setOnClickListener(v -> {
            if (!answered) {
                checkAnswer();
            } else {
                currentIndex++;
                if (currentIndex < questionList.size()) {
                    loadQuestion();
                } else {
                    Intent intent = new Intent(QuizActivity.this,
                            ResultActivity.class);

                    intent.putExtra("score", score);

                    intent.putExtra("total", questionList.size());

                    intent.putExtra("category",
                            getIntent().getStringExtra("category"));

                    startActivity(intent);

                    finish();
                }
            }
        });     getOnBackPressedDispatcher().addCallback(this,
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {

                        new AlertDialog.Builder(QuizActivity.this)
                                .setTitle("Exit Quiz")
                                .setMessage("Your current quiz progress will be lost.\nDo you really want to exit?")
                                .setPositiveButton("Exit", (dialog, which) -> {
                                    finish();
                                })
                                .setNegativeButton("Continue Quiz", null)
                                .show();

                    }
                });
    }

    private void loadQuestion() {

        // Stop previous timer
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        answered = false;
        radioGroup.clearCheck();

        rb1.setEnabled(true);
        rb2.setEnabled(true);
        rb3.setEnabled(true);
        rb4.setEnabled(true);

        Question q = questionList.get(currentIndex);

        txtQuestionNo.setText("Question " + (currentIndex + 1) + "/" + questionList.size());

        progressBar.setProgress(currentIndex + 1);

        txtQuestion.setText(q.getQuestion());

        rb1.setText(q.getOption1());
        rb2.setText(q.getOption2());
        rb3.setText(q.getOption3());
        rb4.setText(q.getOption4());

        btnSubmit.setText("Submit");

        // Reset timer for every new question
        timeLeft = 15000;
        startTimer();
    }
    private void startTimer() {

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        countDownTimer = new CountDownTimer(15000, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                txtTimer.setText("Time Left : " + millisUntilFinished / 1000 + " s");
            }

            @Override
            public void onFinish() {
                txtTimer.setText("Time Over");

                if (!answered) {
                    checkAnswer();
                }
            }
        }.start();
    }

    private void checkAnswer() {
        if(countDownTimer!=null){

            countDownTimer.cancel();

        }
        int selectedId = radioGroup.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Select an option", Toast.LENGTH_SHORT).show();
            return;
        }

        answered = true;

        int selected = 0;
        if (selectedId == R.id.rb1) selected = 1;
        else if (selectedId == R.id.rb2) selected = 2;
        else if (selectedId == R.id.rb3) selected = 3;
        else if (selectedId == R.id.rb4) selected = 4;

        int correct = questionList.get(currentIndex).getCorrectAnswer();

        showAnswer(correct, selected);

        if (selected == correct) {

            score++;

            Toast.makeText(this,
                    "Excellent! Keep Going 🚀",
                    Toast.LENGTH_SHORT).show();

        }
        else {

            Toast.makeText(this,
                    "Don't worry! Next one 👍",
                    Toast.LENGTH_SHORT).show();
        }

        if (currentIndex == questionList.size() - 1)
            btnSubmit.setText("Finish");
        else
            btnSubmit.setText("Next");
    }
    private void showAnswer(int correctAnswer, int selectedAnswer) {

        rb1.setTextColor(Color.BLACK);
        rb2.setTextColor(Color.BLACK);
        rb3.setTextColor(Color.BLACK);
        rb4.setTextColor(Color.BLACK);

        rb1.setEnabled(false);
        rb2.setEnabled(false);
        rb3.setEnabled(false);
        rb4.setEnabled(false);

        RadioButton[] options = {rb1, rb2, rb3, rb4};

        options[correctAnswer - 1].setTextColor(Color.parseColor("#2E7D32"));

        if (selectedAnswer != correctAnswer) {

            options[selectedAnswer - 1].setTextColor(Color.parseColor("#D32F2F"));

        }
    }
}
