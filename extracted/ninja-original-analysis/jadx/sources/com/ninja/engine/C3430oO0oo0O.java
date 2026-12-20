package com.ninja.engine;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.oO0oo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3430oO0oo0O {
    public static String OooO(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? WE.OooOOOo(locale).format(new Date(j)) : WE.OooOO0O(locale).format(new Date(j));
    }

    public static C2060ld<String, String> OooO00o(@InterfaceC0711Ka Long l, @InterfaceC0711Ka Long l2) {
        return OooO0O0(l, l2, null);
    }

    public static C2060ld<String, String> OooO0O0(@InterfaceC0711Ka Long l, @InterfaceC0711Ka Long l2, @InterfaceC0711Ka SimpleDateFormat simpleDateFormat) {
        if (l == null && l2 == null) {
            return C2060ld.OooO00o(null, null);
        }
        if (l == null) {
            return C2060ld.OooO00o(null, OooO0Oo(l2.longValue(), simpleDateFormat));
        }
        if (l2 == null) {
            return C2060ld.OooO00o(OooO0Oo(l.longValue(), simpleDateFormat), null);
        }
        Calendar calendarOooOo0O = WE.OooOo0O();
        Calendar calendarOooOo = WE.OooOo();
        calendarOooOo.setTimeInMillis(l.longValue());
        Calendar calendarOooOo2 = WE.OooOo();
        calendarOooOo2.setTimeInMillis(l2.longValue());
        if (simpleDateFormat != null) {
            return C2060ld.OooO00o(simpleDateFormat.format(new Date(l.longValue())), simpleDateFormat.format(new Date(l2.longValue())));
        }
        if (calendarOooOo.get(1) == calendarOooOo2.get(1)) {
            return calendarOooOo.get(1) == calendarOooOo0O.get(1) ? C2060ld.OooO00o(OooO0oO(l.longValue(), Locale.getDefault()), OooO0oO(l2.longValue(), Locale.getDefault())) : C2060ld.OooO00o(OooO0oO(l.longValue(), Locale.getDefault()), OooOOO(l2.longValue(), Locale.getDefault()));
        }
        return C2060ld.OooO00o(OooOOO(l.longValue(), Locale.getDefault()), OooOOO(l2.longValue(), Locale.getDefault()));
    }

    public static String OooO0OO(long j) {
        return OooO0Oo(j, null);
    }

    public static String OooO0Oo(long j, @InterfaceC0711Ka SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j));
        }
        return OooOOo0(j) ? OooO0o(j) : OooOOO0(j);
    }

    public static String OooO0o(long j) {
        return OooO0oO(j, Locale.getDefault());
    }

    public static String OooO0o0(Context context, long j, boolean z, boolean z2, boolean z3) {
        String strOooOO0 = OooOO0(j);
        if (z) {
            strOooOO0 = String.format(context.getString(C1293ak.OooOOO0.o000OOo0), strOooOO0);
        }
        if (z2) {
            return String.format(context.getString(C1293ak.OooOOO0.o000O0oO), strOooOO0);
        }
        return z3 ? String.format(context.getString(C1293ak.OooOOO0.o000), strOooOO0) : strOooOO0;
    }

    public static String OooO0oO(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? WE.OooO0OO(locale).format(new Date(j)) : WE.OooOOOO(locale).format(new Date(j));
    }

    public static String OooO0oo(long j) {
        return OooO(j, Locale.getDefault());
    }

    public static String OooOO0(long j) {
        return OooOOo0(j) ? OooO0oo(j) : OooOOOO(j);
    }

    public static String OooOO0O(Context context, int i) {
        return WE.OooOo0O().get(1) == i ? String.format(context.getString(C1293ak.OooOOO0.o000O0O), Integer.valueOf(i)) : String.format(context.getString(C1293ak.OooOOO0.o000Oo0), Integer.valueOf(i));
    }

    public static String OooOO0o(long j) {
        return Build.VERSION.SDK_INT >= 24 ? WE.OooOoOO(Locale.getDefault()).format(new Date(j)) : DateUtils.formatDateTime(null, j, 8228);
    }

    public static String OooOOO(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? WE.OooOoO(locale).format(new Date(j)) : WE.OooOOO0(locale).format(new Date(j));
    }

    public static String OooOOO0(long j) {
        return OooOOO(j, Locale.getDefault());
    }

    public static String OooOOOO(long j) {
        return OooOOOo(j, Locale.getDefault());
    }

    public static String OooOOOo(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? WE.OooOoo0(locale).format(new Date(j)) : WE.OooOO0O(locale).format(new Date(j));
    }

    public static boolean OooOOo0(long j) {
        Calendar calendarOooOo0O = WE.OooOo0O();
        Calendar calendarOooOo = WE.OooOo();
        calendarOooOo.setTimeInMillis(j);
        return calendarOooOo0O.get(1) == calendarOooOo.get(1);
    }
}
