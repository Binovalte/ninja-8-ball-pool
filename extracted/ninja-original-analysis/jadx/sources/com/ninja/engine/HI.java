package com.ninja.engine;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class HI {
    public static final int OooO00o = 8;
    public static final int OooO0O0 = 9;
    public static final int OooO0OO = 10;

    public static class OooO00o {
        public static void OooO00o(@InterfaceC1485da Window window, boolean z) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | o0OOO0O0.OooO0O0.OooO0o);
        }
    }

    @InterfaceC1300am(28)
    public static class OooO0O0 {
        public static <T> T OooO00o(Window window, int i) {
            return (T) window.requireViewById(i);
        }
    }

    @InterfaceC1300am(30)
    public static class OooO0OO {
        public static void OooO00o(@InterfaceC1485da Window window, boolean z) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.HI$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(35)
    public static class C0615OooO0Oo {
        public static void OooO00o(@InterfaceC1485da Window window, boolean z) {
            window.setDecorFitsSystemWindows(z);
        }
    }

    @InterfaceC1485da
    public static QJ OooO00o(@InterfaceC1485da Window window, @InterfaceC1485da View view) {
        return new QJ(window, view);
    }

    @InterfaceC1485da
    public static <T extends View> T OooO0O0(@InterfaceC1485da Window window, @InterfaceC4558ooOOOoO int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) OooO0O0.OooO00o(window, i);
        }
        T t = (T) window.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Window");
    }

    public static void OooO0OO(@InterfaceC1485da Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            C0615OooO0Oo.OooO00o(window, z);
        } else if (i >= 30) {
            OooO0OO.OooO00o(window, z);
        } else {
            OooO00o.OooO00o(window, z);
        }
    }
}
