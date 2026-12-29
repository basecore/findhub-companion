package io.github.basecore.findhubcompanion;

import android.content.Context;
import android.content.SharedPreferences;

final class Settings {
    static final String GOOGLE = "google";
    static final String APPLE = "apple";
    static final String GOOGLE_URL = "https://android.com/find";
    static final String APPLE_URL = "https://www.icloud.com/find";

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

    static String urlFor(String service) {
        return APPLE.equals(service) ? APPLE_URL : GOOGLE_URL;
    }

    static String url(Context c) {
        return urlFor(service(c));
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
