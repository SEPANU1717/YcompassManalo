package com.example.payflow.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.payflow.R;

public class AmountActivity extends AppCompatActivity {

    private String amountStr = "0";
    private TextView tvAmount;
    private String recipient = "Recipient";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(R.color.surface));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(R.layout.activity_amount);
        overridePendingTransition(R.anim.slide_up, R.anim.stay);

        recipient = getIntent().getStringExtra("recipient");
        if (recipient == null) recipient = "Recipient";

        tvAmount = findViewById(R.id.tvAmount);
        TextView tvRecipient = findViewById(R.id.tvRecipient);
        tvRecipient.setText(recipient);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        buildNumpad();

        findViewById(R.id.btnContinue).setOnClickListener(v -> {
            Intent intent = new Intent(this, SuccessActivity.class);
            intent.putExtra("recipient", recipient);
            intent.putExtra("amount", amountStr.equals("0") ? "1200" : amountStr);
            startActivity(intent);
        });
    }

    private void buildNumpad() {
        GridLayout numpad = findViewById(R.id.numpad);
        numpad.removeAllViews();

        String[] keys = {"1","2","3","4","5","6","7","8","9","","0","⌫"};

        for (String key : keys) {
            TextView btn = new TextView(this);
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = 0;
            lp.height = dpToPx(62);
            lp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1, 1f);
            lp.rowSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            lp.setMargins(1, 1, 1, 1);
            btn.setLayoutParams(lp);

            btn.setText(key);
            btn.setGravity(android.view.Gravity.CENTER);
            btn.setTextSize(20);
            btn.setTextColor(getColor(R.color.t1));

            if (key.isEmpty()) {
                btn.setBackgroundColor(getColor(R.color.bg));
                btn.setClickable(false);
            } else if (key.equals("⌫")) {
                btn.setBackgroundResource(R.drawable.bg_numpad_key);
                btn.setTextSize(16);
                btn.setTextColor(getColor(R.color.t2));
                btn.setOnClickListener(v -> {
                    if (amountStr.length() > 1) {
                        amountStr = amountStr.substring(0, amountStr.length() - 1);
                    } else {
                        amountStr = "0";
                    }
                    updateAmountDisplay();
                });
            } else {
                btn.setBackgroundResource(R.drawable.bg_numpad_key);
                btn.setTypeface(null, android.graphics.Typeface.BOLD);
                final String k = key;
                btn.setOnClickListener(v -> {
                    if (amountStr.equals("0")) {
                        amountStr = k;
                    } else if (amountStr.length() < 8) {
                        amountStr += k;
                    }
                    updateAmountDisplay();
                });
            }
            numpad.addView(btn);
        }
    }

    private void updateAmountDisplay() {
        try {
            long val = Long.parseLong(amountStr);
            tvAmount.setText("₱" + String.format("%,d", val));
        } catch (NumberFormatException e) {
            tvAmount.setText("₱0");
        }
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.stay, R.anim.slide_down);
    }
}
