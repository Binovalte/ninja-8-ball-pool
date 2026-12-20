package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.pm.PermissionInfo;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.Tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1068Tf {

    /* JADX INFO: renamed from: com.ninja.engine.Tf$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        public static int OooO00o(PermissionInfo permissionInfo) {
            return permissionInfo.getProtection();
        }

        public static int OooO0O0(PermissionInfo permissionInfo) {
            return permissionInfo.getProtectionFlags();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tf$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tf$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    @SuppressLint({"WrongConstant"})
    public static int OooO00o(@InterfaceC1485da PermissionInfo permissionInfo) {
        return Build.VERSION.SDK_INT >= 28 ? OooO00o.OooO00o(permissionInfo) : permissionInfo.protectionLevel & 15;
    }

    @SuppressLint({"WrongConstant"})
    public static int OooO0O0(@InterfaceC1485da PermissionInfo permissionInfo) {
        return Build.VERSION.SDK_INT >= 28 ? OooO00o.OooO0O0(permissionInfo) : permissionInfo.protectionLevel & (-16);
    }
}
