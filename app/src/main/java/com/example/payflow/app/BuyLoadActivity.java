package com.example.payflow.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.payflow.R;

public class BuyLoadActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(R.color.surface));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(R.layout.activity_buy_load);
        overridePendingTransition(R.anim.slide_up, R.anim.stay);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Load amounts
        setupLoadAmount(R.id.load50, "₱50", "3 days valid");
        setupLoadAmount(R.id.load100, "₱100", "7 days valid");
        setupLoadAmount(R.id.load300, "₱300", "30 days valid");

        // Data promos
        setupPromo(R.id.promo50, "GoSURF50", "1GB data • 3 days", "₱50");
        setupPromo(R.id.promo99, "GoSURF99", "3GB data • 7 days", "₱99");
        setupPromo(R.id.promo599, "GoUNLI599", "Unli data • 30 days", "₱599");

        // Network buttons
        Button[] netBtns = {
            (Button) findViewById(R.id.netGlobe),
            (Button) findViewById(R.id.netSmart),
            (Button) findViewById(R.id.netDito),
            (Button) findViewById(R.id.netTnt)
        };

        for (Button btn : netBtns) {
            if (btn != null) {
                btn.setOnClickListener(v -> {
                    for (Button b : netBtns) {
                        if (b != null) {
                            if (b == v) {
                                b.setBackgroundResource(R.drawable.bg_network_selected);
                                b.setTextColor(getColor(R.color.brand));
                            } else {
                                b.setBackgroundResource(R.drawable.bg_network_idle);
                                b.setTextColor(getColor(R.color.t2));
                            }
                        }
                    }
                });
            }
        }

        findViewById(R.id.btnBuyNow).setOnClickListener(v -> {
            Intent intent = new Intent(this, SuccessActivity.class);
            intent.putExtra("recipient", "Buy Load — Globe");
            intent.putExtra("amount", "100");
            startActivity(intent);
        });
    }

    private void setupLoadAmount(int id, String amount, String validity) {
        View item = findViewById(id);
        if (item == null) return;
        ((TextView) item.findViewById(R.id.loadAmt)).setText(amount);
        ((TextView) item.findViewById(R.id.loadValidity)).setText(validity);
    }

    private void setupPromo(int id, String name, String desc, String price) {
        View item = findViewById(id);
        if (item == null) return;
        ((TextView) item.findViewById(R.id.promoName)).setText(name);
        ((TextView) item.findViewById(R.id.promoDesc)).setText(desc);
        ((TextView) item.findViewById(R.id.promoPrice)).setText(price);
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.stay, R.anim.slide_down);
    }
}
