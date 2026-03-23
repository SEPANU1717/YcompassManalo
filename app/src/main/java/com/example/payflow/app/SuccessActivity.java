package com.example.payflow.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.payflow.R;

public class SuccessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(android.R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(R.layout.activity_success);
        overridePendingTransition(R.anim.slide_up, R.anim.stay);

        String recipient = getIntent().getStringExtra("recipient");
        String amount    = getIntent().getStringExtra("amount");
        if (recipient == null) recipient = "Recipient";
        if (amount == null) amount = "1200";

        try {
            long amt = Long.parseLong(amount);
            amount = String.format("%,d", amt) + ".00";
        } catch (NumberFormatException ignored) {}

        // Detail rows
        setDetailRow(R.id.rowTo, "To", recipient);
        setDetailRow(R.id.rowAmount, "Amount", "₱" + amount);
        setDetailRow(R.id.rowRef, "Reference", "TXN20241201085");
        setDetailRow(R.id.rowDate, "Date", "Dec 1, 2024 • 9:41 AM");
        setDetailRow(R.id.rowFee, "Fee", "Free");

        TextView feeVal = findViewById(R.id.rowFee).findViewById(R.id.detailVal);
        if (feeVal != null) feeVal.setTextColor(getColor(R.color.t3));

        findViewById(R.id.btnDone).setOnClickListener(v -> {
            // Go back to MainActivity
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.btnShare).setOnClickListener(v -> {
            // Share receipt stub
        });
    }

    private void setDetailRow(int rowId, String key, String value) {
        View row = findViewById(rowId);
        if (row == null) return;
        TextView tvKey = row.findViewById(R.id.detailKey);
        TextView tvVal = row.findViewById(R.id.detailVal);
        if (tvKey != null) tvKey.setText(key);
        if (tvVal != null) tvVal.setText(value);
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.stay, R.anim.slide_down);
    }
}
