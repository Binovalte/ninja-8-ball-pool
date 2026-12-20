package com.ninja.engine;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.zA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C5590zA {
    public static final String OooO00o = "TraceCompat";
    public static long OooO0O0;
    public static Method OooO0OO;
    public static Method OooO0Oo;
    public static Method OooO0o;
    public static Method OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.zA$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        public static void OooO00o(String str, int i) {
            Trace.beginAsyncSection(str, i);
        }

        public static void OooO0O0(String str, int i) {
            Trace.endAsyncSection(str, i);
        }

        public static boolean OooO0OO() {
            return Trace.isEnabled();
        }

        public static void OooO0Oo(String str, long j) {
            Trace.setCounter(str, j);
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                OooO0O0 = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                OooO0OO = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                OooO0Oo = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                OooO0o0 = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                OooO0o = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception unused) {
            }
        }
    }

    public static void OooO00o(@InterfaceC1485da String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO00o.OooO00o(str, i);
        } else {
            try {
                OooO0Oo.invoke(null, Long.valueOf(OooO0O0), str, Integer.valueOf(i));
            } catch (Exception unused) {
            }
        }
    }

    public static void OooO0O0(@InterfaceC1485da String str) {
        Trace.beginSection(str);
    }

    public static void OooO0OO(@InterfaceC1485da String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO00o.OooO0O0(str, i);
        } else {
            try {
                OooO0o0.invoke(null, Long.valueOf(OooO0O0), str, Integer.valueOf(i));
            } catch (Exception unused) {
            }
        }
    }

    public static void OooO0Oo() {
        Trace.endSection();
    }

    public static void OooO0o(@InterfaceC1485da String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO00o.OooO0Oo(str, i);
        } else {
            try {
                OooO0o.invoke(null, Long.valueOf(OooO0O0), str, Integer.valueOf(i));
            } catch (Exception unused) {
            }
        }
    }

    public static boolean OooO0o0() {
        if (Build.VERSION.SDK_INT >= 29) {
            return OooO00o.OooO0OO();
        }
        try {
            return ((Boolean) OooO0OO.invoke(null, Long.valueOf(OooO0O0))).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }
}
