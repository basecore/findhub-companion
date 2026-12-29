package io.github.basecore.findhubcompanion;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MainActivity extends Activity {
    private static final String FIND_HUB = "https://android.com/find";
    private static final String IODE_INFO = "https://blog.iode.tech/find-my-device-find-your-phone-keep-your-privacy/";
    private static final String PREFS = "settings";
    private static final String KEY_AUTO_OPEN = "auto_open";
    private static final String KEY_BROWSER = "browser_package";

    private SharedPreferences prefs;
    private LinearLayout browserRow;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Ui.BACKGROUND);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(Ui.dp(this, 20), Ui.dp(this, 40), Ui.dp(this, 20), Ui.dp(this, 28));
        scroll.addView(page);
        setContentView(scroll);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.ic_launcher_foreground);
        logo.setBackground(Ui.round(this, 0xFF16243A, 32));
        header.addView(logo, new LinearLayout.LayoutParams(Ui.dp(this, 56), Ui.dp(this, 56)));
        TextView name = Ui.text(this, getString(R.string.app_name), 24, Ui.TEXT, true);
        name.setPadding(Ui.dp(this, 16), 0, 0, 0);
        header.addView(name);
        page.addView(header);

        LinearLayout hero = Ui.card(this);
        hero.addView(Ui.text(this, getString(R.string.main_text), 17, Ui.TEXT, false));
        hero.addView(Ui.button(this, getString(R.string.open_find_hub), true, v -> open(FIND_HUB)));
        page.addView(hero);

        LinearLayout settings = Ui.group(this);
        browserRow = Ui.row(this, getString(R.string.browser_label), browserName(prefs.getString(KEY_BROWSER, "")), v -> chooseBrowser());
        settings.addView(browserRow);
        settings.addView(Ui.divider(this));
        LinearLayout autoLine = new LinearLayout(this);
        autoLine.setGravity(Gravity.CENTER_VERTICAL);
        autoLine.setPadding(Ui.dp(this, 20), Ui.dp(this, 14), Ui.dp(this, 20), Ui.dp(this, 14));
        autoLine.addView(Ui.text(this, getString(R.string.auto_open), 16, Ui.TEXT, false), new LinearLayout.LayoutParams(0, -2, 1f));
        Switch auto = new Switch(this);
        auto.setChecked(prefs.getBoolean(KEY_AUTO_OPEN, true));
        auto.setOnCheckedChangeListener((view, checked) -> prefs.edit().putBoolean(KEY_AUTO_OPEN, checked).apply());
        autoLine.addView(auto);
        settings.addView(autoLine);
        page.addView(settings);

        LinearLayout info = Ui.group(this);
        info.addView(Ui.row(this, getString(R.string.privacy_row), getString(R.string.privacy_row_hint), v -> startActivity(new Intent(this, PrivacyActivity.class))));
        info.addView(Ui.divider(this));
        info.addView(Ui.row(this, getString(R.string.iode_row), getString(R.string.iode_row_hint), v -> open(IODE_INFO)));
        page.addView(info);

        TextView footer = Ui.text(this, getString(R.string.footer), 12, Ui.TEXT_SOFT, false);
        footer.setPadding(Ui.dp(this, 4), Ui.dp(this, 20), Ui.dp(this, 4), 0);
        page.addView(footer);

        if (state == null && prefs.getBoolean(KEY_AUTO_OPEN, true)) open(FIND_HUB);
    }

    private Map<String, String> installedBrowsers() {
        Map<String, String> browsers = new LinkedHashMap<>();
        Intent probe = new Intent(Intent.ACTION_VIEW, Uri.parse("https://example.com")).addCategory(Intent.CATEGORY_BROWSABLE);
        PackageManager pm = getPackageManager();
        for (ResolveInfo info : pm.queryIntentActivities(probe, PackageManager.MATCH_ALL)) {
            String pkg = info.activityInfo.packageName;
            if (!pkg.equals(getPackageName()) && !browsers.containsKey(pkg)) browsers.put(pkg, String.valueOf(info.loadLabel(pm)));
        }
        return browsers;
    }

    private String browserName(String pkg) {
        if (pkg == null || pkg.isEmpty()) return getString(R.string.browser_default);
        String label = installedBrowsers().get(pkg);
        return label != null ? label : getString(R.string.browser_default);
    }

    private void chooseBrowser() {
        Map<String, String> browsers = installedBrowsers();
        List<String> packages = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        packages.add("");
        labels.add(getString(R.string.browser_default));
        for (Map.Entry<String, String> entry : browsers.entrySet()) {
            packages.add(entry.getKey());
            labels.add(entry.getValue());
        }
        new AlertDialog.Builder(this)
            .setTitle(R.string.browser_dialog)
            .setItems(labels.toArray(new String[0]), (dialog, index) -> {
                prefs.edit().putString(KEY_BROWSER, packages.get(index)).apply();
                ((TextView) browserRow.getChildAt(1)).setText(labels.get(index));
            })
            .show();
    }

    private boolean view(Uri uri, String pkg) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, uri).addCategory(Intent.CATEGORY_BROWSABLE);
            if (!pkg.isEmpty()) intent.setPackage(pkg);
            startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    private void open(String url) {
        Uri uri = Uri.parse(url);
        String pkg = prefs.getString(KEY_BROWSER, "");
        CustomTabsIntent tab = new CustomTabsIntent.Builder()
            .setShareState(CustomTabsIntent.SHARE_STATE_OFF)
            .setShowTitle(true)
            .setColorScheme(CustomTabsIntent.COLOR_SCHEME_SYSTEM)
            .setDefaultColorSchemeParams(new CustomTabColorSchemeParams.Builder().setToolbarColor(Ui.BACKGROUND).build())
            .build();
        if (!pkg.isEmpty()) tab.intent.setPackage(pkg);
        try {
            tab.launchUrl(this, uri);
        } catch (ActivityNotFoundException first) {
            if (!view(uri, pkg) && !view(uri, "")) Toast.makeText(this, R.string.no_browser, Toast.LENGTH_LONG).show();
        }
    }
}
