package com.ninja.engine;

import android.icu.number.NumberFormatter;
import android.icu.number.UnlocalizedNumberFormatter;
import android.icu.text.DateFormat;
import android.icu.text.DateTimePatternGenerator;
import android.icu.util.Calendar;
import android.icu.util.MeasureUnit;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.oO00OO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C3196oO00OO0o {
    public static final String OooO00o = "oO00OO0o";
    public static final String[] OooO0O0 = {"BS", "BZ", "KY", "PR", "PW", "US"};

    /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[DateFormat.HourCycle.values().length];
            OooO00o = iArr;
            try {
                iArr[DateFormat.HourCycle.HOUR_CYCLE_11.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[DateFormat.HourCycle.HOUR_CYCLE_12.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[DateFormat.HourCycle.HOUR_CYCLE_23.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[DateFormat.HourCycle.HOUR_CYCLE_24.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0O0 */
    @InterfaceC1300am(24)
    public static class OooO0O0 {
        public static String OooO00o(@InterfaceC1485da Locale locale) {
            return Calendar.getInstance(locale).getType();
        }

        public static Locale OooO0O0() {
            return Locale.getDefault(Locale.Category.FORMAT);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0OO */
    @InterfaceC1300am(33)
    public static class OooO0OO {
        public static String OooO00o(@InterfaceC1485da Locale locale) {
            return OooO0O0(DateTimePatternGenerator.getInstance(locale).getDefaultHourCycle());
        }

        public static String OooO0O0(DateFormat.HourCycle hourCycle) {
            int i = OooO00o.OooO00o[hourCycle.ordinal()];
            if (i == 1) {
                return OooO0o.OooO0O0;
            }
            if (i == 2) {
                return OooO0o.OooO0OO;
            }
            if (i != 3) {
                return i != 4 ? "" : OooO0o.OooO0o0;
            }
            return OooO0o.OooO0Oo;
        }

        public static String OooO0OO(@InterfaceC1485da Locale locale) {
            String identifier = ((UnlocalizedNumberFormatter) ((UnlocalizedNumberFormatter) NumberFormatter.with().usage("weather")).unit(MeasureUnit.CELSIUS)).locale(locale).format(1L).getOutputUnit().getIdentifier();
            return identifier.startsWith(C3199OooO0oO.OooO0OO) ? C3199OooO0oO.OooO0OO : identifier;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0Oo, reason: case insensitive filesystem */
    public static class C3197OooO0Oo {
        public static final String OooO = "islamic-rgsa";
        public static final String OooO00o = "ca";
        public static final String OooO0O0 = "chinese";
        public static final String OooO0OO = "dangi";
        public static final String OooO0Oo = "gregorian";
        public static final String OooO0o = "indian";
        public static final String OooO0o0 = "hebrew";
        public static final String OooO0oO = "islamic";
        public static final String OooO0oo = "islamic-civil";
        public static final String OooOO0 = "islamic-tbla";
        public static final String OooOO0O = "islamic-umalqura";
        public static final String OooOO0o = "persian";
        public static final String OooOOO0 = "";

        /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0Oo$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0o */
    public static class OooO0o {
        public static final String OooO00o = "hc";
        public static final String OooO0O0 = "h11";
        public static final String OooO0OO = "h12";
        public static final String OooO0Oo = "h23";
        public static final String OooO0o = "";
        public static final String OooO0o0 = "h24";

        /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0o$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0o0, reason: case insensitive filesystem */
    public static class C3198OooO0o0 {
        public static final String OooO = "";
        public static final String OooO00o = "fw";
        public static final String OooO0O0 = "sun";
        public static final String OooO0OO = "mon";
        public static final String OooO0Oo = "tue";
        public static final String OooO0o = "thu";
        public static final String OooO0o0 = "wed";
        public static final String OooO0oO = "fri";
        public static final String OooO0oo = "sat";

        /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0o0$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0oO, reason: case insensitive filesystem */
    public static class C3199OooO0oO {
        public static final String OooO00o = "mu";
        public static final String OooO0O0 = "celsius";
        public static final String OooO0OO = "fahrenhe";
        public static final String OooO0Oo = "kelvin";
        public static final String OooO0o0 = "";

        /* JADX INFO: renamed from: com.ninja.engine.oO00OO0o$OooO0oO$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }
    }

    @InterfaceC1485da
    public static String OooO(@InterfaceC1485da Locale locale) {
        return OooOO0(locale, true);
    }

    public static String OooO00o(@InterfaceC1485da Locale locale) {
        return OooOOOo(java.util.Calendar.getInstance(locale).getFirstDayOfWeek());
    }

    public static String OooO0O0(@InterfaceC1485da Locale locale) {
        return android.text.format.DateFormat.getBestDateTimePattern(locale, "jm").contains("H") ? OooO0o.OooO0Oo : OooO0o.OooO0OO;
    }

    @InterfaceC1485da
    public static String OooO0OO() {
        return OooO0o(true);
    }

    @InterfaceC1485da
    public static String OooO0Oo(@InterfaceC1485da Locale locale) {
        return OooO0o0(locale, true);
    }

    @InterfaceC1485da
    public static String OooO0o(boolean z) {
        return OooO0o0(Build.VERSION.SDK_INT >= 24 ? OooO0O0.OooO0O0() : OooO0oO(), z);
    }

    @InterfaceC1485da
    public static String OooO0o0(@InterfaceC1485da Locale locale, boolean z) {
        String strOooOo0O = OooOo0O(C3197OooO0Oo.OooO00o, "", locale, z);
        if (strOooOo0O != null) {
            return strOooOo0O;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO0O0.OooO00o(locale);
        }
        return z ? C3197OooO0Oo.OooO0Oo : "";
    }

    public static Locale OooO0oO() {
        return Locale.getDefault();
    }

    @InterfaceC1485da
    public static String OooO0oo() {
        return OooOO0O(true);
    }

    @InterfaceC1485da
    public static String OooOO0(@InterfaceC1485da Locale locale, boolean z) {
        String strOooOo0O = OooOo0O(C3198OooO0o0.OooO00o, "", locale, z);
        return strOooOo0O != null ? strOooOo0O : OooO00o(locale);
    }

    @InterfaceC1485da
    public static String OooOO0O(boolean z) {
        return OooOO0(Build.VERSION.SDK_INT >= 24 ? OooO0O0.OooO0O0() : OooO0oO(), z);
    }

    @InterfaceC1485da
    public static String OooOO0o() {
        return OooOOOO(true);
    }

    @InterfaceC1485da
    public static String OooOOO(@InterfaceC1485da Locale locale, boolean z) {
        String strOooOo0O = OooOo0O(OooO0o.OooO00o, "", locale, z);
        if (strOooOo0O != null) {
            return strOooOo0O;
        }
        return Build.VERSION.SDK_INT >= 33 ? OooO0OO.OooO00o(locale) : OooO0O0(locale);
    }

    @InterfaceC1485da
    public static String OooOOO0(@InterfaceC1485da Locale locale) {
        return OooOOO(locale, true);
    }

    @InterfaceC1485da
    public static String OooOOOO(boolean z) {
        return OooOOO(Build.VERSION.SDK_INT >= 24 ? OooO0O0.OooO0O0() : OooO0oO(), z);
    }

    public static String OooOOOo(int i) {
        return (i < 1 || i > 7) ? "" : new String[]{C3198OooO0o0.OooO0O0, C3198OooO0o0.OooO0OO, C3198OooO0o0.OooO0Oo, C3198OooO0o0.OooO0o0, C3198OooO0o0.OooO0o, C3198OooO0o0.OooO0oO, C3198OooO0o0.OooO0oo}[i - 1];
    }

    @InterfaceC1485da
    public static String OooOOo() {
        return OooOo0(true);
    }

    public static String OooOOo0(Locale locale) {
        return Arrays.binarySearch(OooO0O0, locale.getCountry()) >= 0 ? C3199OooO0oO.OooO0OO : C3199OooO0oO.OooO0O0;
    }

    @InterfaceC1485da
    public static String OooOOoo(@InterfaceC1485da Locale locale) {
        return OooOo00(locale, true);
    }

    @InterfaceC1485da
    public static String OooOo0(boolean z) {
        return OooOo00(Build.VERSION.SDK_INT >= 24 ? OooO0O0.OooO0O0() : OooO0oO(), z);
    }

    @InterfaceC1485da
    public static String OooOo00(@InterfaceC1485da Locale locale, boolean z) {
        String strOooOo0O = OooOo0O(C3199OooO0oO.OooO00o, "", locale, z);
        if (strOooOo0O != null) {
            return strOooOo0O;
        }
        return Build.VERSION.SDK_INT >= 33 ? OooO0OO.OooO0OO(locale) : OooOOo0(locale);
    }

    public static String OooOo0O(String str, String str2, Locale locale, boolean z) {
        String unicodeLocaleType = locale.getUnicodeLocaleType(str);
        if (unicodeLocaleType != null) {
            return unicodeLocaleType;
        }
        if (z) {
            return null;
        }
        return str2;
    }
}
