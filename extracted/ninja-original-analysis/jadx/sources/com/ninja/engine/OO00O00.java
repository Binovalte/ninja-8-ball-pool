package com.ninja.engine;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class OO00O00 {

    @InterfaceC1300am(21)
    public static class OooO00o {
        public static String OooO00o(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    @InterfaceC1300am(24)
    public static class OooO0O0 {
        public static oO0000OO OooO00o(Configuration configuration) {
            return oO0000OO.OooO0OO(configuration.getLocales().toLanguageTags());
        }
    }

    @InterfaceC1300am(33)
    public static class OooO0OO {
        public static LocaleList OooO00o(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        public static LocaleList OooO0O0(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    @InterfaceC1485da
    @InterfaceC2410o00OO0OO
    public static oO0000OO OooO00o(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return oO0000OO.OooO0OO(C2532o00oOo0O.OooO0O0(context));
        }
        Object objOooO0OO = OooO0OO(context);
        return objOooO0OO != null ? oO0000OO.OooOOOO(OooO0OO.OooO00o(objOooO0OO)) : oO0000OO.OooO0oO();
    }

    @PH
    public static oO0000OO OooO0O0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? OooO0O0.OooO00o(configuration) : oO0000OO.OooO0OO(OooO00o.OooO00o(configuration.locale));
    }

    @InterfaceC1300am(33)
    public static Object OooO0OO(Context context) {
        return context.getSystemService("locale");
    }

    @InterfaceC1485da
    @InterfaceC2410o00OO0OO
    public static oO0000OO OooO0Oo(@InterfaceC1485da Context context) {
        oO0000OO oo0000ooOooO0oO = oO0000OO.OooO0oO();
        if (Build.VERSION.SDK_INT < 33) {
            return OooO0O0(Resources.getSystem().getConfiguration());
        }
        Object objOooO0OO = OooO0OO(context);
        return objOooO0OO != null ? oO0000OO.OooOOOO(OooO0OO.OooO0O0(objOooO0OO)) : oo0000ooOooO0oO;
    }
}
