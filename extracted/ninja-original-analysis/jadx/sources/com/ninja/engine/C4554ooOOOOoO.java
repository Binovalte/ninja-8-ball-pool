package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOOOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4554ooOOOOoO {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final int[] OooO00o = new int[0];

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final long[] OooO0O0 = new long[0];

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Object[] OooO0OO = new Object[0];

    public static final int OooO00o(@InterfaceC1993ka int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "array");
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int OooO0O0(@InterfaceC1993ka long[] jArr, int i, long j) {
        C4897ooooo0.OooOOOo(jArr, "array");
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static final boolean OooO0OO(@InterfaceC0687Ja Object obj, @InterfaceC0687Ja Object obj2) {
        return C4897ooooo0.OooO0oO(obj, obj2);
    }

    public static final int OooO0Oo(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            int i3 = (1 << i2) - 12;
            if (i <= i3) {
                return i3;
            }
        }
        return i;
    }

    public static final int OooO0o(int i) {
        return OooO0Oo(i * 8) / 8;
    }

    public static final int OooO0o0(int i) {
        return OooO0Oo(i * 4) / 4;
    }
}
