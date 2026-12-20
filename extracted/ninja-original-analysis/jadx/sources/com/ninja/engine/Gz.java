package com.ninja.engine;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class Gz {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static final int OooO00o = 19;
    public static final int OooO0O0 = 60;
    public static final int OooO0OO = 3600;
    public static final int OooO0Oo = 86400;
    public static final Object OooO0o0 = new Object();
    public static char[] OooO0o = new char[24];

    public static int OooO00o(int i, int i2, boolean z, int i3) {
        if (i > 99 || (z && i3 >= 3)) {
            return i2 + 3;
        }
        if (i > 9 || (z && i3 >= 2)) {
            return i2 + 2;
        }
        if (z || i > 0) {
            return i2 + 1;
        }
        return 0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static void OooO0O0(long j, long j2, PrintWriter printWriter) {
        if (j == 0) {
            printWriter.print("--");
        } else {
            OooO0Oo(j - j2, printWriter, 0);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static void OooO0OO(long j, PrintWriter printWriter) {
        OooO0Oo(j, printWriter, 0);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static void OooO0Oo(long j, PrintWriter printWriter, int i) {
        synchronized (OooO0o0) {
            printWriter.print(new String(OooO0o, 0, OooO0o(j, i)));
        }
    }

    public static int OooO0o(long j, int i) {
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j2 = j;
        if (OooO0o.length < i) {
            OooO0o = new char[i];
        }
        char[] cArr = OooO0o;
        if (j2 == 0) {
            int i7 = i - 1;
            while (i7 > 0) {
                cArr[0] = ' ';
            }
            cArr[0] = '0';
            return 1;
        }
        if (j2 > 0) {
            c = '+';
        } else {
            j2 = -j2;
            c = '-';
        }
        int i8 = (int) (j2 % 1000);
        int iFloor = (int) Math.floor(j2 / 1000);
        if (iFloor > 86400) {
            i2 = iFloor / OooO0Oo;
            iFloor -= OooO0Oo * i2;
        } else {
            i2 = 0;
        }
        if (iFloor > 3600) {
            i3 = iFloor / OooO0OO;
            iFloor -= i3 * OooO0OO;
        } else {
            i3 = 0;
        }
        if (iFloor > 60) {
            int i9 = iFloor / 60;
            i4 = iFloor - (i9 * 60);
            i5 = i9;
        } else {
            i4 = iFloor;
            i5 = 0;
        }
        if (i != 0) {
            int iOooO00o = OooO00o(i2, 1, false, 0);
            int iOooO00o2 = iOooO00o + OooO00o(i3, 1, iOooO00o > 0, 2);
            int iOooO00o3 = iOooO00o2 + OooO00o(i5, 1, iOooO00o2 > 0, 2);
            int iOooO00o4 = iOooO00o3 + OooO00o(i4, 1, iOooO00o3 > 0, 2);
            i6 = 0;
            for (int iOooO00o5 = iOooO00o4 + OooO00o(i8, 2, true, iOooO00o4 > 0 ? 3 : 0) + 1; iOooO00o5 < i; iOooO00o5++) {
                cArr[i6] = ' ';
                i6++;
            }
        } else {
            i6 = 0;
        }
        cArr[i6] = c;
        int i10 = i6 + 1;
        boolean z = i != 0;
        int iOooO0oO = OooO0oO(cArr, i2, 'd', i10, false, 0);
        int iOooO0oO2 = OooO0oO(cArr, i3, 'h', iOooO0oO, iOooO0oO != i10, z ? 2 : 0);
        int iOooO0oO3 = OooO0oO(cArr, i5, 'm', iOooO0oO2, iOooO0oO2 != i10, z ? 2 : 0);
        int iOooO0oO4 = OooO0oO(cArr, i4, 's', iOooO0oO3, iOooO0oO3 != i10, z ? 2 : 0);
        int iOooO0oO5 = OooO0oO(cArr, i8, 'm', iOooO0oO4, true, (!z || iOooO0oO4 == i10) ? 0 : 3);
        cArr[iOooO0oO5] = 's';
        return iOooO0oO5 + 1;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static void OooO0o0(long j, StringBuilder sb) {
        synchronized (OooO0o0) {
            sb.append(OooO0o, 0, OooO0o(j, 0));
        }
    }

    public static int OooO0oO(char[] cArr, int i, char c, int i2, boolean z, int i3) {
        int i4;
        if (!z && i <= 0) {
            return i2;
        }
        if ((!z || i3 < 3) && i <= 99) {
            i4 = i2;
        } else {
            int i5 = i / 100;
            cArr[i2] = (char) (i5 + 48);
            i4 = i2 + 1;
            i -= i5 * 100;
        }
        if ((z && i3 >= 2) || i > 9 || i2 != i4) {
            int i6 = i / 10;
            cArr[i4] = (char) (i6 + 48);
            i4++;
            i -= i6 * 10;
        }
        cArr[i4] = (char) (i + 48);
        cArr[i4 + 1] = c;
        return i4 + 2;
    }
}
