package com.ninja.engine;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.o00oOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2535o00oOoO0 {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 3;

    /* JADX INFO: renamed from: com.ninja.engine.o00oOoO0$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        public static <T> T OooO00o(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        public static int OooO0O0(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOp(str, str2);
        }

        public static int OooO0OO(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        public static String OooO0Oo(String str) {
            return AppOpsManager.permissionToOp(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00oOoO0$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static int OooO00o(@InterfaceC0711Ka AppOpsManager appOpsManager, @InterfaceC1485da String str, int i, @InterfaceC1485da String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i, str2);
        }

        @InterfaceC1485da
        public static String OooO0O0(@InterfaceC1485da Context context) {
            return context.getOpPackageName();
        }

        @InterfaceC0711Ka
        public static AppOpsManager OooO0OO(@InterfaceC1485da Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    public static int OooO00o(@InterfaceC1485da Context context, int i, @InterfaceC1485da String str, @InterfaceC1485da String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return OooO0o0(context, str, str2);
        }
        AppOpsManager appOpsManagerOooO0OO = OooO0O0.OooO0OO(context);
        int iOooO00o = OooO0O0.OooO00o(appOpsManagerOooO0OO, str, Binder.getCallingUid(), str2);
        return iOooO00o != 0 ? iOooO00o : OooO0O0.OooO00o(appOpsManagerOooO0OO, str, i, OooO0O0.OooO0O0(context));
    }

    public static int OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da String str, int i, @InterfaceC1485da String str2) {
        return ((AppOpsManager) context.getSystemService("appops")).noteOp(str, i, str2);
    }

    public static int OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da String str, int i, @InterfaceC1485da String str2) {
        return ((AppOpsManager) context.getSystemService("appops")).noteOpNoThrow(str, i, str2);
    }

    public static int OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da String str, @InterfaceC1485da String str2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0O0((AppOpsManager) OooO00o.OooO00o(context, AppOpsManager.class), str, str2);
        }
        return 1;
    }

    @InterfaceC0711Ka
    public static String OooO0o(@InterfaceC1485da String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0Oo(str);
        }
        return null;
    }

    public static int OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da String str, @InterfaceC1485da String str2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0OO((AppOpsManager) OooO00o.OooO00o(context, AppOpsManager.class), str, str2);
        }
        return 1;
    }
}
