package io.github.basecore.findhubcompanion;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

final class Ui {
    static final int BACKGROUND = 0xFFF0F4F9;
    static final int CARD = 0xFFFFFFFF;
    static final int PRIMARY = 0xFF0B57D0;
    static final int PRIMARY_SOFT = 0xFFD3E3FD;
    static final int TEXT = 0xFF1F1F1F;
    static final int TEXT_SOFT = 0xFF444746;

    private Ui() {}

    static int dp(Context c, int value) {
        return Math.round(value * c.getResources().getDisplayMetrics().density);
    }

    static GradientDrawable round(Context c, int color, int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(dp(c, radius));
        return shape;
    }

    static TextView text(Context c, CharSequence value, int sp, int color, boolean bold) {
        TextView view = new TextView(c);
        view.setText(value);
        view.setTextSize(sp);
        view.setTextColor(color);
        view.setLineSpacing(0, 1.15f);
        if (bold) view.setTypeface(Typeface.DEFAULT_BOLD);
        return view;
    }

    static LinearLayout card(Context c) {
        LinearLayout card = new LinearLayout(c);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(c, 20), dp(c, 20), dp(c, 20), dp(c, 20));
        card.setBackground(round(c, CARD, 24));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(c, 12);
        card.setLayoutParams(params);
        return card;
    }

    static Button button(Context c, CharSequence label, boolean primary, View.OnClickListener click) {
        Button button = new Button(c);
        button.setAllCaps(false);
        button.setText(label);
        button.setTextSize(16);
        button.setTextColor(primary ? 0xFFFFFFFF : PRIMARY);
        button.setBackground(round(c, primary ? PRIMARY : PRIMARY_SOFT, 28));
        button.setMinHeight(dp(c, 56));
        button.setOnClickListener(click);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(c, 14);
        button.setLayoutParams(params);
        return button;
    }
}
