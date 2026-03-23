package com.example.payflow.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class QrView extends View {

    private Paint darkPaint, lightPaint;

    private static final int[] PATTERN = {
        1,1,1,1,1,1,1,0,1,0,1,0,1,1,0,
        1,0,0,0,0,0,1,0,0,1,0,1,0,0,1,
        1,0,1,1,1,0,1,0,1,0,1,0,1,0,1,
        1,0,1,1,1,0,1,0,0,1,0,1,0,1,0,
        1,0,1,1,1,0,1,0,1,1,1,0,1,1,1,
        1,0,0,0,0,0,1,0,0,0,1,0,0,0,1,
        1,1,1,1,1,1,1,0,1,0,1,0,1,1,1,
        0,0,0,0,0,0,0,0,1,1,0,1,0,0,0,
        1,0,1,1,0,1,1,1,1,0,1,1,0,1,1,
        0,1,0,1,0,0,0,0,0,1,0,0,1,0,1,
        1,1,1,0,1,0,1,1,1,0,1,0,1,1,0,
        0,0,0,1,0,1,0,1,0,1,0,1,0,0,1,
        1,1,1,1,1,0,1,1,1,0,1,1,0,1,1,
        0,0,0,0,0,1,0,0,0,1,0,0,1,0,0,
        1,0,1,0,1,0,1,1,1,0,1,0,1,1,1
    };

    private static final int COLS = 15;

    public QrView(Context context) {
        super(context);
        init();
    }

    public QrView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public QrView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        darkPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        darkPaint.setColor(Color.parseColor("#1A1C20"));

        lightPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        lightPaint.setColor(Color.TRANSPARENT);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width  = getWidth()  - getPaddingLeft() - getPaddingRight();
        int height = getHeight() - getPaddingTop()  - getPaddingBottom();

        float cellW = (float) width  / COLS;
        float cellH = (float) height / COLS;
        float radius = Math.min(cellW, cellH) * 0.15f;

        for (int i = 0; i < PATTERN.length; i++) {
            int col = i % COLS;
            int row = i / COLS;

            float left   = getPaddingLeft()  + col * cellW + 1;
            float top    = getPaddingTop()   + row * cellH + 1;
            float right  = left + cellW - 2;
            float bottom = top  + cellH - 2;

            if (PATTERN[i] == 1) {
                canvas.drawRoundRect(left, top, right, bottom, radius, radius, darkPaint);
            }
        }
    }
}
