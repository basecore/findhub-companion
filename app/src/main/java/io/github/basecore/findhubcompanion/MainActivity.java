package io.github.basecore.findhubcompanion;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;

public final class MainActivity extends Activity {
    private static final String FIND_HUB = "https://android.com/find";
    private static final String IODE_INFO = "https://blog.iode.tech/find-my-device-find-your-phone-keep-your-privacy/";
    private static final String PREFS = "settings";
    private static final String KEY_AUTO_OPEN = "auto_open";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Ui.BACKGROUND);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(Ui.dp(this, 20), Ui.dp(this, 36), Ui.dp(this, 20), Ui.dp(this, 28));
        scroll.addView(page);
        setContentView(scroll);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.ic_launcher_foreground);
        logo.setBackground(Ui.round(this, 0xFF16243A, 32));
        header.addView(logo, new LinearLayout.LayoutParams(Ui.dp(this, 64), Ui.dp(this, 64)));
        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setPadding(Ui.dp(this, 16), 0, 0, 0);
        titles.addView(Ui.text(this, getString(R.string.app_name), 24, Ui.TEXT, true));
        titles.addView(Ui.text(this, getString(R.string.subtitle), 14, Ui.TEXT_SOFT, false));
        header.addView(titles, new LinearLayout.LayoutParams(0, -2, 1f));
        page.addView(header);

        LinearLayout main = Ui.card(this);
        main.addView(Ui.text(this, getString(R.string.main_text), 16, Ui.TEXT, false));
        main.addView(Ui.button(this, getString(R.string.open_find_hub), true, v -> open(FIND_HUB)));
        Switch auto = new Switch(this);
        auto.setText(R.string.auto_open);
        auto.setTextSize(15);
        auto.setTextColor(Ui.TEXT);
        auto.setChecked(prefs.getBoolean(KEY_AUTO_OPEN, true));
        auto.setOnCheckedChangeListener((view, checked) -> prefs.edit().putBoolean(KEY_AUTO_OPEN, checked).apply());
        auto.setPadding(0, Ui.dp(this, 18), 0, 0);
        main.addView(auto);
        page.addView(main);

        LinearLayout privacy = Ui.card(this);
        privacy.addView(Ui.text(this, getString(R.string.privacy_title), 18, Ui.TEXT, true));
        privacy.addView(Ui.text(this, getString(R.string.privacy_summary), 15, Ui.TEXT_SOFT, false));
        privacy.addView(Ui.button(this, getString(R.string.privacy_button), false, v -> startActivity(new Intent(this, PrivacyActivity.class))));
        page.addView(privacy);

        LinearLayout iode = Ui.card(this);
        iode.addView(Ui.text(this, getString(R.string.iode_title), 18, Ui.TEXT, true));
        iode.addView(Ui.text(this, getString(R.string.iode_text), 15, Ui.TEXT_SOFT, false));
        iode.addView(Ui.button(this, getString(R.string.iode_button), false, v -> open(IODE_INFO)));
        page.addView(iode);

        TextView footer = Ui.text(this, getString(R.string.footer), 12, Ui.TEXT_SOFT, false);
        footer.setPadding(0, Ui.dp(this, 18), 0, 0);
        page.addView(footer);

        if (state == null && prefs.getBoolean(KEY_AUTO_OPEN, true)) open(FIND_HUB);
    }

    private void open(String url) {
        Uri uri = Uri.parse(url);
        try {
            CustomTabsIntent tab = new CustomTabsIntent.Builder()
                .setShareState(CustomTabsIntent.SHARE_STATE_OFF)
                .setShowTitle(true)
                .setColorScheme(CustomTabsIntent.COLOR_SCHEME_SYSTEM)
                .setDefaultColorSchemeParams(new CustomTabColorSchemeParams.Builder().setToolbarColor(Ui.BACKGROUND).build())
                .build();
            tab.launchUrl(this, uri);
        } catch (ActivityNotFoundException first) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, uri).addCategory(Intent.CATEGORY_BROWSABLE));
            } catch (ActivityNotFoundException second) {
                Toast.makeText(this, R.string.no_browser, Toast.LENGTH_LONG).show();
            }
        }
    }
}
