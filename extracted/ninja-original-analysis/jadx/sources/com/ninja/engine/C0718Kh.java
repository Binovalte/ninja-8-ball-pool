package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.Kh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0718Kh {

    /* JADX INFO: renamed from: com.ninja.engine.Kh$OooO00o */
    public static class OooO00o {
        public static final Object OooO00o = new Object();
        public static Method OooO0O0;
        public static boolean OooO0OO;

        @SuppressLint({"DiscouragedPrivateApi"})
        public static boolean OooO00o(int i) {
            try {
                synchronized (OooO00o) {
                    try {
                        if (!OooO0OO) {
                            OooO0OO = true;
                            OooO0O0 = UserHandle.class.getDeclaredMethod("isApp", Integer.TYPE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Method method = OooO0O0;
                if (method != null) {
                    Boolean bool = (Boolean) method.invoke(null, Integer.valueOf(i));
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    throw new NullPointerException();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Kh$OooO0O0 */
    @InterfaceC1300am(24)
    public static class OooO0O0 {
        public static boolean OooO00o(int i) {
            return Process.isApplicationUid(i);
        }
    }

    public static boolean OooO00o(int i) {
        return Build.VERSION.SDK_INT >= 24 ? OooO0O0.OooO00o(i) : OooO00o.OooO00o(i);
    }
}
