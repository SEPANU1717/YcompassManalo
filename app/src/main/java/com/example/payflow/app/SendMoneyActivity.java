package com.example.payflow.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.payflow.R;

public class SendMoneyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(R.color.surface));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(R.layout.activity_send_money);

        overridePendingTransition(R.anim.slide_up, R.anim.stay);

        // Back button
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Setup contacts
        setupContact(R.id.contact1, "JC", "Juan dela Cruz", "09171234567",
                android.graphics.Color.parseColor("#EBF1FF"), android.graphics.Color.parseColor("#1A6BFF"));
        setupContact(R.id.contact2, "AR", "Ana Reyes", "09191234567",
                android.graphics.Color.parseColor("#F5F3FF"), android.graphics.Color.parseColor("#7C3AED"));
        setupContact(R.id.contact3, "PB", "Pedro Bautista", "09351234567",
                android.graphics.Color.parseColor("#F0FDFA"), android.graphics.Color.parseColor("#0D9488"));
        setupContact(R.id.contact4, "LC", "Lina Cruz", "09221234567",
                android.graphics.Color.parseColor("#FDF2F8"), android.graphics.Color.parseColor("#DB2777"));

        // Send to new
        findViewById(R.id.btnSendNew).setOnClickListener(v -> openAmount("New Recipient"));
    }

    private void setupContact(int contactId, String initials, String name, String number,
                               int bgColor, int textColor) {
        View contact = findViewById(contactId);
        if (contact == null) return;
        TextView avatar = contact.findViewById(R.id.contactInitials);
        TextView tvName = contact.findViewById(R.id.contactName);
        TextView tvNum  = contact.findViewById(R.id.contactNum);
        avatar.setText(initials);
        avatar.setBackgroundResource(R.drawable.bg_avatar_blue);
        avatar.getBackground().setTint(bgColor);
        avatar.setTextColor(textColor);
        tvName.setText(name);
        tvNum.setText(number);
        contact.setOnClickListener(v -> openAmount(name));
    }

    private void openAmount(String recipientName) {
        Intent intent = new Intent(this, AmountActivity.class);
        intent.putExtra("recipient", recipientName);
        startActivity(intent);
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.stay, R.anim.slide_down);
    }
}
