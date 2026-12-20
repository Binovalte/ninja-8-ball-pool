package com.app.framework.core.system;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.app.framework.BlackBoxCore;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.C2746o0OOo000;
import com.ninja.engine.C3409oO0oOOo;
import com.ninja.engine.C5090ra;

/* JADX INFO: loaded from: classes.dex */
public class DaemonService extends Service {
    private static final String CHANNEL_DESCRIPTION = "Keeps BlackBox core services running";
    private static final String CHANNEL_ID = "blackbox_daemon_channel";
    private static final String CHANNEL_NAME = "BlackBox Daemon Service";
    private static final int NOTIFY_ID = BlackBoxCore.getHostPkg().hashCode();
    public static final String TAG = "DaemonService";

    public static class DaemonInnerService extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            super.onCreate();
        }

        @Override // android.app.Service
        public void onDestroy() {
            super.onDestroy();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            try {
                NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(DaemonService.NOTIFY_ID);
                }
                stopSelf();
                return 2;
            } catch (Exception e) {
                e.getMessage();
                stopSelf();
                return 2;
            }
        }
    }

    private Notification createNotification() {
        try {
            return new C5090ra.OooOOO(this, CHANNEL_ID).Oooo0oo("BlackBox Core").Oooo0oO("Core services are running").o00oO0O(R.drawable.ic_dialog_info).o0OoOo0(-1).OoooooO(true).OooOoo(false).OooO0oo();
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private void createNotificationChannel() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                C3409oO0oOOo.OooO00o();
                NotificationChannel notificationChannelOooO00o = C2746o0OOo000.OooO00o(CHANNEL_ID, CHANNEL_NAME, 2);
                notificationChannelOooO00o.setDescription(CHANNEL_DESCRIPTION);
                notificationChannelOooO00o.setShowBadge(false);
                notificationChannelOooO00o.setSound(null, null);
                notificationChannelOooO00o.enableVibration(false);
                NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.createNotificationChannel(notificationChannelOooO00o);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private boolean startForegroundService() {
        try {
            Notification notificationCreateNotification = createNotification();
            if (notificationCreateNotification == null) {
                return false;
            }
            startForeground(NOTIFY_ID, notificationCreateNotification);
            return true;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (BuildCompat.isOreo()) {
            createNotificationChannel();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        try {
            startService(new Intent(this, (Class<?>) DaemonInnerService.class));
            if (!BuildCompat.isOreo()) {
                return 1;
            }
            startForegroundService();
            return 1;
        } catch (Exception e) {
            e.getMessage();
            return 1;
        }
    }
}
