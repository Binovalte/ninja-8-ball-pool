package com.ninja.engine;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.Sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1048Sf {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = -1;
    public static final int OooO0OO = -2;

    /* JADX INFO: renamed from: com.ninja.engine.Sf$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    public static int OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
        return OooO0OO(context, str, Binder.getCallingPid(), Binder.getCallingUid(), Binder.getCallingPid() == Process.myPid() ? context.getPackageName() : null);
    }

    public static int OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da String str, @InterfaceC0711Ka String str2) {
        if (Binder.getCallingPid() == Process.myPid()) {
            return -1;
        }
        return OooO0OO(context, str, Binder.getCallingPid(), Binder.getCallingUid(), str2);
    }

    public static int OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da String str, int i, int i2, @InterfaceC0711Ka String str2) {
        if (context.checkPermission(str, i, i2) == -1) {
            return -1;
        }
        String strOooO0o = C2535o00oOoO0.OooO0o(str);
        if (strOooO0o == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i2 || !C5360vb.OooO00o(context.getPackageName(), str2)) ? C2535o00oOoO0.OooO0o0(context, strOooO0o, str2) : C2535o00oOoO0.OooO00o(context, i2, strOooO0o, str2)) == 0 ? 0 : -2;
    }

    public static int OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
        return OooO0OO(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
