package com.example.payflow.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.payflow.R;

public class CashInActivity extends AppCompatActivity {

    private int selectedPreset = 500;
    private Button[] presetBtns;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(R.color.surface));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(R.layout.activity_cash_in);
        overridePendingTransition(R.anim.slide_up, R.anim.stay);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Setup channels
        setupChannel(R.id.ch_bdo, R.drawable.bg_icon_blue, R.color.brand, "BDO", "Free • Instant");
        setupChannel(R.id.ch_bpi, R.drawable.bg_icon_green, R.color.success, "BPI", "Free • Instant");
        setupChannel(R.id.ch_metro, R.drawable.bg_icon_warn, R.color.warn, "Metrobank", "Free • 1–3 hrs");
        setupChannel(R.id.ch_union, R.drawable.bg_icon_purple, R.color.ic_purple, "UnionBank", "Free • Instant");
        setupChannel(R.id.ch_7eleven, R.drawable.bg_icon_teal, R.color.ic_teal, "7-Eleven", "₱15 fee • Instant");
        setupChannel(R.id.ch_bayad, R.drawable.bg_icon_red, R.color.danger, "Bayad Center", "₱10 fee • 1 hr");

        // Preset chips
        presetBtns = new Button[]{
            (Button) findViewById(R.id.preset100),
            (Button) findViewById(R.id.preset200),
            (Button) findViewById(R.id.preset500),
            (Button) findViewById(R.id.preset1000)
        };
        int[] presetValues = {100, 200, 500, 1000};

        for (int i = 0; i < presetBtns.length; i++) {
            final int val = presetValues[i];
            if (presetBtns[i] != null) {
                presetBtns[i].setOnClickListener(v -> setSelectedPreset(val));
            }
        }
        // 500 is already selected visually (in XML)

        findViewById(R.id.btnProceed).setOnClickListener(v -> {
            Intent intent = new Intent(this, SuccessActivity.class);
            intent.putExtra("recipient", "Cash In — BDO");
            intent.putExtra("amount", String.valueOf(selectedPreset));
            startActivity(intent);
        });
    }

    private void setupChannel(int channelId, int iconBgRes, int iconTintRes, String name, String fee) {
        View ch = findViewById(channelId);
        if (ch == null) return;
        FrameLayout iconFrame = ch.findViewById(R.id.chIconFrame);
        TextView tvName = ch.findViewById(R.id.chName);
        TextView tvFee  = ch.findViewById(R.id.chFee);
        iconFrame.setBackgroundResource(iconBgRes);
        tvName.setText(name);
        tvFee.setText(fee);
    }

    private void setSelectedPreset(int value) {
        selectedPreset = value;
        int[] vals = {100, 200, 500, 1000};
        for (int i = 0; i < presetBtns.length; i++) {
            if (presetBtns[i] == null) continue;
            if (vals[i] == value) {
                presetBtns[i].setSelected(true);
                presetBtns[i].setBackgroundResource(R.drawable.bg_preset_chip);
                presetBtns[i].setTextColor(getColor(R.color.brand));
            } else {
                presetBtns[i].setSelected(false);
                presetBtns[i].setBackgroundResource(R.drawable.bg_preset_chip);
                presetBtns[i].setTextColor(getColor(R.color.t1));
            }
        }
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.stay, R.anim.slide_down);
    }
}
