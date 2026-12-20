package com.ninja.engine;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.wA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5396wA {
    public static final String OooO00o = "Trace";
    public static final int OooO0O0 = 127;
    public static long OooO0OO;
    public static Method OooO0Oo;
    public static Method OooO0o;
    public static Method OooO0o0;
    public static Method OooO0oO;
    public static boolean OooO0oo;

    public static boolean OooO() {
        return Build.VERSION.SDK_INT >= 29 ? C5520yA.OooO0OO() : OooOO0();
    }

    public static void OooO00o(@InterfaceC1485da String str, int i) {
        int i2 = Build.VERSION.SDK_INT;
        String strOooOOO0 = OooOOO0(str);
        if (i2 >= 29) {
            C5520yA.OooO00o(strOooOOO0, i);
        } else {
            OooO0O0(strOooOOO0, i);
        }
    }

    public static void OooO0O0(@InterfaceC1485da String str, int i) {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            OooO0o0.invoke(null, Long.valueOf(OooO0OO), str, Integer.valueOf(i));
        } catch (Exception e) {
            OooO0oo("asyncTraceBegin", e);
        }
    }

    public static void OooO0OO(@InterfaceC1485da String str) {
        C5454xA.OooO00o(OooOOO0(str));
    }

    public static void OooO0Oo(@InterfaceC1485da String str, int i) {
        int i2 = Build.VERSION.SDK_INT;
        String strOooOOO0 = OooOOO0(str);
        if (i2 >= 29) {
            C5520yA.OooO0O0(strOooOOO0, i);
        } else {
            OooO0o0(strOooOOO0, i);
        }
    }

    public static void OooO0o() {
        C5454xA.OooO0O0();
    }

    public static void OooO0o0(@InterfaceC1485da String str, int i) {
        try {
            if (OooO0o == null) {
                OooO0o = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            OooO0o.invoke(null, Long.valueOf(OooO0OO), str, Integer.valueOf(i));
        } catch (Exception e) {
            OooO0oo("asyncTraceEnd", e);
        }
    }

    public static void OooO0oO() {
        if (Build.VERSION.SDK_INT < 31) {
            try {
                if (OooO0oo) {
                    return;
                }
                OooO0oo = true;
                Trace.class.getMethod("setAppTracingAllowed", Boolean.TYPE).invoke(null, Boolean.TRUE);
            } catch (Exception e) {
                OooO0oo("setAppTracingAllowed", e);
            }
        }
    }

    public static void OooO0oo(@InterfaceC1485da String str, @InterfaceC1485da Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to call ");
        sb.append(str);
        sb.append(" via reflection");
    }

    public static boolean OooOO0() {
        try {
            if (OooO0Oo == null) {
                OooO0OO = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                OooO0Oo = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) OooO0Oo.invoke(null, Long.valueOf(OooO0OO))).booleanValue();
        } catch (Exception e) {
            OooO0oo("isTagEnabled", e);
            return false;
        }
    }

    public static void OooOO0O(@InterfaceC1485da String str, int i) {
        int i2 = Build.VERSION.SDK_INT;
        String strOooOOO0 = OooOOO0(str);
        if (i2 >= 29) {
            C5520yA.OooO0Oo(strOooOOO0, i);
        } else {
            OooOO0o(strOooOOO0, i);
        }
    }

    public static void OooOO0o(@InterfaceC1485da String str, int i) {
        try {
            if (OooO0oO == null) {
                OooO0oO = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            OooO0oO.invoke(null, Long.valueOf(OooO0OO), str, Integer.valueOf(i));
        } catch (Exception e) {
            OooO0oo("traceCounter", e);
        }
    }

    @InterfaceC1485da
    public static String OooOOO0(@InterfaceC1485da String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
