package com.ninja.engine;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;

/* JADX INFO: renamed from: com.ninja.engine.eI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC1547eI extends BroadcastReceiver {
    public static final String OooO00o = "androidx.contentpager.content.wakelockid";
    public static final SparseArray<PowerManager.WakeLock> OooO0O0 = new SparseArray<>();
    public static int OooO0OO = 1;

    public static boolean OooO00o(Intent intent) {
        int intExtra = intent.getIntExtra(OooO00o, 0);
        if (intExtra == 0) {
            return false;
        }
        SparseArray<PowerManager.WakeLock> sparseArray = OooO0O0;
        synchronized (sparseArray) {
            try {
                PowerManager.WakeLock wakeLock = sparseArray.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray.remove(intExtra);
                    return true;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("No active wake lock id #");
                sb.append(intExtra);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ComponentName OooO0O0(Context context, Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = OooO0O0;
        synchronized (sparseArray) {
            try {
                int i = OooO0OO;
                int i2 = i + 1;
                OooO0OO = i2;
                if (i2 <= 0) {
                    OooO0OO = 1;
                }
                intent.putExtra(OooO00o, i);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(60000L);
                sparseArray.put(i, wakeLockNewWakeLock);
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
