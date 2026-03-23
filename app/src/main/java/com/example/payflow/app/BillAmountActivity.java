package com.example.payflow.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.payflow.R;

public class BillAmountActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(R.color.surface));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(R.layout.activity_bill_amount);
        overridePendingTransition(R.anim.slide_up, R.anim.stay);

        String biller = getIntent().getStringExtra("biller");
        if (biller == null) biller = "Biller";

        TextView tvBiller = findViewById(R.id.tvBillerName);
        if (tvBiller != null) tvBiller.setText(biller);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        final String billerName = biller;
        findViewById(R.id.btnPay).setOnClickListener(v -> {
            Intent intent = new Intent(this, SuccessActivity.class);
            intent.putExtra("recipient", billerName);
            intent.putExtra("amount", "3450");
            startActivity(intent);
        });
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.stay, R.anim.slide_down);
    }
}
