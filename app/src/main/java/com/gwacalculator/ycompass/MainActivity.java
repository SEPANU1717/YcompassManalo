package com.gwacalculator.ycompass;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etPrelim, etMidterm, etPrefinal, etFinal;
    TextView tvResult;
    Button btnCalculate, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPrelim = findViewById(R.id.etPrelim);
        etMidterm = findViewById(R.id.etMidterm);
        etPrefinal = findViewById(R.id.etPrefinal);
        etFinal = findViewById(R.id.etFinal);

        tvResult = findViewById(R.id.tvResult);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnClear = findViewById(R.id.btnClear);

        btnCalculate.setOnClickListener(v -> calculateGWA());

        btnClear.setOnClickListener(v -> clearFields());
    }

    private void calculateGWA() {
        double prelim = getValue(etPrelim);
        double midterm = getValue(etMidterm);
        double prefinal = getValue(etPrefinal);
        double finals = getValue(etFinal);

        double gwa = (prelim * 0.20) +
                (midterm * 0.20) +
                (prefinal * 0.20) +
                (finals * 0.40);

        tvResult.setText(String.format("%.2f", gwa));
    }

    private double getValue(EditText et) {
        if (et.getText().toString().isEmpty()) {
            return 0;
        }
        return Double.parseDouble(et.getText().toString());
    }

    private void clearFields() {
        etPrelim.setText("");
        etMidterm.setText("");
        etPrefinal.setText("");
        etFinal.setText("");
        tvResult.setText("--");
    }
}