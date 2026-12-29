package io.github.basecore.findhubcompanion;

import android.content.Context;
import android.content.SharedPreferences;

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

    static String service(Context c) {
        return APPLE.equals(prefs(c).getString("service", GOOGLE)) ? APPLE : GOOGLE;
    }

    static void setService(Context c, String service) {
        prefs(c).edit().putString("service", service).apply();
    }

    static int googleAccount(Context c) {
        int value = prefs(c).getInt("google_account", 0);
        return value >= 0 && value < 100 ? value : 0;
    }

    static void setGoogleAccount(Context c, int value) {
        prefs(c).edit().putInt("google_account", value).apply();
    }

    static String openUrl(Context c, String service) {
        if (APPLE.equals(service)) return APPLE_URL;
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
