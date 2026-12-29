package io.github.basecore.findhubcompanion;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class MainActivity extends BaseActivity {
    static final String EXTRA_OPEN_AFTER_SETUP = "io.github.basecore.findhubcompanion.OPEN_AFTER_SETUP";
    private static final String IODE_INFO = "https://blog.iode.tech/find-my-device-find-your-phone-keep-your-privacy/";
    private static final String PROJECT = "https://github.com/basecore/findhub-companion";
    private static final String MAIL = "mailto:basecore@gmx.de";
    private static final String[] LANGUAGES = {"auto", "de", "en", "fr"};

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        if (state == null && !openAfterSetup(getIntent())) {
            if (Settings.guideAtStart(this)) startActivity(new Intent(this, ChooserActivity.class));
            else if (Settings.autoOpen(this)) Browsers.open(this, Settings.url(this));
        }
    }

    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        openAfterSetup(intent);
    }

    private boolean openAfterSetup(Intent intent) {
        String service = intent.getStringExtra(EXTRA_OPEN_AFTER_SETUP);
        if (!Settings.GOOGLE.equals(service) && !Settings.APPLE.equals(service)) return false;
        intent.removeExtra(EXTRA_OPEN_AFTER_SETUP);
        Browsers.open(this, Settings.openUrl(this, service));
        return true;
    }

    @Override protected void onResume() {
        super.onResume();
        setContentView(buildPage());
    }

    private String languageName(String code) {
        if ("de".equals(code)) return "Deutsch";
        if ("en".equals(code)) return "English";
        if ("fr".equals(code)) return "Français";
        return getString(R.string.lang_auto);
    }

    private String versionText() {
        try {
            PackageInfo info = getPackageManager().getPackageInfo(getPackageName(), 0);
            return getString(R.string.about_version_value, info.versionName, info.versionCode);
        } catch (Exception e) {
            return "?";
        }
    }

    private void writeMail() {
        try {
            startActivity(new Intent(Intent.ACTION_SENDTO, Uri.parse(MAIL)));
        } catch (Exception e) {
            Toast.makeText(this, R.string.no_mail_app, Toast.LENGTH_LONG).show();
        }
    }

    private ScrollView buildPage() {
        boolean apple = Settings.APPLE.equals(Settings.service(this));
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Ui.BACKGROUND);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(Ui.dp(this, 20), Ui.dp(this, 40), Ui.dp(this, 20), Ui.dp(this, 28));
        scroll.addView(page);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.addView(Ui.serviceIcon(this, Settings.service(this), 56));
        TextView name = Ui.text(this, getString(R.string.app_name), 24, Ui.TEXT, true);
        name.setPadding(Ui.dp(this, 16), 0, 0, 0);
        header.addView(name);
        page.addView(header);

        LinearLayout hero = Ui.card(this);
        hero.addView(Ui.text(this, getString(apple ? R.string.main_text_apple : R.string.main_text), 17, Ui.TEXT, false));
        hero.addView(Ui.button(this, getString(apple ? R.string.open_icloud : R.string.open_find_hub), true, v -> Browsers.open(this, Settings.url(this))));
        page.addView(hero);
        if (!apple) page.addView(Ui.note(this));

        LinearLayout settings = Ui.group(this);
        settings.addView(Ui.row(this, getString(R.string.service_label), getString(apple ? R.string.svc_apple : R.string.svc_google), v -> chooseService()));
        if (!apple) {
            settings.addView(Ui.divider(this));
            settings.addView(Ui.row(this, getString(R.string.account_label), Settings.accountLabel(this), v -> startActivity(new Intent(this, AccountPickerActivity.class))));
        }
        settings.addView(Ui.divider(this));
        settings.addView(Ui.row(this, getString(R.string.browser_label), Browsers.name(this, Settings.browser(this)), v -> chooseBrowser()));
        settings.addView(Ui.divider(this));
        settings.addView(Ui.row(this, getString(R.string.language_label), languageName(Settings.language(this)), v -> chooseLanguage()));
        settings.addView(Ui.divider(this));
        settings.addView(Rows.switchHint(this, getString(R.string.guide_at_start), getString(R.string.guide_at_start_hint), Settings.guideAtStart(this), (view, checked) -> Settings.setGuideAtStart(this, checked)));
        settings.addView(Ui.divider(this));
        settings.addView(Rows.switchHint(this, getString(apple ? R.string.auto_open_apple : R.string.auto_open_google), getString(R.string.auto_open_hint), Settings.autoOpen(this), (view, checked) -> Settings.setAutoOpen(this, checked)));
        page.addView(settings);

        LinearLayout info = Ui.group(this);
        info.addView(Ui.row(this, getString(R.string.guide_row), getString(R.string.guide_row_hint), v -> startActivity(new Intent(this, ChooserActivity.class))));
        info.addView(Ui.divider(this));
        info.addView(Ui.row(this, getString(R.string.privacy_row), getString(R.string.privacy_row_hint), v -> startActivity(new Intent(this, PrivacyActivity.class))));
        info.addView(Ui.divider(this));
        info.addView(Ui.row(this, getString(R.string.iode_row), getString(R.string.iode_row_hint), v -> Browsers.open(this, IODE_INFO)));
        page.addView(info);

        LinearLayout about = Ui.group(this);
        about.addView(Ui.row(this, getString(R.string.about_version), versionText(), null));
        about.addView(Ui.divider(this));
        about.addView(Ui.row(this, getString(R.string.about_github), getString(R.string.about_github_hint), v -> Browsers.open(this, PROJECT)));
        about.addView(Ui.divider(this));
        about.addView(Ui.row(this, getString(R.string.about_author), getString(R.string.about_author_value), v -> writeMail()));
        page.addView(about);

        page.addView(Ui.button(this, getString(R.string.close_app), false, v -> finishAndRemoveTask()));

        TextView footer = Ui.text(this, getString(R.string.footer) + "\n" + getString(R.string.about_ai), 12, Ui.TEXT_SOFT, false);
        footer.setPadding(Ui.dp(this, 4), Ui.dp(this, 20), Ui.dp(this, 4), 0);
        page.addView(footer);
        return scroll;
    }

    private void chooseService() {
        String[] labels = {getString(R.string.svc_google), getString(R.string.svc_apple)};
        Ui.sheet(this, getString(R.string.service_label), labels, null, index -> {
            Settings.setService(this, index == 0 ? Settings.GOOGLE : Settings.APPLE);
            setContentView(buildPage());
        }, null);
    }

    private void chooseLanguage() {
        String[] labels = new String[LANGUAGES.length];
        for (int i = 0; i < labels.length; i++) labels[i] = languageName(LANGUAGES[i]);
        Ui.sheet(this, getString(R.string.language_label), labels, null, index -> {
            Settings.setLanguage(this, LANGUAGES[index]);
            recreate();
        }, null);
    }

    private void chooseBrowser() {
        Map<String, String> browsers = Browsers.installed(this);
        List<String> packages = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        packages.add("");
        labels.add(getString(R.string.browser_default));
        for (Map.Entry<String, String> entry : browsers.entrySet()) {
            packages.add(entry.getKey());
            labels.add(entry.getValue());
        }
        Ui.sheet(this, getString(R.string.browser_dialog), labels.toArray(new String[0]), null, index -> {
            Settings.setBrowser(this, packages.get(index));
            setContentView(buildPage());
        }, null);
    }
}
