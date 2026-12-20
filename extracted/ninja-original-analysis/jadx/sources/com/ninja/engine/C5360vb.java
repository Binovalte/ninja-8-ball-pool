package com.ninja.engine;

import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5360vb {
    public static boolean OooO00o(@InterfaceC0711Ka Object obj, @InterfaceC0711Ka Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static int OooO0O0(@InterfaceC0711Ka Object... objArr) {
        return Objects.hash(objArr);
    }

    public static int OooO0OO(@InterfaceC0711Ka Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @InterfaceC1485da
    public static <T> T OooO0Oo(@InterfaceC0711Ka T t) {
        t.getClass();
        return t;
    }

    @InterfaceC0711Ka
    public static String OooO0o(@InterfaceC0711Ka Object obj, @InterfaceC0711Ka String str) {
        return obj != null ? obj.toString() : str;
    }

    @InterfaceC1485da
    public static <T> T OooO0o0(@InterfaceC0711Ka T t, @InterfaceC1485da String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }
}
