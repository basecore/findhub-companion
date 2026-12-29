package io.github.basecore.findhubcompanion;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;

public final class PrivacyActivity extends Activity {
    private static final int[][] SECTIONS = {
        {R.string.p1_title, R.string.p1_body},
        {R.string.p2_title, R.string.p2_body},
        {R.string.p3_title, R.string.p3_body},
        {R.string.p4_title, R.string.p4_body},
        {R.string.p5_title, R.string.p5_body},
        {R.string.p6_title, R.string.p6_body}
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Ui.BACKGROUND);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(Ui.dp(this, 20), Ui.dp(this, 36), Ui.dp(this, 20), Ui.dp(this, 28));
        scroll.addView(page);
        setContentView(scroll);

        page.addView(Ui.text(this, getString(R.string.privacy_screen_title), 26, Ui.TEXT, true));
        for (int[] section : SECTIONS) {
            LinearLayout card = Ui.card(this);
            card.addView(Ui.text(this, getString(section[0]), 18, Ui.TEXT, true));
            card.addView(Ui.text(this, getString(section[1]), 15, Ui.TEXT_SOFT, false));
            page.addView(card);
        }
        page.addView(Ui.button(this, getString(R.string.back), true, v -> finish()));
    }
}
