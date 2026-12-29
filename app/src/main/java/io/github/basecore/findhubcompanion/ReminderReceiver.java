package io.github.basecore.findhubcompanion;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

public final class ReminderReceiver extends BroadcastReceiver {
    static final String CHANNEL = "manual_search_reminders";
    static final String EXTRA_OPEN = "open_find_hub";
    static final int NOTIFICATION_ID = 101;

    static PendingIntent alarm(Context context) {
        return PendingIntent.getBroadcast(context, 1, new Intent(context, ReminderReceiver.class), PendingIntent.FLAG_IMMUTABLE);
    }

    static void createChannel(Context context) {
        context.getSystemService(NotificationManager.class).createNotificationChannel(
            new NotificationChannel(CHANNEL, "Sucherinnerungen", NotificationManager.IMPORTANCE_DEFAULT));
    }

    @Override public void onReceive(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 33 && context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return;
        createChannel(context);
        Intent open = new Intent(context, MainActivity.class).putExtra(EXTRA_OPEN, true);
        PendingIntent tap = PendingIntent.getActivity(context, 2, open, PendingIntent.FLAG_IMMUTABLE);
        Notification notification = new Notification.Builder(context, CHANNEL)
            .setSmallIcon(R.drawable.ic_find)
            .setContentTitle("Noch einmal nachsehen")
            .setContentText("Tippe, um Google Find Hub zu öffnen. Dies ist keine Fundmeldung.")
            .setVisibility(Notification.VISIBILITY_PRIVATE)
            .setContentIntent(tap)
            .setAutoCancel(true)
            .build();
        context.getSystemService(NotificationManager.class).notify(NOTIFICATION_ID, notification);
    }
}
