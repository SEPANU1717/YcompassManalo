package com.example.payflow.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.payflow.R;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupSettingsRow(view, R.id.rowPersonal, R.drawable.bg_icon_blue, R.color.brand,
                R.drawable.ic_profile, "Personal Info", "Name, birthday, address");
        setupSettingsRow(view, R.id.rowLinked, R.drawable.bg_icon_green, R.color.success,
                R.drawable.ic_bills, "Linked Accounts", "Bank, cards & e-wallets");
        setupSettingsRow(view, R.id.rowSecurity, R.drawable.bg_icon_warn, R.color.warn,
                R.drawable.ic_savings, "Security", "PIN, biometrics, 2FA");
        setupSettingsRow(view, R.id.rowNotif, R.drawable.bg_icon_purple, R.color.ic_purple,
                R.drawable.ic_bell, "Notifications", "Alerts and reminders");
        setupSettingsRow(view, R.id.rowLanguage, R.drawable.bg_icon_teal, R.color.ic_teal,
                R.drawable.ic_savings, "Language & Region", "English (Philippines)");

        // Logout row (red)
        View logoutRow = view.findViewById(R.id.rowLogout);
        if (logoutRow != null) {
            FrameLayout iconFrame = logoutRow.findViewById(R.id.srIconFrame);
            ImageView icon = logoutRow.findViewById(R.id.srIcon);
            TextView name = logoutRow.findViewById(R.id.srName);
            TextView sub = logoutRow.findViewById(R.id.srSub);
            iconFrame.setBackgroundResource(R.drawable.bg_icon_red);
            icon.setImageResource(R.drawable.ic_shop);
            icon.setColorFilter(getResources().getColor(R.color.danger, null));
            name.setText("Log Out");
            name.setTextColor(getResources().getColor(R.color.danger, null));
            sub.setVisibility(View.GONE);
        }
    }

    private void setupSettingsRow(View parent, int rowId, int iconBgRes, int iconTintRes,
                                   int iconRes, String name, String sub) {
        View row = parent.findViewById(rowId);
        if (row == null) return;
        FrameLayout iconFrame = row.findViewById(R.id.srIconFrame);
        ImageView icon = row.findViewById(R.id.srIcon);
        TextView tvName = row.findViewById(R.id.srName);
        TextView tvSub  = row.findViewById(R.id.srSub);
        iconFrame.setBackgroundResource(iconBgRes);
        icon.setImageResource(iconRes);
        icon.setColorFilter(getResources().getColor(iconTintRes, null));
        tvName.setText(name);
        tvSub.setText(sub);
    }
}
