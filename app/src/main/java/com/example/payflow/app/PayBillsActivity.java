package com.example.payflow.app;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.payflow.R;

public class PayBillsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(R.color.surface));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(R.layout.activity_pay_bills);
        overridePendingTransition(R.anim.slide_up, R.anim.stay);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Utilities
        setupBiller(R.id.b_meralco, R.drawable.bg_icon_warn, R.color.warn, "MEQ", "Meralco", "Electricity");
        setupBiller(R.id.b_maynilad, R.drawable.bg_icon_blue, R.color.brand, "MNL", "Maynilad", "Water");
        setupBiller(R.id.b_manilawater, R.drawable.bg_icon_teal, R.color.ic_teal, "MNW", "Manila Water", "Water");

        // Telecom
        setupBiller(R.id.b_globe, R.drawable.bg_icon_pink, R.color.ic_pink, "GLB", "Globe", "Telecom");
        setupBiller(R.id.b_pldt, R.drawable.bg_icon_purple, R.color.ic_purple, "PLDT", "PLDT", "Internet / Phone");
    }

    private void setupBiller(int billerId, int iconBgRes, int logoColorRes, String abbr,
                              String name, String category) {
        View biller = findViewById(billerId);
        if (biller == null) return;

        // billerLogo is a TextView in item_biller.xml - set its background and text
        TextView logoText = biller.findViewById(R.id.billerLogo);
        if (logoText != null) {
            logoText.setBackgroundResource(iconBgRes);
            logoText.setText(abbr);
            logoText.setTextColor(getColor(logoColorRes));
        }

        TextView tvName = biller.findViewById(R.id.billerName);
        TextView tvCat  = biller.findViewById(R.id.billerCat);
        if (tvName != null) tvName.setText(name);
        if (tvCat != null) tvCat.setText(category);
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.stay, R.anim.slide_down);
    }
}
