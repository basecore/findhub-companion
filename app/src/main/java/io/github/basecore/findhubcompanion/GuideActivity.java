package io.github.basecore.findhubcompanion;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public final class GuideActivity extends BaseActivity {
    private static final int[][] GOOGLE_STEPS = {
        {R.drawable.ic_step_phone, R.string.g1_t, R.string.g1_b},
        {R.drawable.ic_step_account, R.string.g2_t, R.string.g2_b},
        {R.drawable.ic_step_tracker, R.string.g3_t, R.string.g3_b},
        {R.drawable.ic_step_app, R.string.g3b_t, R.string.g3b_b},
        {R.drawable.ic_step_settings, R.string.g4_t, R.string.g4_b},
        {R.drawable.ic_step_check, R.string.g5_t, R.string.g5_b},
        {R.drawable.ic_step_browser, R.string.g6_t, R.string.g6_b}
    };
    private static final int[][] APPLE_STEPS = {
        {R.drawable.ic_step_phone, R.string.a1_t, R.string.a1_b},
        {R.drawable.ic_step_tracker, R.string.a2_t, R.string.a2_b},
        {R.drawable.ic_step_app, R.string.a3_t, R.string.a3_b},
        {R.drawable.ic_step_browser, R.string.a4_t, R.string.a4_b},
        {R.drawable.ic_step_swap, R.string.a5_t, R.string.a5_b}
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        String service = Settings.APPLE.equals(getIntent().getStringExtra("service")) ? Settings.APPLE : Settings.GOOGLE;
        boolean apple = Settings.APPLE.equals(service);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Ui.BACKGROUND);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(Ui.dp(this, 20), Ui.dp(this, 40), Ui.dp(this, 20), Ui.dp(this, 28));
        scroll.addView(page);
        setContentView(scroll);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.addView(Ui.serviceIcon(this, service, 56));
        TextView title = Ui.text(this, getString(apple ? R.string.guide_apple_title : R.string.guide_google_title), 22, Ui.TEXT, true);
        title.setPadding(Ui.dp(this, 16), 0, 0, 0);
        header.addView(title, new LinearLayout.LayoutParams(0, -2, 1f));
        page.addView(header);
        if (!apple) page.addView(Ui.note(this));

        int[][] steps = apple ? APPLE_STEPS : GOOGLE_STEPS;
        for (int i = 0; i < steps.length; i++) {
            LinearLayout card = Ui.card(this);
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.addView(Ui.icon(this, steps[i][0], Ui.PRIMARY_SOFT, 52, 10));
            LinearLayout texts = new LinearLayout(this);
            texts.setOrientation(LinearLayout.VERTICAL);
            texts.setPadding(Ui.dp(this, 16), 0, 0, 0);
            texts.addView(Ui.text(this, (i + 1) + ". " + getString(steps[i][1]), 17, Ui.TEXT, true));
            TextView body = Ui.text(this, getString(steps[i][2]), 14, Ui.TEXT_SOFT, false);
            body.setPadding(0, Ui.dp(this, 4), 0, 0);
            texts.addView(body);
            card.addView(texts, new LinearLayout.LayoutParams(0, -2, 1f));
            page.addView(card);
        }

        LinearLayout options = Ui.group(this);
        options.addView(Ui.switchRow(this, getString(R.string.guide_at_start), Settings.guideAtStart(this), (view, checked) -> Settings.setGuideAtStart(this, checked)));
        page.addView(options);
        if (!apple) page.addView(Ui.button(this, getString(R.string.pick_account), false, v -> startActivity(new Intent(this, AccountPickerActivity.class))));
        page.addView(Ui.button(this, getString(apple ? R.string.open_icloud : R.string.open_find_hub), true, v -> Browsers.open(this, Settings.openUrl(this, service))));
        page.addView(Ui.button(this, getString(R.string.done), false, v -> {
            Intent intent = new Intent(this, MainActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    .putExtra(MainActivity.EXTRA_OPEN_AFTER_SETUP, service);
            startActivity(intent);
            finish();
        }));
    }
}
