package com.example.payflow.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.payflow.app.CashInActivity;
import com.example.payflow.app.MainActivity;
import com.example.payflow.app.PayBillsActivity;
import com.example.payflow.app.BuyLoadActivity;
import com.example.payflow.app.SendMoneyActivity;
import com.example.payflow.R;
import com.example.payflow.app.adapters.BannerAdapter;
import com.example.payflow.app.models.BannerItem;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private ViewPager2 bannerPager;
    private LinearLayout dotsLayout;
    private Handler autoSlideHandler = new Handler(Looper.getMainLooper());
    private Runnable autoSlideRunnable;
    private int currentBannerPos = 0;
    private List<BannerItem> banners;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupQuickActions(view);
        setupBannerSlider(view);
        setupTransactions(view);

        // Balance action buttons
        view.findViewById(R.id.btnSend).setOnClickListener(v ->
                startActivity(new Intent(getActivity(), SendMoneyActivity.class)));
        view.findViewById(R.id.btnReceive).setOnClickListener(v ->
                ((MainActivity) requireActivity()).navigateTo(2));
        view.findViewById(R.id.btnQrShortcut).setOnClickListener(v ->
                ((MainActivity) requireActivity()).navigateTo(2));
        view.findViewById(R.id.tvSeeAllTx).setOnClickListener(v ->
                ((MainActivity) requireActivity()).navigateTo(1));
    }

    private void setupQuickActions(View view) {
        // Row 1
        setupQaItem(view, R.id.qaItemCashIn, R.drawable.bg_icon_green, R.drawable.ic_cashin, "Cash In",
                v -> startActivity(new Intent(getActivity(), CashInActivity.class)));
        setupQaItem(view, R.id.qaItemSend, R.drawable.bg_icon_blue, R.drawable.ic_send_qa, "Send Money",
                v -> startActivity(new Intent(getActivity(), SendMoneyActivity.class)));
        setupQaItem(view, R.id.qaItemBills, R.drawable.bg_icon_warn, R.drawable.ic_bills, "Pay Bills",
                v -> startActivity(new Intent(getActivity(), PayBillsActivity.class)));
        setupQaItem(view, R.id.qaItemLoad, R.drawable.bg_icon_purple, R.drawable.ic_load, "Buy Load",
                v -> startActivity(new Intent(getActivity(), BuyLoadActivity.class)));
        // Row 2
        setupQaItem(view, R.id.qaItemSavings, R.drawable.bg_icon_teal, R.drawable.ic_savings, "Savings",
                v -> Toast.makeText(getContext(), "Savings coming soon!", Toast.LENGTH_SHORT).show());
        setupQaItem(view, R.id.qaItemDonate, R.drawable.bg_icon_pink, R.drawable.ic_donate, "Donate",
                v -> Toast.makeText(getContext(), "Donate coming soon!", Toast.LENGTH_SHORT).show());
        setupQaItem(view, R.id.qaItemDelivery, R.drawable.bg_icon_slate, R.drawable.ic_delivery, "Delivery",
                v -> Toast.makeText(getContext(), "Delivery coming soon!", Toast.LENGTH_SHORT).show());
        setupQaItem(view, R.id.qaItemShop, R.drawable.bg_icon_red, R.drawable.ic_shop, "Shop",
                v -> Toast.makeText(getContext(), "Shop coming soon!", Toast.LENGTH_SHORT).show());
    }

    private void setupQaItem(View parent, int itemId, int iconBgRes, int iconRes, String label,
                              View.OnClickListener listener) {
        View item = parent.findViewById(itemId);
        if (item == null) return;
        FrameLayout iconFrame = item.findViewById(R.id.qaIconFrame);
        ImageView icon = item.findViewById(R.id.qaIcon);
        TextView lbl = item.findViewById(R.id.qaLabel);
        iconFrame.setBackgroundResource(iconBgRes);
        icon.setImageResource(iconRes);
        lbl.setText(label);
        item.setOnClickListener(listener);
    }

    private void setupBannerSlider(View view) {
        bannerPager = view.findViewById(R.id.bannerPager);
        dotsLayout = view.findViewById(R.id.dotsLayout);

        banners = new ArrayList<>();
        banners.add(new BannerItem(R.drawable.bg_banner1, "Limited Offer", "Zero Fees on\nAll Transfers", "Until December 31 only"));
        banners.add(new BannerItem(R.drawable.bg_banner2, "Cashback", "Earn 5% Back\non Bills", "Pay electricity, water & more"));
        banners.add(new BannerItem(R.drawable.bg_banner3, "New", "Savings Goal\nFeature is Live", "Save smarter with auto-save"));
        banners.add(new BannerItem(R.drawable.bg_banner4, "Refer & Earn", "Get ₱50 for\nEvery Friend", "Share your referral code now"));

        BannerAdapter adapter = new BannerAdapter(banners);
        bannerPager.setAdapter(adapter);
        bannerPager.setOffscreenPageLimit(1);

        // Page transformer for peek effect
        bannerPager.setPageTransformer((page, position) -> {
            float absPos = Math.abs(position);
            page.setAlpha(1 - absPos * 0.2f);
            page.setScaleY(1 - absPos * 0.04f);
        });

        // Setup dots
        buildDots(0);

        bannerPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                currentBannerPos = position;
                buildDots(position);
            }
        });

        startAutoSlide();
    }

    private void buildDots(int active) {
        if (dotsLayout == null) return;
        dotsLayout.removeAllViews();
        for (int i = 0; i < banners.size(); i++) {
            View dot = new View(getContext());
            int width = (i == active) ? dpToPx(18) : dpToPx(6);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(width, dpToPx(6));
            lp.setMargins(dpToPx(3), 0, dpToPx(3), 0);
            dot.setLayoutParams(lp);
            dot.setBackgroundResource(i == active ? R.drawable.dot_active : R.drawable.dot_inactive);
            dotsLayout.addView(dot);
        }
    }

    private void startAutoSlide() {
        autoSlideRunnable = () -> {
            if (banners == null || bannerPager == null) return;
            int next = (currentBannerPos + 1) % banners.size();
            bannerPager.setCurrentItem(next, true);
            autoSlideHandler.postDelayed(autoSlideRunnable, 3200);
        };
        autoSlideHandler.postDelayed(autoSlideRunnable, 3200);
    }

    private void setupTransactions(View view) {
        // TX 1
        setupTx(view, R.id.tx1, R.drawable.bg_icon_green, R.drawable.ic_cashin,
                "Cash In — BDO", "Today, 8:32 AM", "+₱5,000", true);
        // TX 2
        setupTxCustomBg(view, R.id.tx2, R.color.brand_soft, R.color.brand,
                R.drawable.ic_send_qa, "To: Juan dela Cruz", "Today, 7:15 AM", "-₱1,200", false);
        // TX 3
        setupTxCustomBg(view, R.id.tx3, R.color.warn_soft, R.color.warn,
                R.drawable.ic_bills, "Meralco Bill", "Yesterday, 3:00 PM", "-₱3,450", false);
    }

    private void setupTx(View parent, int txId, int iconBgRes, int iconRes,
                         String name, String date, String amt, boolean isCredit) {
        View tx = parent.findViewById(txId);
        if (tx == null) return;
        FrameLayout frame = tx.findViewById(R.id.txIconFrame);
        ImageView icon = tx.findViewById(R.id.txIcon);
        TextView tvName = tx.findViewById(R.id.txName);
        TextView tvDate = tx.findViewById(R.id.txDate);
        TextView tvAmt = tx.findViewById(R.id.txAmount);
        frame.setBackgroundResource(iconBgRes);
        icon.setImageResource(iconRes);
        tvName.setText(name);
        tvDate.setText(date);
        tvAmt.setText(amt);
        tvAmt.setTextColor(getResources().getColor(isCredit ? R.color.success : R.color.t1, null));
    }

    private void setupTxCustomBg(View parent, int txId, int bgColorRes, int iconTintRes,
                                  int iconRes, String name, String date, String amt, boolean isCredit) {
        View tx = parent.findViewById(txId);
        if (tx == null) return;
        FrameLayout frame = tx.findViewById(R.id.txIconFrame);
        ImageView icon = tx.findViewById(R.id.txIcon);
        TextView tvName = tx.findViewById(R.id.txName);
        TextView tvDate = tx.findViewById(R.id.txDate);
        TextView tvAmt = tx.findViewById(R.id.txAmount);
        frame.setBackgroundColor(getResources().getColor(bgColorRes, null));
        // round it programmatically
        frame.setBackground(getResources().getDrawable(R.drawable.bg_tx_icon, null));
        frame.getBackground().setTint(getResources().getColor(bgColorRes, null));
        icon.setImageResource(iconRes);
        icon.setColorFilter(getResources().getColor(iconTintRes, null));
        tvName.setText(name);
        tvDate.setText(date);
        tvAmt.setText(amt);
        tvAmt.setTextColor(getResources().getColor(isCredit ? R.color.success : R.color.t1, null));
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    @Override
    public void onPause() {
        super.onPause();
        autoSlideHandler.removeCallbacks(autoSlideRunnable);
    }

    @Override
    public void onResume() {
        super.onResume();
        startAutoSlide();
    }
}
