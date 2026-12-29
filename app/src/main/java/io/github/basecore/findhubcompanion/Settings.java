package io.github.basecore.findhubcompanion;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import java.util.Locale;

final class Settings {
    static final String GOOGLE = "google";
    static final String APPLE = "apple";
    static final String APPLE_URL = "https://www.icloud.com/find";
    static final String GOOGLE_PREFIX = "https://www.google.com/android/find/";
    static final int ACCOUNT_COUNT = 6;

    private Settings() {}

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("settings", Context.MODE_PRIVATE);
    }

    static Context wrap(Context base) {
        String lang = prefs(base).getString("language", "auto");
        if ("auto".equals(lang)) return base;
        Configuration config = new Configuration(base.getResources().getConfiguration());
        config.setLocale(new Locale(lang));
        return base.createConfigurationContext(config);
    }

    static String language(Context c) {
        return prefs(c).getString("language", "auto");
    }

    static void setLanguage(Context c, String language) {
        prefs(c).edit().putString("language", language).apply();
    }

    static String service(Context c) {
        return APPLE.equals(prefs(c).getString("service", GOOGLE)) ? APPLE : GOOGLE;
    }

    static void setService(Context c, String service) {
        prefs(c).edit().putString("service", service).apply();
    }

    static String googleEmail(Context c) {
        return prefs(c).getString("google_email", "");
    }

    static void setGoogleEmail(Context c, String email) {
        prefs(c).edit().putString("google_email", email).apply();
    }

    static boolean hasGoogleAccount(Context c) {
        return prefs(c).contains("google_account") || !googleEmail(c).isEmpty();
    }

    static int googleAccount(Context c) {
        int value = prefs(c).getInt("google_account", 0);
        return value >= 0 && value < 100 ? value : 0;
    }

    static void setGoogleAccount(Context c, int value) {
        prefs(c).edit().putInt("google_account", value).remove("google_email").apply();
    }

    static String accountLabel(Context c) {
        String email = googleEmail(c);
        return email.isEmpty() ? c.getString(R.string.account_value, googleAccount(c) + 1) : email;
    }

    static String openUrl(Context c, String service) {
        if (APPLE.equals(service)) return APPLE_URL;
        String email = googleEmail(c);
        if (!email.isEmpty()) return GOOGLE_PREFIX + "?authuser=" + Uri.encode(email);
        return GOOGLE_PREFIX + "u/" + googleAccount(c) + "/";
    }

    static String url(Context c) {
        return openUrl(c, service(c));
    }

    static boolean guideAtStart(Context c) {
        return prefs(c).getBoolean("guide_at_start", true);
    }

    static void setGuideAtStart(Context c, boolean value) {
        prefs(c).edit().putBoolean("guide_at_start", value).apply();
    }

    static boolean autoOpen(Context c) {
        return prefs(c).getBoolean("auto_open", true);
    }

    static void setAutoOpen(Context c, boolean value) {
        prefs(c).edit().putBoolean("auto_open", value).apply();
    }

    static String browser(Context c) {
        return prefs(c).getString("browser_package", "");
    }

    static void setBrowser(Context c, String pkg) {
        prefs(c).edit().putString("browser_package", pkg).apply();
    }
}
