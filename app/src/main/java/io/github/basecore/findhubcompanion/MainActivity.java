package io.github.basecore.findhubcompanion;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabsIntent;

public final class MainActivity extends Activity {
    private static final Uri FIND_HUB = Uri.parse("https://android.com/find");
    private static final int REQUEST_NOTIFICATIONS = 1;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        int p = (int) (24 * getResources().getDisplayMetrics().density);
        panel.setPadding(p, p, p, p);
        scroll.addView(panel);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setTextSize(26);
        title.setText("Find Hub Companion");
        panel.addView(title);
        TextView description = new TextView(this);
        description.setText("Karte, Ton und weitere Geräteaktionen öffnest du auf der offiziellen Google-Seite. Die App hat keinen Zugriff auf dein Google-Passwort und prüft keine Tracker-Standorte im Hintergrund.");
        panel.addView(description);
        addButton(panel, "Google Find Hub öffnen", this::openFindHub);
        addButton(panel, "In 30 Minuten erinnern", this::scheduleReminder);
        addButton(panel, "Erinnerung beenden", this::cancelReminder);
        if (state == null && getIntent().getBooleanExtra(ReminderReceiver.EXTRA_OPEN, false)) openFindHub();
    }

    private void addButton(LinearLayout panel, String label, Runnable action) {
        Button button = new Button(this);
        button.setText(label);
        button.setOnClickListener(v -> action.run());
        panel.addView(button, new LinearLayout.LayoutParams(-1, -2));
    }

    private void openFindHub() {
        try {
            new CustomTabsIntent.Builder().setShowTitle(true).build().launchUrl(this, FIND_HUB);
        } catch (ActivityNotFoundException first) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, FIND_HUB).addCategory(Intent.CATEGORY_BROWSABLE));
            } catch (ActivityNotFoundException second) {
                show("Kein Browser verfügbar.");
            }
        }
    }

    private void scheduleReminder() {
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, REQUEST_NOTIFICATIONS);
            return;
        }
        NotificationManager notifications = getSystemService(NotificationManager.class);
        ReminderReceiver.createChannel(this);
        if (!notifications.areNotificationsEnabled() || notifications.getNotificationChannel(ReminderReceiver.CHANNEL).getImportance() == NotificationManager.IMPORTANCE_NONE) {
            show("Bitte Benachrichtigungen in den Android-App-Einstellungen erlauben.");
            return;
        }
        getSystemService(AlarmManager.class).setAndAllowWhileIdle(AlarmManager.ELAPSED_REALTIME_WAKEUP,
            SystemClock.elapsedRealtime() + 30 * 60_000L, ReminderReceiver.alarm(this));
        show("Erinnerung geplant. Android kann sie verzögern.");
    }

    private void cancelReminder() {
        getSystemService(AlarmManager.class).cancel(ReminderReceiver.alarm(this));
        getSystemService(NotificationManager.class).cancel(ReminderReceiver.NOTIFICATION_ID);
        show("Erinnerung beendet.");
    }

    @Override public void onRequestPermissionsResult(int code, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(code, permissions, results);
        if (code != REQUEST_NOTIFICATIONS) return;
        if (results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED) scheduleReminder();
        else show("Ohne Benachrichtigungsfreigabe wird keine Erinnerung geplant.");
    }

    private void show(String text) { Toast.makeText(this, text, Toast.LENGTH_LONG).show(); }
}
