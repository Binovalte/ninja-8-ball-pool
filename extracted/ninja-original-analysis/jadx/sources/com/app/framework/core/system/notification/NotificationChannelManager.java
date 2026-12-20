package com.app.framework.core.system.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import com.app.framework.BlackBoxCore;
import com.ninja.engine.C2746o0OOo000;
import com.ninja.engine.InterfaceC1300am;

/* JADX INFO: loaded from: classes.dex */
public class NotificationChannelManager {
    public static NotificationChannel APP_CHANNEL;
    private static final NotificationChannelManager sManager = new NotificationChannelManager();

    public NotificationChannelManager() {
        if (Build.VERSION.SDK_INT >= 26) {
            registerAppChannel();
        }
    }

    public static NotificationChannelManager get() {
        return sManager;
    }

    @InterfaceC1300am(api = 26)
    private void registerAppChannel() {
        NotificationManager notificationManager = (NotificationManager) BlackBoxCore.getContext().getSystemService("notification");
        NotificationChannel notificationChannelOooO00o = C2746o0OOo000.OooO00o(BlackBoxCore.getContext().getPackageName(), "black-box-app", 4);
        APP_CHANNEL = notificationChannelOooO00o;
        notificationChannelOooO00o.enableLights(true);
        APP_CHANNEL.setLightColor(-65536);
        APP_CHANNEL.setShowBadge(true);
        APP_CHANNEL.setLockscreenVisibility(1);
        notificationManager.createNotificationChannel(APP_CHANNEL);
    }
}
