package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ow, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4930ow extends C2221nw {
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Byte o0000O(@InterfaceC1993ka String str, int i) {
        int iIntValue;
        C4897ooooo0.OooOOOo(str, "<this>");
        Integer numO0000OO = o0000OO(str, i);
        if (numO0000OO == null || (iIntValue = numO0000OO.intValue()) < -128 || iIntValue > 127) {
            return null;
        }
        return Byte.valueOf((byte) iIntValue);
    }

    @InterfaceC1993ka
    public static final Void o0000O0O(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "input");
        throw new NumberFormatException("Invalid number format: '" + str + '\'');
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Integer o0000OO(@InterfaceC1993ka String str, int i) {
        boolean z;
        int i2;
        int i3;
        C4897ooooo0.OooOOOo(str, "<this>");
        C3018o0oOoo0O.OooO00o(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        int i5 = -2147483647;
        if (C4897ooooo0.OooOo00(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i5 = Integer.MIN_VALUE;
                z = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z = false;
            }
        } else {
            z = false;
            i2 = 0;
        }
        int i6 = -59652323;
        while (i2 < length) {
            int iOooO0O0 = C3018o0oOoo0O.OooO0O0(str.charAt(i2), i);
            if (iOooO0O0 < 0) {
                return null;
            }
            if ((i4 < i6 && (i6 != -59652323 || i4 < (i6 = i5 / i))) || (i3 = i4 * i) < i5 + iOooO0O0) {
                return null;
            }
            i4 = i3 - iOooO0O0;
            i2++;
        }
        return z ? Integer.valueOf(i4) : Integer.valueOf(-i4);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Integer o0000OO0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o0000OO(str, 10);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static Long o0000OOO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o0000OOo(str, 10);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Long o0000OOo(@InterfaceC1993ka String str, int i) {
        boolean z;
        C4897ooooo0.OooOOOo(str, "<this>");
        C3018o0oOoo0O.OooO00o(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        long j = -9223372036854775807L;
        if (C4897ooooo0.OooOo00(cCharAt, 48) < 0) {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j = Long.MIN_VALUE;
                i2 = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                i2 = 1;
                z = false;
            }
        } else {
            z = false;
        }
        long j2 = -256204778801521550L;
        long j3 = 0;
        long j4 = -256204778801521550L;
        while (i2 < length) {
            int iOooO0O0 = C3018o0oOoo0O.OooO0O0(str.charAt(i2), i);
            if (iOooO0O0 < 0) {
                return null;
            }
            if (j3 < j4) {
                if (j4 == j2) {
                    j4 = j / ((long) i);
                    if (j3 < j4) {
                    }
                }
                return null;
            }
            long j5 = j3 * ((long) i);
            long j6 = iOooO0O0;
            if (j5 < j + j6) {
                return null;
            }
            j3 = j5 - j6;
            i2++;
            j2 = -256204778801521550L;
        }
        return z ? Long.valueOf(j3) : Long.valueOf(-j3);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Short o0000Oo(@InterfaceC1993ka String str, int i) {
        int iIntValue;
        C4897ooooo0.OooOOOo(str, "<this>");
        Integer numO0000OO = o0000OO(str, i);
        if (numO0000OO == null || (iIntValue = numO0000OO.intValue()) < -32768 || iIntValue > 32767) {
            return null;
        }
        return Short.valueOf((short) iIntValue);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Short o0000Oo0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o0000Oo(str, 10);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Byte o000OO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o0000O(str, 10);
    }
}
