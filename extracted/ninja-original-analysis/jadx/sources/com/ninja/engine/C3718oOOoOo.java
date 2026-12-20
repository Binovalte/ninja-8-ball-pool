package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.Window;

/* JADX INFO: renamed from: com.ninja.engine.oOOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C3718oOOoOo {
    public static final int OooO00o = 128;

    public static void OooO00o(@InterfaceC1485da Window window, boolean z) {
        OooO0O0(window, z, null, null);
    }

    public static void OooO0O0(@InterfaceC1485da Window window, boolean z, @InterfaceC3158oO0000O @InterfaceC0711Ka Integer num, @InterfaceC3158oO0000O @InterfaceC0711Ka Integer num2) {
        boolean z2 = num == null || num.intValue() == 0;
        boolean z3 = num2 == null || num2.intValue() == 0;
        if (z2 || z3) {
            int iOooO0O0 = H1.OooO0O0(window.getContext(), android.R.attr.colorBackground, C1864jG.OooOoO0);
            if (z2) {
                num = Integer.valueOf(iOooO0O0);
            }
            if (z3) {
                num2 = Integer.valueOf(iOooO0O0);
            }
        }
        HI.OooO0OO(window, !z);
        int iOooO0Oo = OooO0Oo(window.getContext(), z);
        int iOooO0OO = OooO0OO(window.getContext(), z);
        window.setStatusBarColor(iOooO0Oo);
        window.setNavigationBarColor(iOooO0OO);
        OooO0oO(window, OooO0o0(iOooO0Oo, H1.OooOOo0(num.intValue())));
        OooO0o(window, OooO0o0(iOooO0OO, H1.OooOOo0(num2.intValue())));
    }

    @TargetApi(21)
    public static int OooO0OO(Context context, boolean z) {
        if (z && Build.VERSION.SDK_INT < 27) {
            return C3179oO000o0o.OooOooO(H1.OooO0O0(context, android.R.attr.navigationBarColor, C1864jG.OooOoO0), 128);
        }
        if (z) {
            return 0;
        }
        return H1.OooO0O0(context, android.R.attr.navigationBarColor, C1864jG.OooOoO0);
    }

    @TargetApi(21)
    public static int OooO0Oo(Context context, boolean z) {
        if (z && Build.VERSION.SDK_INT < 23) {
            return C3179oO000o0o.OooOooO(H1.OooO0O0(context, android.R.attr.statusBarColor, C1864jG.OooOoO0), 128);
        }
        if (z) {
            return 0;
        }
        return H1.OooO0O0(context, android.R.attr.statusBarColor, C1864jG.OooOoO0);
    }

    public static void OooO0o(@InterfaceC1485da Window window, boolean z) {
        HI.OooO00o(window, window.getDecorView()).OooO0oo(z);
    }

    public static boolean OooO0o0(int i, boolean z) {
        return H1.OooOOo0(i) || (i == 0 && z);
    }

    public static void OooO0oO(@InterfaceC1485da Window window, boolean z) {
        HI.OooO00o(window, window.getDecorView()).OooO(z);
    }
}
