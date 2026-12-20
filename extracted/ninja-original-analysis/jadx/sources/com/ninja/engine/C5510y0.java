package com.ninja.engine;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5510y0 {
    public static final String OooO00o = "lge";
    public static final String OooO0O0 = "samsung";
    public static final String OooO0OO = "meizu";

    @InterfaceC1485da
    public static String OooO00o() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static boolean OooO0O0() {
        return OooO0OO() || OooO0o0();
    }

    public static boolean OooO0OO() {
        return OooO00o().equals(OooO00o);
    }

    public static boolean OooO0Oo() {
        return OooO00o().equals(OooO0OO);
    }

    public static boolean OooO0o0() {
        return OooO00o().equals(OooO0O0);
    }
}
