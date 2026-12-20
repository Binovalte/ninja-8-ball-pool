package com.ninja.engine;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2802o0Oo0oO0 {

    @InterfaceC1993ka
    public static final C2802o0Oo0oO0 OooO00o = new C2802o0Oo0oO0();

    @InterfaceC3028o0oo0000(extension = 30)
    @InterfaceC4816oooOoo0
    public static final int OooO0O0;

    @InterfaceC3028o0oo0000(extension = 31)
    @InterfaceC4816oooOoo0
    public static final int OooO0OO;

    @InterfaceC3028o0oo0000(extension = 33)
    @InterfaceC4816oooOoo0
    public static final int OooO0Oo;

    @InterfaceC3028o0oo0000(extension = 1000000)
    @InterfaceC4816oooOoo0
    public static final int OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0oO0$OooO00o */
    @InterfaceC1300am(30)
    public static final class OooO00o {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o();

        public final int OooO00o(int i) {
            return SdkExtensions.getExtensionVersion(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0oO0$OooO0O0 */
    @InterfaceC1577em
    @InterfaceC1708gn(EnumC2404o00OO0.BINARY)
    @Retention(RetentionPolicy.CLASS)
    public @interface OooO0O0 {
    }

    static {
        int i = Build.VERSION.SDK_INT;
        OooO0O0 = i >= 30 ? OooO00o.OooO00o.OooO00o(30) : 0;
        OooO0OO = i >= 30 ? OooO00o.OooO00o.OooO00o(31) : 0;
        OooO0Oo = i >= 30 ? OooO00o.OooO00o.OooO00o(33) : 0;
        OooO0o0 = i >= 30 ? OooO00o.OooO00o.OooO00o(1000000) : 0;
    }

    @InterfaceC3028o0oo0000(api = 31, codename = C3854oOoOOo0o.o00o0OoO)
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android S is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 31`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 31", imports = {}))
    public static final boolean OooO() {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            if (i >= 30) {
                String str = Build.VERSION.CODENAME;
                C4897ooooo0.OooOOOO(str, "CODENAME");
                if (OooO0o(C3854oOoOOo0o.o00o0OoO, str)) {
                }
            }
            return false;
        }
        return true;
    }

    @InterfaceC3028o0oo0000(api = 24)
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android N is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 24`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 24", imports = {}))
    public static final boolean OooO00o() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @InterfaceC3028o0oo0000(api = 25)
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android N MR1 is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 25`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 25", imports = {}))
    public static final boolean OooO0O0() {
        return Build.VERSION.SDK_INT >= 25;
    }

    @InterfaceC3028o0oo0000(api = 26)
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android O is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead use `Build.VERSION.SDK_INT >= 26`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 26", imports = {}))
    public static final boolean OooO0OO() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @InterfaceC3028o0oo0000(api = 27)
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android O MR1 is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 27`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 27", imports = {}))
    public static final boolean OooO0Oo() {
        return Build.VERSION.SDK_INT >= 27;
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final boolean OooO0o(@InterfaceC1993ka String str, @InterfaceC1993ka String str2) {
        C4897ooooo0.OooOOOo(str, "codename");
        C4897ooooo0.OooOOOo(str2, "buildCodename");
        if (C4897ooooo0.OooO0oO("REL", str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        C4897ooooo0.OooOOOO(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = str.toUpperCase(locale);
        C4897ooooo0.OooOOOO(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    @InterfaceC3028o0oo0000(api = 28)
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android P is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 28`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 28", imports = {}))
    public static final boolean OooO0o0() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @InterfaceC3028o0oo0000(api = 29)
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android Q is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 29`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 29", imports = {}))
    public static final boolean OooO0oO() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @InterfaceC3028o0oo0000(api = 30)
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android R is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 30`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 30", imports = {}))
    public static final boolean OooO0oo() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @InterfaceC3028o0oo0000(api = 32, codename = "Sv2")
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android Sv2 is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 32`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 32", imports = {}))
    public static final boolean OooOO0() {
        int i = Build.VERSION.SDK_INT;
        if (i < 32) {
            if (i >= 31) {
                String str = Build.VERSION.CODENAME;
                C4897ooooo0.OooOOOO(str, "CODENAME");
                if (OooO0o("Sv2", str)) {
                }
            }
            return false;
        }
        return true;
    }

    @InterfaceC3028o0oo0000(api = 33, codename = "Tiramisu")
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android Tiramisu is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 33`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 33", imports = {}))
    public static final boolean OooOO0O() {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            if (i >= 32) {
                String str = Build.VERSION.CODENAME;
                C4897ooooo0.OooOOOO(str, "CODENAME");
                if (OooO0o("Tiramisu", str)) {
                }
            }
            return false;
        }
        return true;
    }

    @InterfaceC3028o0oo0000(api = 34, codename = "UpsideDownCake")
    @InterfaceC4832oooo000O
    @InterfaceC3495oOO0O0o(message = "Android UpsideDownCase is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 34`.", replaceWith = @InterfaceC0661Il(expression = "android.os.Build.VERSION.SDK_INT >= 34", imports = {}))
    public static final boolean OooOO0o() {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            if (i >= 33) {
                String str = Build.VERSION.CODENAME;
                C4897ooooo0.OooOOOO(str, "CODENAME");
                if (OooO0o("UpsideDownCake", str)) {
                }
            }
            return false;
        }
        return true;
    }

    @InterfaceC3028o0oo0000(api = 35, codename = "VanillaIceCream")
    @InterfaceC4832oooo000O
    public static final boolean OooOOO0() {
        int i = Build.VERSION.SDK_INT;
        if (i < 35) {
            if (i >= 34) {
                String str = Build.VERSION.CODENAME;
                C4897ooooo0.OooOOOO(str, "CODENAME");
                if (OooO0o("VanillaIceCream", str)) {
                }
            }
            return false;
        }
        return true;
    }
}
