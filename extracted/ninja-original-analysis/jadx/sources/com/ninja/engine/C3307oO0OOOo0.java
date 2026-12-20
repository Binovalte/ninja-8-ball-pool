package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.oO0OOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3307oO0OOOo0 {
    public static final int OooO00o = 1;
    public static final int OooO0O0 = 2;
    public static final int OooO0OO = 3;

    /* JADX INFO: renamed from: com.ninja.engine.oO0OOOo0$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        public static int OooO00o(ConnectivityManager connectivityManager) {
            return connectivityManager.getRestrictBackgroundStatus();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OOOo0$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    @InterfaceC0711Ka
    @SuppressLint({"ReferencesDeprecated"})
    @InterfaceC1635fm(C3468oOO000oO.OooO0O0)
    public static NetworkInfo OooO00o(@InterfaceC1485da ConnectivityManager connectivityManager, @InterfaceC1485da Intent intent) {
        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
        if (networkInfo != null) {
            return connectivityManager.getNetworkInfo(networkInfo.getType());
        }
        return null;
    }

    public static int OooO0O0(@InterfaceC1485da ConnectivityManager connectivityManager) {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO00o.OooO00o(connectivityManager);
        }
        return 3;
    }

    @InterfaceC0698Jl(expression = "cm.isActiveNetworkMetered()")
    @InterfaceC1635fm(C3468oOO000oO.OooO0O0)
    @Deprecated
    public static boolean OooO0OO(@InterfaceC1485da ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }
}
