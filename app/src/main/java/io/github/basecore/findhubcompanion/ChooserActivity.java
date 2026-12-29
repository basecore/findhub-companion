package io.github.basecore.findhubcompanion;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public final class ChooserActivity extends BaseActivity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Ui.BACKGROUND);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(Ui.dp(this, 20), Ui.dp(this, 40), Ui.dp(this, 20), Ui.dp(this, 28));
        scroll.addView(page);
        setContentView(scroll);

        page.addView(Ui.text(this, getString(R.string.chooser_title), 26, Ui.TEXT, true));
        TextView sub = Ui.text(this, getString(R.string.chooser_sub), 15, Ui.TEXT_SOFT, false);
        sub.setPadding(0, Ui.dp(this, 8), 0, Ui.dp(this, 6));
        page.addView(sub);
        page.addView(serviceCard(Settings.GOOGLE, R.string.svc_google, R.string.svc_google_hint));
        page.addView(serviceCard(Settings.APPLE, R.string.svc_apple, R.string.svc_apple_hint));

        LinearLayout options = Ui.group(this);
        options.addView(Ui.switchRow(this, getString(R.string.guide_at_start), Settings.guideAtStart(this), (view, checked) -> Settings.setGuideAtStart(this, checked)));
        page.addView(options);
        page.addView(Ui.button(this, getString(R.string.skip_open), false, v -> {
            Browsers.open(this, Settings.url(this));
            finish();
        }));
    }

    private LinearLayout serviceCard(String service, int title, int hint) {
        LinearLayout card = Ui.card(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.addView(Ui.serviceIcon(this, service, 64));
        LinearLayout texts = new LinearLayout(this);
        texts.setOrientation(LinearLayout.VERTICAL);
        texts.setPadding(Ui.dp(this, 16), 0, 0, 0);
        texts.addView(Ui.text(this, getString(title), 19, Ui.TEXT, true));
        texts.addView(Ui.text(this, getString(hint), 14, Ui.TEXT_SOFT, false));
        card.addView(texts, new LinearLayout.LayoutParams(0, -2, 1f));
        Ui.ripple(card);
        card.setOnClickListener(v -> {
            Settings.setService(this, service);
            if (Settings.GOOGLE.equals(service) && !Settings.hasGoogleAccount(this)) {
                startActivity(new Intent(this, AccountPickerActivity.class).putExtra("then_guide", true));
            } else {
                startActivity(new Intent(this, GuideActivity.class).putExtra("service", service));
            }
        });
        return card;
    }
}
