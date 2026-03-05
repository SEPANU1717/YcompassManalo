package com.example.manalomobiledev;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        Intent intent = getIntent();
        String fName = intent.getStringExtra(SignUpActivity.EXTRA_MESSAGE);

        TextView tvWelcomeMessage = findViewById(R.id.tvWelcomeMessage);
        if (fName != null && !fName.isEmpty()) {
            tvWelcomeMessage.setText("Welcome to Google, " + fName + "!");
        } else {
            tvWelcomeMessage.setText("Welcome to Google!");
        }
    }
}

