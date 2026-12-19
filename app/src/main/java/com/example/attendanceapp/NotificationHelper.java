package com.example.attendanceapp;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

/** Shows the real Android notification for a student who passed the absence limit. */
public class NotificationHelper {

    public static final String CHANNEL_ID = "absence_alerts";

    public static void createChannel(Context ctx) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID,
                    ctx.getString(R.string.channel_name), NotificationManager.IMPORTANCE_HIGH);
            channel.setDescription(ctx.getString(R.string.channel_desc));
            NotificationManager manager = ctx.getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
    }

    @android.annotation.SuppressLint("MissingPermission")
    /** Returns true only if the notification was really shown on the phone. */
    public static boolean show(Context ctx, NoteItem note) {
        if (Build.VERSION.SDK_INT >= 33
                && ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            return false; // the user did not allow notifications; the log still keeps the message
        }
        if (!NotificationManagerCompat.from(ctx).areNotificationsEnabled()) {
            return false; // notifications are turned off for this app in Settings
        }
        createChannel(ctx);

        // Tapping the notification opens the app
        Intent intent = new Intent(ctx, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pending = PendingIntent.getActivity(ctx, note.studentId, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(ctx, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_stat_bell)
                .setContentTitle(ctx.getString(R.string.notif_title) + ": " + note.name)
                .setContentText(note.message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(note.message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pending)
                .setAutoCancel(true);

        NotificationManagerCompat.from(ctx).notify(note.studentId, builder.build());
        return true;
    }
}
