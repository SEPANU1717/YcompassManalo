package com.example.payflow.app.fragments;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;

import com.example.payflow.R;

public class HistoryFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_history, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupFilterChips(view);
        populateTransactions(view);
    }

    private void setupFilterChips(View view) {
        int[] chipIds = {R.id.filterAll, R.id.filterSent, R.id.filterReceived, R.id.filterBills, R.id.filterCashin};

        // Set initial active state for "All" chip
        TextView defaultChip = view.findViewById(R.id.filterAll);
        if (defaultChip != null) {
            defaultChip.setBackgroundResource(R.drawable.bg_filter_chip_active);
            defaultChip.setTextColor(getResources().getColor(android.R.color.white, null));
        }

        for (int id : chipIds) {
            TextView chip = view.findViewById(id);
            if (chip != null) {
                chip.setOnClickListener(v -> {
                    for (int cid : chipIds) {
                        TextView c = view.findViewById(cid);
                        if (c != null) {
                            if (c == v) {
                                c.setBackgroundResource(R.drawable.bg_filter_chip_active);
                                c.setTextColor(getResources().getColor(android.R.color.white, null));
                            } else {
                                c.setBackgroundResource(R.drawable.bg_filter_chip);
                                c.setTextColor(getResources().getColor(R.color.t2, null));
                            }
                        }
                    }
                });
            }
        }
    }

    private void populateTransactions(View view) {
        setTx(view, R.id.htx1, R.color.success_soft, R.color.success, R.drawable.ic_cashin,
                "Cash In — BDO", "8:32 AM • Ref: TXN20241201", "+₱5,000", true);
        setTx(view, R.id.htx2, R.color.brand_soft, R.color.brand, R.drawable.ic_send_qa,
                "To: Juan dela Cruz", "7:15 AM • 09171234567", "-₱1,200", false);
        setTx(view, R.id.htx3, R.color.warn_soft, R.color.warn, R.drawable.ic_bills,
                "Meralco Bill", "3:00 PM • Acct: 1234-5678", "-₱3,450", false);
        setTx(view, R.id.htx4, R.color.ic_purple_bg, R.color.ic_purple, R.drawable.ic_load,
                "Buy Load — Globe", "11:22 AM • 09281234567", "-₱100", false);
        setTx(view, R.id.htx5, R.color.success_soft, R.color.success, R.drawable.ic_cashin,
                "Received — Ana Reyes", "9:05 AM • 09191234567", "+₱500", true);
    }

    private void setTx(View parent, int txId, int bgColor, int iconTint, int iconRes,
                       String name, String date, String amt, boolean isCredit) {
        View tx = parent.findViewById(txId);
        if (tx == null) return;
        FrameLayout frame = tx.findViewById(R.id.txIconFrame);
        ImageView icon = tx.findViewById(R.id.txIcon);
        TextView tvName = tx.findViewById(R.id.txName);
        TextView tvDate = tx.findViewById(R.id.txDate);
        TextView tvAmt  = tx.findViewById(R.id.txAmount);

        Drawable bg = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_tx_icon, null);
        if (bg != null) {
            bg.mutate().setTint(getResources().getColor(bgColor, null));
            frame.setBackground(bg);
        }
        icon.setImageResource(iconRes);
        icon.setColorFilter(getResources().getColor(iconTint, null));
        tvName.setText(name);
        tvDate.setText(date);
        tvAmt.setText(amt);
        tvAmt.setTextColor(getResources().getColor(isCredit ? R.color.success : R.color.t1, null));
    }
}
