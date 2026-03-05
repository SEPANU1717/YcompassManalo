package com.example.manalomobiledev;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.cardFeatureOne).setOnClickListener(v ->
            startActivity(new Intent(this, GWAActivity.class))
        );

        findViewById(R.id.cardFeatureTwo).setOnClickListener(v ->
            startActivity(new Intent(this, SignUpActivity.class))
        );

        findViewById(R.id.cardFeatureThree).setOnClickListener(v ->
            startActivity(new Intent(this, SettingsActivity.class))
        );
    }
}