package com.example.payflow.app;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.payflow.R;
import com.example.payflow.app.fragments.HistoryFragment;
import com.example.payflow.app.fragments.HomeFragment;
import com.example.payflow.app.fragments.ProfileFragment;
import com.example.payflow.app.fragments.QrFragment;

public class MainActivity extends AppCompatActivity {

    private LinearLayout navHome, navHistory, navQr, navProfile;
    private ImageView navHomeIcon, navHistoryIcon, navQrIcon, navProfileIcon;
    private TextView navHomeLabel, navHistoryLabel, navQrLabel, navProfileLabel;

    private int currentTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupNavigation();

        if (savedInstanceState == null) {
            loadFragment(new HomeFragment(), false);
            updateNavState(0);
        }
    }

    private void initViews() {
        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navQr = findViewById(R.id.navQr);
        navProfile = findViewById(R.id.navProfile);

        navHomeIcon = findViewById(R.id.navHomeIcon);
        navHistoryIcon = findViewById(R.id.navHistoryIcon);
        navQrIcon = findViewById(R.id.navQrIcon);
        navProfileIcon = findViewById(R.id.navProfileIcon);

        navHomeLabel = findViewById(R.id.navHomeLabel);
        navHistoryLabel = findViewById(R.id.navHistoryLabel);
        navQrLabel = findViewById(R.id.navQrLabel);
        navProfileLabel = findViewById(R.id.navProfileLabel);
    }

    private void setupNavigation() {
        navHome.setOnClickListener(v -> switchTab(0));
        navHistory.setOnClickListener(v -> switchTab(1));
        navQr.setOnClickListener(v -> switchTab(2));
        navProfile.setOnClickListener(v -> switchTab(3));
    }

    public void switchTab(int tab) {
        if (currentTab == tab) return;
        currentTab = tab;
        Fragment fragment;
        switch (tab) {
            case 1: fragment = new HistoryFragment(); break;
            case 2: fragment = new QrFragment(); break;
            case 3: fragment = new ProfileFragment(); break;
            default: fragment = new HomeFragment(); break;
        }
        loadFragment(fragment, false);
        updateNavState(tab);
    }

    /** Called from fragments to navigate to a tab */
    public void navigateTo(int tab) {
        switchTab(tab);
    }

    private void loadFragment(Fragment fragment, boolean addToBackStack) {
        FragmentTransaction tx = getSupportFragmentManager().beginTransaction();
        tx.setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out);
        tx.replace(R.id.fragmentContainer, fragment);
        if (addToBackStack) tx.addToBackStack(null);
        tx.commit();
    }

    private void updateNavState(int selected) {
        ImageView[] icons = {navHomeIcon, navHistoryIcon, navQrIcon, navProfileIcon};
        TextView[] labels = {navHomeLabel, navHistoryLabel, navQrLabel, navProfileLabel};

        for (int i = 0; i < 4; i++) {
            boolean active = i == selected;
            int color = ContextCompat.getColor(this, active ? R.color.brand : R.color.t3);
            icons[i].setColorFilter(color);
            labels[i].setTextColor(color);
        }
    }
}

