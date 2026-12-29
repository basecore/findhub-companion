package io.github.basecore.findhubcompanion;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;
import java.util.LinkedHashMap;
import java.util.Map;

final class Browsers {
    private Browsers() {}

    static Map<String, String> installed(Context c) {
        Map<String, String> browsers = new LinkedHashMap<>();
        Intent probe = new Intent(Intent.ACTION_VIEW, Uri.parse("https://example.com")).addCategory(Intent.CATEGORY_BROWSABLE);
        PackageManager pm = c.getPackageManager();
        for (ResolveInfo info : pm.queryIntentActivities(probe, PackageManager.MATCH_ALL)) {
            String pkg = info.activityInfo.packageName;
            if (!pkg.equals(c.getPackageName()) && !browsers.containsKey(pkg)) browsers.put(pkg, String.valueOf(info.loadLabel(pm)));
        }
        return browsers;
    }

    static String name(Context c, String pkg) {
        if (pkg == null || pkg.isEmpty()) return c.getString(R.string.browser_default);
        String label = installed(c).get(pkg);
        return label != null ? label : c.getString(R.string.browser_default);
    }

    private static boolean view(Activity a, Uri uri, String pkg) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, uri).addCategory(Intent.CATEGORY_BROWSABLE);
            if (!pkg.isEmpty()) intent.setPackage(pkg);
            a.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    static void open(Activity a, String url) {
        Uri uri = Uri.parse(url);
        String pkg = Settings.browser(a);
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder()
            .setShareState(CustomTabsIntent.SHARE_STATE_OFF)
            .setShowTitle(true)
            .setColorScheme(CustomTabsIntent.COLOR_SCHEME_SYSTEM)
            .setDefaultColorSchemeParams(new CustomTabColorSchemeParams.Builder().setToolbarColor(Ui.BACKGROUND).build());
        if (url.startsWith(Settings.GOOGLE_PREFIX)) {
            PendingIntent save = PendingIntent.getActivity(a, 0, new Intent(a, AccountActivity.class),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE);
            builder.addMenuItem(a.getString(R.string.save_account), save);
        }
        CustomTabsIntent tab = builder.build();
        if (!pkg.isEmpty()) tab.intent.setPackage(pkg);
        try {
            tab.launchUrl(a, uri);
        } catch (ActivityNotFoundException first) {
            if (!view(a, uri, pkg) && !view(a, uri, "")) Toast.makeText(a, R.string.no_browser, Toast.LENGTH_LONG).show();
        }
    }
}
