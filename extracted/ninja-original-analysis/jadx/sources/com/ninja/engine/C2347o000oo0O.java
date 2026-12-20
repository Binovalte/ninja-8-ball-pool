package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.o000oo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2347o000oo0O {

    /* JADX INFO: renamed from: com.ninja.engine.o000oo0O$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static AlarmManager.AlarmClockInfo OooO00o(long j, PendingIntent pendingIntent) {
            return new AlarmManager.AlarmClockInfo(j, pendingIntent);
        }

        public static void OooO0O0(AlarmManager alarmManager, Object obj, PendingIntent pendingIntent) {
            alarmManager.setAlarmClock((AlarmManager.AlarmClockInfo) obj, pendingIntent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000oo0O$OooO0O0 */
    @InterfaceC1300am(23)
    public static class OooO0O0 {
        public static void OooO00o(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent) {
            alarmManager.setAndAllowWhileIdle(i, j, pendingIntent);
        }

        public static void OooO0O0(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent) {
            alarmManager.setExactAndAllowWhileIdle(i, j, pendingIntent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000oo0O$OooO0OO */
    @InterfaceC1300am(31)
    public static class OooO0OO {
        public static boolean OooO00o(AlarmManager alarmManager) {
            return alarmManager.canScheduleExactAlarms();
        }
    }

    public static boolean OooO00o(@InterfaceC1485da AlarmManager alarmManager) {
        if (Build.VERSION.SDK_INT >= 31) {
            return OooO0OO.OooO00o(alarmManager);
        }
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public static void OooO0O0(@InterfaceC1485da AlarmManager alarmManager, long j, @InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da PendingIntent pendingIntent2) {
        OooO00o.OooO0O0(alarmManager, OooO00o.OooO00o(j, pendingIntent), pendingIntent2);
    }

    public static void OooO0OO(@InterfaceC1485da AlarmManager alarmManager, int i, long j, @InterfaceC1485da PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO0O0.OooO00o(alarmManager, i, j, pendingIntent);
        } else {
            alarmManager.set(i, j, pendingIntent);
        }
    }

    @InterfaceC0698Jl(expression = "alarmManager.setExact(type, triggerAtMillis, operation)")
    @Deprecated
    public static void OooO0Oo(@InterfaceC1485da AlarmManager alarmManager, int i, long j, @InterfaceC1485da PendingIntent pendingIntent) {
        alarmManager.setExact(i, j, pendingIntent);
    }

    public static void OooO0o0(@InterfaceC1485da AlarmManager alarmManager, int i, long j, @InterfaceC1485da PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO0O0.OooO0O0(alarmManager, i, j, pendingIntent);
        } else {
            OooO0Oo(alarmManager, i, j, pendingIntent);
        }
    }
}
