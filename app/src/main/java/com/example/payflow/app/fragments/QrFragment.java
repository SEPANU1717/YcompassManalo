package com.example.payflow.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.payflow.R;
import com.example.payflow.app.SendMoneyActivity;
import com.example.payflow.app.QrView;

public class QrFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_qr, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        View panelMyQr = view.findViewById(R.id.panelMyQr);
        TextView tabMyQr = view.findViewById(R.id.tabMyQr);
        TextView tabScanQr = view.findViewById(R.id.tabScanQr);
        View tabIndicator = view.findViewById(R.id.tabIndicator);

        // Add QR code view programmatically
        LinearLayout qrBox = view.findViewById(R.id.qrBox);
        if (qrBox != null) {
            QrView qrView = new QrView(requireContext());
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.MATCH_PARENT);
            qrView.setLayoutParams(lp);
            qrBox.addView(qrView);
        }

        tabMyQr.setOnClickListener(v -> {
            panelMyQr.setVisibility(View.VISIBLE);
            tabMyQr.setTextColor(getResources().getColor(R.color.brand, null));
            tabScanQr.setTextColor(getResources().getColor(R.color.t3, null));
        });

        tabScanQr.setOnClickListener(v -> {
            // Just show a toast or keep QR visible since we don't have camera
            tabScanQr.setTextColor(getResources().getColor(R.color.brand, null));
            tabMyQr.setTextColor(getResources().getColor(R.color.t3, null));
        });
    }
}
