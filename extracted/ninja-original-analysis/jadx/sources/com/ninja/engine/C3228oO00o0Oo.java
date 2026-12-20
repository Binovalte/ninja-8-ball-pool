package com.ninja.engine;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;

/* JADX INFO: renamed from: com.ninja.engine.oO00o0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3228oO00o0Oo {

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0Oo$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        public static LocaleList OooO00o(Configuration configuration) {
            return configuration.getLocales();
        }

        public static void OooO0O0(@InterfaceC1485da Configuration configuration, @InterfaceC1485da oO0000OO oo0000oo) {
            configuration.setLocales((LocaleList) oo0000oo.OooOOO());
        }
    }

    @InterfaceC1485da
    public static oO0000OO OooO00o(@InterfaceC1485da Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? oO0000OO.OooOOOO(OooO00o.OooO00o(configuration)) : oO0000OO.OooO00o(configuration.locale);
    }

    public static void OooO0O0(@InterfaceC1485da Configuration configuration, @InterfaceC1485da oO0000OO oo0000oo) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooO00o.OooO0O0(configuration, oo0000oo);
        } else {
            if (oo0000oo.OooOO0()) {
                return;
            }
            configuration.setLocale(oo0000oo.OooO0Oo(0));
        }
    }
}
