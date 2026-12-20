package com.ninja.engine;

import java.math.RoundingMode;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nDurationJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationJvm.kt\nkotlin/time/DurationJvmKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
public final class C3669oOOo0O00 {
    public static final boolean OooO00o = false;

    @InterfaceC1993ka
    public static final ThreadLocal<DecimalFormat>[] OooO0O0;

    static {
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i = 0; i < 4; i++) {
            threadLocalArr[i] = new ThreadLocal<>();
        }
        OooO0O0 = threadLocalArr;
    }

    public static final DecimalFormat OooO00o(int i) {
        DecimalFormat decimalFormat = new DecimalFormat(C1956k9.o0000Ooo);
        if (i > 0) {
            decimalFormat.setMinimumFractionDigits(i);
        }
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat;
    }

    @InterfaceC1993ka
    public static final String OooO0O0(double d, int i) {
        DecimalFormat decimalFormatOooO00o;
        ThreadLocal<DecimalFormat>[] threadLocalArr = OooO0O0;
        if (i < threadLocalArr.length) {
            ThreadLocal<DecimalFormat> threadLocal = threadLocalArr[i];
            DecimalFormat decimalFormatOooO00o2 = threadLocal.get();
            if (decimalFormatOooO00o2 == null) {
                decimalFormatOooO00o2 = OooO00o(i);
                threadLocal.set(decimalFormatOooO00o2);
            } else {
                C4897ooooo0.OooOOO0(decimalFormatOooO00o2);
            }
            decimalFormatOooO00o = decimalFormatOooO00o2;
        } else {
            decimalFormatOooO00o = OooO00o(i);
        }
        String str = decimalFormatOooO00o.format(d);
        C4897ooooo0.OooOOOO(str, "format(...)");
        return str;
    }

    @InterfaceC1993ka
    public static final String OooO0OO(double d, int i) {
        DecimalFormat decimalFormatOooO00o = OooO00o(0);
        decimalFormatOooO00o.setMaximumFractionDigits(i);
        String str = decimalFormatOooO00o.format(d);
        C4897ooooo0.OooOOOO(str, "format(...)");
        return str;
    }

    public static final boolean OooO0Oo() {
        return OooO00o;
    }
}
