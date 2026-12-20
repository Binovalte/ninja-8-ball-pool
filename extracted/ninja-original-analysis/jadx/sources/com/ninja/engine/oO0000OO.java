package com.ninja.engine;

import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class oO0000OO {
    public static final oO0000OO OooO0O0 = OooO00o(new Locale[0]);
    public final OO000O0 OooO00o;

    @InterfaceC1300am(21)
    public static class OooO00o {
        public static final Locale[] OooO00o = {new Locale("en", "XA"), new Locale("ar", "XB")};

        public static Locale OooO00o(String str) {
            return Locale.forLanguageTag(str);
        }

        public static boolean OooO0O0(Locale locale) {
            for (Locale locale2 : OooO00o) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        public static boolean OooO0OO(@InterfaceC1485da Locale locale, @InterfaceC1485da Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || OooO0O0(locale) || OooO0O0(locale2)) {
                return false;
            }
            String strOooO0OO = C4523ooOO0o0o.OooO0OO(locale);
            if (!strOooO0OO.isEmpty()) {
                return strOooO0OO.equals(C4523ooOO0o0o.OooO0OO(locale2));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }
    }

    @InterfaceC1300am(24)
    public static class OooO0O0 {
        public static LocaleList OooO00o(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        public static LocaleList OooO0O0() {
            return LocaleList.getAdjustedDefault();
        }

        public static LocaleList OooO0OO() {
            return LocaleList.getDefault();
        }
    }

    public oO0000OO(OO000O0 oo000o0) {
        this.OooO00o = oo000o0;
    }

    @InterfaceC1485da
    public static oO0000OO OooO00o(@InterfaceC1485da Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? OooOOOO(OooO0O0.OooO00o(localeArr)) : new oO0000OO(new OO000O(localeArr));
    }

    public static Locale OooO0O0(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-", -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else {
            if (!str.contains("_")) {
                return new Locale(str);
            }
            String[] strArrSplit2 = str.split("_", -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    @InterfaceC1485da
    public static oO0000OO OooO0OO(@InterfaceC0711Ka String str) {
        if (str == null || str.isEmpty()) {
            return OooO0oO();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = OooO00o.OooO00o(strArrSplit[i]);
        }
        return OooO00o(localeArr);
    }

    @InterfaceC5572yt(min = 1)
    @InterfaceC1485da
    public static oO0000OO OooO0o() {
        return Build.VERSION.SDK_INT >= 24 ? OooOOOO(OooO0O0.OooO0OO()) : OooO00o(Locale.getDefault());
    }

    @InterfaceC5572yt(min = 1)
    @InterfaceC1485da
    public static oO0000OO OooO0o0() {
        return Build.VERSION.SDK_INT >= 24 ? OooOOOO(OooO0O0.OooO0O0()) : OooO00o(Locale.getDefault());
    }

    @InterfaceC1485da
    public static oO0000OO OooO0oO() {
        return OooO0O0;
    }

    @InterfaceC1300am(21)
    public static boolean OooOO0O(@InterfaceC1485da Locale locale, @InterfaceC1485da Locale locale2) {
        return Build.VERSION.SDK_INT >= 33 ? LocaleList.matchesLanguageAndScript(locale, locale2) : OooO00o.OooO0OO(locale, locale2);
    }

    @InterfaceC1300am(24)
    @InterfaceC1485da
    public static oO0000OO OooOOOO(@InterfaceC1485da LocaleList localeList) {
        return new oO0000OO(new OO00o0(localeList));
    }

    @InterfaceC1300am(24)
    @Deprecated
    public static oO0000OO OooOOOo(Object obj) {
        return OooOOOO(oO0000O0.OooO00o(obj));
    }

    @InterfaceC4663ooOoOooO(from = -1)
    public int OooO(@InterfaceC0711Ka Locale locale) {
        return this.OooO00o.OooO00o(locale);
    }

    @InterfaceC0711Ka
    public Locale OooO0Oo(int i) {
        return this.OooO00o.get(i);
    }

    @InterfaceC0711Ka
    public Locale OooO0oo(@InterfaceC1485da String[] strArr) {
        return this.OooO00o.OooO0Oo(strArr);
    }

    public boolean OooOO0() {
        return this.OooO00o.isEmpty();
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public int OooOO0o() {
        return this.OooO00o.size();
    }

    @InterfaceC0711Ka
    public Object OooOOO() {
        return this.OooO00o.OooO0OO();
    }

    @InterfaceC1485da
    public String OooOOO0() {
        return this.OooO00o.OooO0O0();
    }

    public boolean equals(Object obj) {
        return (obj instanceof oO0000OO) && this.OooO00o.equals(((oO0000OO) obj).OooO00o);
    }

    public int hashCode() {
        return this.OooO00o.hashCode();
    }

    @InterfaceC1485da
    public String toString() {
        return this.OooO00o.toString();
    }
}
