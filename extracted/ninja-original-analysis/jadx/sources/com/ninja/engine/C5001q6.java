package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Message;

/* JADX INFO: renamed from: com.ninja.engine.q6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5001q6 {
    public static boolean OooO00o = true;
    public static boolean OooO0O0 = true;

    /* JADX INFO: renamed from: com.ninja.engine.q6$OooO00o */
    @InterfaceC1300am(22)
    public static class OooO00o {
        public static boolean OooO00o(Message message) {
            return message.isAsynchronous();
        }

        public static void OooO0O0(Message message, boolean z) {
            message.setAsynchronous(z);
        }
    }

    @SuppressLint({"NewApi"})
    public static boolean OooO00o(@InterfaceC1485da Message message) {
        if (Build.VERSION.SDK_INT >= 22) {
            return OooO00o.OooO00o(message);
        }
        if (OooO0O0) {
            try {
                return OooO00o.OooO00o(message);
            } catch (NoSuchMethodError unused) {
                OooO0O0 = false;
            }
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    public static void OooO0O0(@InterfaceC1485da Message message, boolean z) {
        if (Build.VERSION.SDK_INT >= 22) {
            OooO00o.OooO0O0(message, z);
        } else if (OooO00o) {
            try {
                OooO00o.OooO0O0(message, z);
            } catch (NoSuchMethodError unused) {
                OooO00o = false;
            }
        }
    }
}
