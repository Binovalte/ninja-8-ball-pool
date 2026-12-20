package com.ninja.engine;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ninja.engine.ooO00o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4420ooO00o0O {
    public static final int OooO = 50;
    public static final boolean OooO0o;
    public static final String OooO0o0 = "HardwareConfig";

    @InterfaceC3028o0oo0000(api = 28)
    public static final boolean OooO0oO;
    public static final File OooO0oo;
    public static final int OooOO0 = 20000;
    public static final int OooOO0O = 500;

    @Deprecated
    public static final int OooOO0o = -1;
    public static volatile C4420ooO00o0O OooOOO0;

    @InterfaceC4385oo0ooo("this")
    public int OooO0O0;

    @InterfaceC4385oo0ooo("this")
    public boolean OooO0OO = true;
    public final AtomicBoolean OooO0Oo = new AtomicBoolean(false);
    public final int OooO00o = 20000;

    static {
        int i = Build.VERSION.SDK_INT;
        OooO0o = i < 29;
        OooO0oO = i >= 28;
        OooO0oo = new File("/proc/self/fd");
    }

    @PH
    public C4420ooO00o0O() {
    }

    public static C4420ooO00o0O OooO0OO() {
        if (OooOOO0 == null) {
            synchronized (C4420ooO00o0O.class) {
                try {
                    if (OooOOO0 == null) {
                        OooOOO0 = new C4420ooO00o0O();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooOOO0;
    }

    public static boolean OooO0o() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public void OooO() {
        C1465dF.OooO0O0();
        this.OooO0Oo.set(true);
    }

    public final boolean OooO00o() {
        return OooO0o && !this.OooO0Oo.get();
    }

    public void OooO0O0() {
        C1465dF.OooO0O0();
        this.OooO0Oo.set(false);
    }

    public final int OooO0Oo() {
        if (OooO0o()) {
            return 500;
        }
        return this.OooO00o;
    }

    public final synchronized boolean OooO0o0() {
        try {
            boolean z = true;
            int i = this.OooO0O0 + 1;
            this.OooO0O0 = i;
            if (i >= 50) {
                this.OooO0O0 = 0;
                int length = OooO0oo.list().length;
                long jOooO0Oo = OooO0Oo();
                if (length >= jOooO0Oo) {
                    z = false;
                }
                this.OooO0OO = z;
                if (!z && Log.isLoggable(C3587oOOOO.OooO0o, 5)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors ");
                    sb.append(length);
                    sb.append(", limit ");
                    sb.append(jOooO0Oo);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.OooO0OO;
    }

    public boolean OooO0oO(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            Log.isLoggable(OooO0o0, 2);
            return false;
        }
        if (!OooO0oO) {
            Log.isLoggable(OooO0o0, 2);
            return false;
        }
        if (OooO00o()) {
            Log.isLoggable(OooO0o0, 2);
            return false;
        }
        if (z2) {
            Log.isLoggable(OooO0o0, 2);
            return false;
        }
        if (i < 0 || i2 < 0) {
            Log.isLoggable(OooO0o0, 2);
            return false;
        }
        if (OooO0o0()) {
            return true;
        }
        Log.isLoggable(OooO0o0, 2);
        return false;
    }

    @TargetApi(26)
    public boolean OooO0oo(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean zOooO0oO = OooO0oO(i, i2, z, z2);
        if (zOooO0oO) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zOooO0oO;
    }
}
