package com.example.manalomobiledev;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class GWAActivity extends AppCompatActivity {

    private static final double W_PRELIM   = 0.20;
    private static final double W_MIDTERM  = 0.20;
    private static final double W_PREFINAL = 0.20;
    private static final double W_FINALS   = 0.40;

    private EditText etPrelim, etMidterm, etPreFinal, etFinals;
    private LinearLayout cardPrelim, cardMidterm, cardPreFinal, cardFinals;
    private TextView tvGradeResult;
    private View progressFill, progressTrack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gwacalc);

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.statusBarSpacer), (v, insets) -> {
                int top = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top;
                v.getLayoutParams().height = top;
                v.requestLayout();
                return insets;
            });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        tvGradeResult = findViewById(R.id.tvGradeResult);
        progressFill  = findViewById(R.id.progressFill);
        progressTrack = findViewById(R.id.progressTrack);

        etPrelim   = findViewById(R.id.etPrelim);
        etMidterm  = findViewById(R.id.etMidterm);
        etPreFinal = findViewById(R.id.etPreFinal);
        etFinals   = findViewById(R.id.etFinals);

        cardPrelim   = findViewById(R.id.cardPrelim);
        cardMidterm  = findViewById(R.id.cardMidterm);
        cardPreFinal = findViewById(R.id.cardPreFinal);
        cardFinals   = findViewById(R.id.cardFinals);

        setFocusHighlight(etPrelim,   cardPrelim);
        setFocusHighlight(etMidterm,  cardMidterm);
        setFocusHighlight(etPreFinal, cardPreFinal);
        setFocusHighlight(etFinals,   cardFinals);

        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void onTextChanged(CharSequence s, int st, int b, int c) {}
            @Override public void afterTextChanged(Editable s) { recalc(); }
        };

        etPrelim.addTextChangedListener(watcher);
        etMidterm.addTextChangedListener(watcher);
        etPreFinal.addTextChangedListener(watcher);
        etFinals.addTextChangedListener(watcher);
    }

    private double parse(EditText et) {
        String s = et.getText().toString().trim();
        if (s.isEmpty()) return Double.NaN;
        try { return Double.parseDouble(s); }
        catch (NumberFormatException e) { return Double.NaN; }
    }

    private void recalc() {
        double p  = parse(etPrelim);
        double m  = parse(etMidterm);
        double pf = parse(etPreFinal);
        double f  = parse(etFinals);

        double weightedSum = 0;
        double usedWeight  = 0;

        if (!Double.isNaN(p))  { weightedSum += p  * W_PRELIM;   usedWeight += W_PRELIM;   }
        if (!Double.isNaN(m))  { weightedSum += m  * W_MIDTERM;  usedWeight += W_MIDTERM;  }
        if (!Double.isNaN(pf)) { weightedSum += pf * W_PREFINAL; usedWeight += W_PREFINAL; }
        if (!Double.isNaN(f))  { weightedSum += f  * W_FINALS;   usedWeight += W_FINALS;   }

        if (usedWeight == 0) {
            tvGradeResult.setText("—");
            setProgress(0f);
            return;
        }

        double gwa = (usedWeight >= 1.0 - 1e-9)
            ? weightedSum
            : (weightedSum / usedWeight);

        tvGradeResult.setText(String.format(Locale.US, "%.2f%%", gwa));
        setProgress((float) Math.min(Math.max(gwa / 100.0, 0), 1));
    }


    private void setProgress(float fraction) {
        progressTrack.post(() -> {
            int total = progressTrack.getWidth()
                - progressTrack.getPaddingLeft()
                - progressTrack.getPaddingRight();
            ViewGroup.LayoutParams lp = progressFill.getLayoutParams();
            lp.width = fraction > 0 ? Math.max((int) (total * fraction), 20) : 0;
            progressFill.setLayoutParams(lp);
        });
    }

    private void setFocusHighlight(EditText et, View card) {
        et.setOnFocusChangeListener((v, hasFocus) ->
            card.setBackgroundResource(hasFocus
                ? R.drawable.bg_input_focused
                : R.drawable.bg_card));
    }
}
