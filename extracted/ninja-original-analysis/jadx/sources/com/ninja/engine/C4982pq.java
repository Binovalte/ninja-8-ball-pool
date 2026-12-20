package com.ninja.engine;

import android.app.Notification;
import android.app.Service;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.pq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4982pq {
    public static final int OooO00o = 1;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 255;
    public static final int OooO0o0 = 1073745919;

    /* JADX INFO: renamed from: com.ninja.engine.pq$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        public static void OooO00o(Service service, int i) {
            service.stopForeground(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.pq$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static void OooO00o(Service service, int i, Notification notification, int i2) {
            if (i2 != 0 && i2 != -1) {
                i2 &= 255;
            }
            service.startForeground(i, notification, i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.pq$OooO0OO */
    @InterfaceC1300am(34)
    public static class OooO0OO {
        public static void OooO00o(Service service, int i, Notification notification, int i2) {
            if (i2 != 0 && i2 != -1) {
                i2 &= C4982pq.OooO0o0;
            }
            service.startForeground(i, notification, i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.pq$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC4983OooO0Oo {
    }

    public static void OooO00o(@InterfaceC1485da Service service, int i, @InterfaceC1485da Notification notification, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            OooO0OO.OooO00o(service, i, notification, i2);
        } else if (i3 >= 29) {
            OooO0O0.OooO00o(service, i, notification, i2);
        } else {
            service.startForeground(i, notification);
        }
    }

    public static void OooO0O0(@InterfaceC1485da Service service, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooO00o.OooO00o(service, i);
        } else {
            service.stopForeground((i & 1) != 0);
        }
    }
}
