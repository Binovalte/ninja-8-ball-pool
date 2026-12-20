package com.ninja.engine;

import android.text.TextUtils;
import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1760hh {
    public static void OooO00o(boolean z) {
        OooO0O0(z, "");
    }

    public static void OooO0O0(boolean z, @InterfaceC1485da String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    @InterfaceC1485da
    public static String OooO0OO(@InterfaceC0711Ka String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        return str;
    }

    @InterfaceC1485da
    public static <T extends Collection<Y>, Y> T OooO0Oo(@InterfaceC1485da T t) {
        if (t.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        return t;
    }

    @InterfaceC1485da
    public static <T> T OooO0o(@InterfaceC0711Ka T t, @InterfaceC1485da String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    @InterfaceC1485da
    public static <T> T OooO0o0(@InterfaceC0711Ka T t) {
        return (T) OooO0o(t, "Argument must not be null");
    }
}
