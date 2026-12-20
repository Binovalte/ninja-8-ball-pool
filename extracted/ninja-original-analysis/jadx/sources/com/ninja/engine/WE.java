package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.icu.text.DisplayContext;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class WE {
    public static final String OooO00o = "UTC";
    public static AtomicReference<Ez> OooO0O0 = new AtomicReference<>();

    public static DateFormat OooO(int i, Locale locale) {
        DateFormat dateInstance = DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(OooOo0());
        return dateInstance;
    }

    public static long OooO00o(long j) {
        Calendar calendarOooOo = OooOo();
        calendarOooOo.setTimeInMillis(j);
        return OooO0o(calendarOooOo).getTimeInMillis();
    }

    public static int OooO0O0(@InterfaceC1485da String str, @InterfaceC1485da String str2, int i, int i2) {
        while (i2 >= 0 && i2 < str.length() && str2.indexOf(str.charAt(i2)) == -1) {
            if (str.charAt(i2) == '\'') {
                do {
                    i2 += i;
                    if (i2 < 0 || i2 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i2) != '\'');
            }
            i2 += i;
        }
        return i2;
    }

    @TargetApi(24)
    public static android.icu.text.DateFormat OooO0OO(Locale locale) {
        return OooO0Oo("MMMd", locale);
    }

    @TargetApi(24)
    public static android.icu.text.DateFormat OooO0Oo(String str, Locale locale) {
        android.icu.text.DateFormat instanceForSkeleton = android.icu.text.DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(OooOo0o());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    public static Calendar OooO0o(Calendar calendar) {
        Calendar calendarOooOoO0 = OooOoO0(calendar);
        Calendar calendarOooOo = OooOo();
        calendarOooOo.set(calendarOooOoO0.get(1), calendarOooOoO0.get(2), calendarOooOoO0.get(5));
        return calendarOooOo;
    }

    @InterfaceC1485da
    public static String OooO0o0(@InterfaceC1485da String str) {
        return str.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    public static SimpleDateFormat OooO0oO() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(OooO0o0(((SimpleDateFormat) DateFormat.getDateInstance(3, Locale.getDefault())).toPattern()), Locale.getDefault());
        simpleDateFormat.setTimeZone(OooOo0());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    public static String OooO0oo(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(C1293ak.OooOOO0.o000OOO);
        String string2 = resources.getString(C1293ak.OooOOO0.o000OO0o);
        String string3 = resources.getString(C1293ak.OooOOO0.o0OoO0o);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", C1445d.Oooo0oo).replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace(C1445d.Oooo0oo, string3).replace("M", string2).replace("y", string);
    }

    public static DateFormat OooOO0() {
        return OooOO0O(Locale.getDefault());
    }

    public static DateFormat OooOO0O(Locale locale) {
        return OooO(0, locale);
    }

    public static DateFormat OooOO0o() {
        return OooOOO0(Locale.getDefault());
    }

    public static DateFormat OooOOO() {
        return OooOOOO(Locale.getDefault());
    }

    public static DateFormat OooOOO0(Locale locale) {
        return OooO(2, locale);
    }

    public static DateFormat OooOOOO(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) OooOOO0(locale);
        simpleDateFormat.applyPattern(OooOoo(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    @TargetApi(24)
    public static android.icu.text.DateFormat OooOOOo(Locale locale) {
        return OooO0Oo("MMMMEEEEd", locale);
    }

    public static SimpleDateFormat OooOOo(String str) {
        return OooOOoo(str, Locale.getDefault());
    }

    public static DateFormat OooOOo0(@InterfaceC1485da DateFormat dateFormat) {
        DateFormat dateFormat2 = (DateFormat) dateFormat.clone();
        dateFormat2.setTimeZone(OooOo0());
        return dateFormat2;
    }

    public static SimpleDateFormat OooOOoo(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(OooOo0());
        return simpleDateFormat;
    }

    public static Calendar OooOo() {
        return OooOoO0(null);
    }

    public static TimeZone OooOo0() {
        return TimeZone.getTimeZone("UTC");
    }

    public static Ez OooOo00() {
        Ez ez = OooO0O0.get();
        return ez == null ? Ez.OooO0o0() : ez;
    }

    public static Calendar OooOo0O() {
        Calendar calendarOooO0OO = OooOo00().OooO0OO();
        calendarOooO0OO.set(11, 0);
        calendarOooO0OO.set(12, 0);
        calendarOooO0OO.set(13, 0);
        calendarOooO0OO.set(14, 0);
        calendarOooO0OO.setTimeZone(OooOo0());
        return calendarOooO0OO;
    }

    @TargetApi(24)
    public static android.icu.util.TimeZone OooOo0o() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    @TargetApi(24)
    public static android.icu.text.DateFormat OooOoO(Locale locale) {
        return OooO0Oo("yMMMd", locale);
    }

    public static Calendar OooOoO0(@InterfaceC0711Ka Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(OooOo0());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    @TargetApi(24)
    public static android.icu.text.DateFormat OooOoOO(Locale locale) {
        return OooO0Oo("yMMMM", locale);
    }

    @InterfaceC1485da
    public static String OooOoo(@InterfaceC1485da String str) {
        int iOooO0O0 = OooO0O0(str, "yY", 1, 0);
        if (iOooO0O0 >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int iOooO0O1 = OooO0O0(str, "EMd", 1, iOooO0O0);
        if (iOooO0O1 < str.length()) {
            str2 = "EMd,";
        }
        return str.replace(str.substring(OooO0O0(str, str2, -1, iOooO0O0) + 1, iOooO0O1), " ").trim();
    }

    @TargetApi(24)
    public static android.icu.text.DateFormat OooOoo0(Locale locale) {
        return OooO0Oo("yMMMMEEEEd", locale);
    }

    public static void OooOooO(@InterfaceC0711Ka Ez ez) {
        OooO0O0.set(ez);
    }
}
