package com.ninja.engine;

import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.ooO00o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4418ooO00o0 {
    public static final int OooO = 8;
    public static final int OooO00o = -1;
    public static final int OooO0O0 = 0;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 3;
    public static final int OooO0o = 6;
    public static final int OooO0o0 = 4;
    public static final int OooO0oO = 3;
    public static final int OooO0oo = 7;
    public static final int OooOO0 = 9;
    public static final int OooOO0O = 12;
    public static final int OooOO0o = 13;
    public static final int OooOOO = 17;
    public static final int OooOOO0 = 16;
    public static final int OooOOOO = 21;
    public static final int OooOOOo = 22;
    public static final int OooOOo = 24;
    public static final int OooOOo0 = 23;
    public static final int OooOOoo = 25;
    public static final int OooOo = 1;
    public static final int OooOo0 = 27;
    public static final int OooOo00 = 26;

    @PH
    public static final int OooOo0O = 0;

    @PH
    public static final int OooOo0o = 27;

    /* JADX INFO: renamed from: com.ninja.engine.ooO00o0$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooO00o0$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    /* JADX WARN: Code duplicated, block: B:24:0x002d  */
    /* JADX WARN: Code duplicated, block: B:25:0x002f  */
    public static int OooO00o(int i) {
        int i2 = -1;
        if (i == -1) {
            return -1;
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 0;
        if (i3 < 34) {
            switch (i) {
                case 21:
                case 23:
                case 26:
                    i = 6;
                    break;
                case 22:
                case 24:
                case 27:
                    i = 4;
                    break;
                case 25:
                    i = 0;
                    break;
            }
        }
        if (i3 >= 30) {
            i4 = i;
        } else if (i == 12) {
            i4 = 1;
        } else if (i == 13) {
            i4 = 6;
        } else if (i == 16) {
            i4 = 1;
        } else if (i != 17) {
            i4 = i;
        }
        if (i3 >= 27 || (i4 != 7 && i4 != 8 && i4 != 9)) {
            i2 = i4;
        }
        if (i3 >= 23 || i2 != 6) {
            return i2;
        }
        return 4;
    }
}
