package com.ninja.engine;

import android.annotation.SuppressLint;
import android.icu.util.ULocale;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.ooOO0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4523ooOO0o0o {
    public static final String OooO00o = "ICUCompat";
    public static Method OooO0O0;
    public static Method OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.ooOO0o0o$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static String OooO00o(Locale locale) {
            return locale.getScript();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOO0o0o$OooO0O0 */
    @InterfaceC1300am(24)
    public static class OooO0O0 {
        public static ULocale OooO00o(Object obj) {
            return ULocale.addLikelySubtags((ULocale) obj);
        }

        public static ULocale OooO0O0(Locale locale) {
            return ULocale.forLocale(locale);
        }

        public static String OooO0OO(Object obj) {
            return ((ULocale) obj).getScript();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 24) {
            try {
                OooO0OO = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static String OooO00o(Locale locale) {
        String string = locale.toString();
        try {
            Method method = OooO0OO;
            if (method != null) {
                return (String) method.invoke(null, string);
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
        return string;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static String OooO0O0(String str) {
        try {
            Method method = OooO0O0;
            if (method != null) {
                return (String) method.invoke(null, str);
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
        return null;
    }

    @InterfaceC0711Ka
    public static String OooO0OO(@InterfaceC1485da Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO0O0.OooO0OO(OooO0O0.OooO00o(OooO0O0.OooO0O0(locale)));
        }
        try {
            return OooO00o.OooO00o((Locale) OooO0OO.invoke(null, locale));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return OooO00o.OooO00o(locale);
        }
    }
}
