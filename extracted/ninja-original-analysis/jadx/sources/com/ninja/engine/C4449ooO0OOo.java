package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.ooO0OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nHexExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,591:1\n1#2:592\n1183#3,3:593\n1183#3,3:596\n*S KotlinDebug\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n13#1:593,3\n14#1:596,3\n*E\n"})
public final class C4449ooO0OOo {

    @InterfaceC1993ka
    public static final String OooO00o = "0123456789abcdef";

    @InterfaceC1993ka
    public static final String OooO0O0 = "0123456789ABCDEF";

    @InterfaceC1993ka
    public static final int[] OooO0OO;

    static {
        int[] iArr = new int[128];
        int i = 0;
        for (int i2 = 0; i2 < 128; i2++) {
            iArr[i2] = -1;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < OooO00o.length()) {
            iArr[OooO00o.charAt(i3)] = i4;
            i3++;
            i4++;
        }
        int i5 = 0;
        while (i < OooO0O0.length()) {
            iArr[OooO0O0.charAt(i)] = i5;
            i++;
            i5++;
        }
        OooO0OO = iArr;
    }

    public static /* synthetic */ byte OooO(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooO0oO(str, i, i2, c4454ooO0Oo00);
    }

    public static final long OooO00o(long j, int i, int i2) {
        if (i <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        long j2 = i;
        return (j * j2) + (((long) i2) * (j2 - 1));
    }

    public static final int OooO0O0(String str, String str2, int i, int i2, String str3) {
        int length = str2.length() + i;
        if (length <= i2 && C4989pw.o000o0Oo(str, i, str2, 0, str2.length(), true)) {
            return length;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Expected ");
        sb.append(str3);
        sb.append(" \"");
        sb.append(str2);
        sb.append("\" at index ");
        sb.append(i);
        sb.append(", but was ");
        int iOooOoo0 = C0555Ek.OooOoo0(length, i2);
        C4897ooooo0.OooOOO(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, iOooOoo0);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        sb.append(strSubstring);
        throw new NumberFormatException(sb.toString());
    }

    public static final void OooO0OO(String str, int i, int i2, int i3, boolean z) {
        int i4 = i2 - i;
        if (z) {
            if (i4 == i3) {
                return;
            }
        } else if (i4 <= i3) {
            return;
        }
        String str2 = z ? "exactly" : "at most";
        C4897ooooo0.OooOOO(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, i2);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str2 + ' ' + i3 + " hexadecimal digits at index " + i + ", but was " + strSubstring + " of length " + i4);
    }

    public static final int OooO0Oo(String str, int i, int i2) {
        if (str.charAt(i) == '\r') {
            int i3 = i + 1;
            return (i3 >= i2 || str.charAt(i3) != '\n') ? i3 : i + 2;
        }
        if (str.charAt(i) == '\n') {
            return i + 1;
        }
        throw new NumberFormatException("Expected a new line at index " + i + ", but was " + str.charAt(i));
    }

    public static final int OooO0o(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i8 = i - 1;
        int i9 = i8 / i2;
        int i10 = (i2 - 1) / i3;
        int i11 = i % i2;
        if (i11 != 0) {
            i2 = i11;
        }
        int i12 = (i10 * i9) + ((i2 - 1) / i3);
        long j = ((long) i9) + (((long) i12) * ((long) i4)) + (((long) ((i8 - i9) - i12)) * ((long) i5)) + (((long) i) * (((long) i6) + 2 + ((long) i7)));
        if (C0555Ek.o00000Oo(new C4661ooOoOoo(0, Integer.MAX_VALUE), j)) {
            return (int) j;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) C5399wD.Oooooo0(C5399wD.OooOO0o(j))));
    }

    public static final int OooO0o0(String str, int i) {
        int i2;
        char cCharAt = str.charAt(i);
        if (cCharAt <= 127 && (i2 = OooO0OO[cCharAt]) >= 0) {
            return i2;
        }
        throw new NumberFormatException("Expected a hexadecimal digit at index " + i + ", but was " + str.charAt(i));
    }

    @InterfaceC4564ooOOOooo
    public static final byte OooO0oO(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00) {
        return (byte) OooOo0o(str, i, i2, c4454ooO0Oo00, 2);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC4564ooOOOooo
    public static final byte OooO0oo(@InterfaceC1993ka String str, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return OooO0oO(str, 0, str.length(), c4454ooO0Oo00);
    }

    public static /* synthetic */ byte OooOO0(String str, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooO0oo(str, c4454ooO0Oo00);
    }

    @InterfaceC4564ooOOOooo
    public static final byte[] OooOO0O(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00) {
        int iOooO0O0 = i;
        AbstractC0888OooOoo.OooOOoo.OooO00o(iOooO0O0, i2, str.length());
        if (iOooO0O0 == i2) {
            return new byte[0];
        }
        C4454ooO0Oo00.OooO0O0 oooO0O0OooO0OO = c4454ooO0Oo00.OooO0OO();
        int iOooO0oO = oooO0O0OooO0OO.OooO0oO();
        int iOooO0o = oooO0O0OooO0OO.OooO0o();
        String strOooO0OO = oooO0O0OooO0OO.OooO0OO();
        String strOooO0o0 = oooO0O0OooO0OO.OooO0o0();
        String strOooO0Oo = oooO0O0OooO0OO.OooO0Oo();
        String strOooO0oo = oooO0O0OooO0OO.OooO0oo();
        String str2 = strOooO0Oo;
        int iOooOoo = OooOoo(i2 - iOooO0O0, iOooO0oO, iOooO0o, strOooO0oo.length(), strOooO0Oo.length(), strOooO0OO.length(), strOooO0o0.length());
        byte[] bArr = new byte[iOooOoo];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (iOooO0O0 < i2) {
            if (i4 == iOooO0oO) {
                iOooO0O0 = OooO0Oo(str, iOooO0O0, i2);
                i4 = 0;
            } else {
                if (i5 == iOooO0o) {
                    iOooO0O0 = OooO0O0(str, strOooO0oo, iOooO0O0, i2, "group separator");
                } else if (i5 != 0) {
                    iOooO0O0 = OooO0O0(str, str2, iOooO0O0, i2, "byte separator");
                }
                i4++;
                i5++;
                int iOooO0O1 = OooO0O0(str, strOooO0OO, iOooO0O0, i2, "byte prefix");
                OooO0OO(str, iOooO0O1, C0555Ek.OooOoo0(iOooO0O1 + 2, i2), 2, true);
                int iOooO0o0 = OooO0o0(str, iOooO0O1) << 4;
                bArr[i3] = (byte) (iOooO0o0 | OooO0o0(str, iOooO0O1 + 1));
                iOooO0O0 = OooO0O0(str, strOooO0o0, iOooO0O1 + 2, i2, "byte suffix");
                i3++;
                str2 = str2;
            }
            i5 = 0;
            i4++;
            i5++;
            int iOooO0O2 = OooO0O0(str, strOooO0OO, iOooO0O0, i2, "byte prefix");
            OooO0OO(str, iOooO0O2, C0555Ek.OooOoo0(iOooO0O2 + 2, i2), 2, true);
            int iOooO0o1 = OooO0o0(str, iOooO0O2) << 4;
            bArr[i3] = (byte) (iOooO0o1 | OooO0o0(str, iOooO0O2 + 1));
            iOooO0O0 = OooO0O0(str, strOooO0o0, iOooO0O2 + 2, i2, "byte suffix");
            i3++;
            str2 = str2;
        }
        if (i3 == iOooOoo) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC4564ooOOOooo
    public static final byte[] OooOO0o(@InterfaceC1993ka String str, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return OooOO0O(str, 0, str.length(), c4454ooO0Oo00);
    }

    public static /* synthetic */ byte[] OooOOO(String str, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOO0o(str, c4454ooO0Oo00);
    }

    public static /* synthetic */ byte[] OooOOO0(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOO0O(str, i, i2, c4454ooO0Oo00);
    }

    @InterfaceC4564ooOOOooo
    public static final int OooOOOO(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00) {
        return (int) OooOo0o(str, i, i2, c4454ooO0Oo00, 8);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC4564ooOOOooo
    public static final int OooOOOo(@InterfaceC1993ka String str, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return OooOOOO(str, 0, str.length(), c4454ooO0Oo00);
    }

    public static /* synthetic */ int OooOOo(String str, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOOOo(str, c4454ooO0Oo00);
    }

    public static /* synthetic */ int OooOOo0(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOOOO(str, i, i2, c4454ooO0Oo00);
    }

    @InterfaceC4564ooOOOooo
    public static final long OooOOoo(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00) {
        return OooOo0o(str, i, i2, c4454ooO0Oo00, 16);
    }

    public static /* synthetic */ long OooOo(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i2 = str.length();
        }
        return OooOo0o(str, i, i2, c4454ooO0Oo00, i3);
    }

    public static /* synthetic */ long OooOo0(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOOoo(str, i, i2, c4454ooO0Oo00);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC4564ooOOOooo
    public static final long OooOo00(@InterfaceC1993ka String str, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return OooOOoo(str, 0, str.length(), c4454ooO0Oo00);
    }

    public static /* synthetic */ long OooOo0O(String str, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOo00(str, c4454ooO0Oo00);
    }

    @InterfaceC4564ooOOOooo
    public static final long OooOo0o(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00, int i3) {
        AbstractC0888OooOoo.OooOOoo.OooO00o(i, i2, str.length());
        String strOooO0OO = c4454ooO0Oo00.OooO0Oo().OooO0OO();
        String strOooO0o0 = c4454ooO0Oo00.OooO0Oo().OooO0o0();
        if (strOooO0OO.length() + strOooO0o0.length() < i2 - i) {
            int iOooO0O0 = OooO0O0(str, strOooO0OO, i, i2, "prefix");
            int length = i2 - strOooO0o0.length();
            OooO0O0(str, strOooO0o0, length, i2, "suffix");
            OooO0OO(str, iOooO0O0, length, i3, false);
            long jOooO0o0 = 0;
            while (iOooO0O0 < length) {
                jOooO0o0 = (jOooO0o0 << 4) | ((long) OooO0o0(str, iOooO0O0));
                iOooO0O0++;
            }
            return jOooO0o0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Expected a hexadecimal number with prefix \"");
        sb.append(strOooO0OO);
        sb.append("\" and suffix \"");
        sb.append(strOooO0o0);
        sb.append("\", but was ");
        C4897ooooo0.OooOOO(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, i2);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        sb.append(strSubstring);
        throw new NumberFormatException(sb.toString());
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC4564ooOOOooo
    public static final short OooOoO(@InterfaceC1993ka String str, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return OooOoO0(str, 0, str.length(), c4454ooO0Oo00);
    }

    @InterfaceC4564ooOOOooo
    public static final short OooOoO0(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00) {
        return (short) OooOo0o(str, i, i2, c4454ooO0Oo00, 4);
    }

    public static /* synthetic */ short OooOoOO(String str, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOoO0(str, i, i2, c4454ooO0Oo00);
    }

    public static final int OooOoo(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        long jOooO00o;
        if (i <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        long j = ((long) i6) + 2 + ((long) i7);
        long jOooO00o2 = OooO00o(j, i3, i5);
        if (i2 <= i3) {
            jOooO00o = OooO00o(j, i2, i5);
        } else {
            jOooO00o = OooO00o(jOooO00o2, i2 / i3, i4);
            int i8 = i2 % i3;
            if (i8 != 0) {
                jOooO00o = jOooO00o + ((long) i4) + OooO00o(j, i8, i5);
            }
        }
        long j2 = i;
        long jOoooO00 = OoooO00(j2, jOooO00o, 1);
        long j3 = j2 - ((jOooO00o + 1) * jOoooO00);
        long jOoooO01 = OoooO00(j3, jOooO00o2, i4);
        long j4 = j3 - ((jOooO00o2 + ((long) i4)) * jOoooO01);
        long jOoooO02 = OoooO00(j4, j, i5);
        return (int) ((jOoooO00 * ((long) i2)) + (jOoooO01 * ((long) i3)) + jOoooO02 + ((long) (j4 - ((j + ((long) i5)) * jOoooO02) > 0 ? 1 : 0)));
    }

    public static /* synthetic */ short OooOoo0(String str, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOoO(str, c4454ooO0Oo00);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC4564ooOOOooo
    public static final String OooOooO(byte b, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return Oooo(b, c4454ooO0Oo00, 8);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC4564ooOOOooo
    public static final String OooOooo(int i, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return Oooo(i, c4454ooO0Oo00, 32);
    }

    @InterfaceC4564ooOOOooo
    public static final String Oooo(long j, C4454ooO0Oo00 c4454ooO0Oo00, int i) {
        if ((i & 3) != 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String str = c4454ooO0Oo00.OooO0o0() ? OooO0O0 : OooO00o;
        String strOooO0OO = c4454ooO0Oo00.OooO0Oo().OooO0OO();
        String strOooO0o0 = c4454ooO0Oo00.OooO0Oo().OooO0o0();
        int length = strOooO0OO.length() + (i >> 2) + strOooO0o0.length();
        boolean zOooO0Oo = c4454ooO0Oo00.OooO0Oo().OooO0Oo();
        StringBuilder sb = new StringBuilder(length);
        sb.append(strOooO0OO);
        while (i > 0) {
            i -= 4;
            int i2 = (int) ((j >> i) & 15);
            zOooO0Oo = zOooO0Oo && i2 == 0 && i > 0;
            if (!zOooO0Oo) {
                sb.append(str.charAt(i2));
            }
        }
        sb.append(strOooO0o0);
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC4564ooOOOooo
    public static final String Oooo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return Oooo00o(bArr, 0, bArr.length, c4454ooO0Oo00);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC4564ooOOOooo
    public static final String Oooo000(long j, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return Oooo(j, c4454ooO0Oo00, 64);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC4564ooOOOooo
    public static final String Oooo00O(short s, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        return Oooo(s, c4454ooO0Oo00, 16);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083 A[SYNTHETIC] */
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC4564ooOOOooo
    public static final String Oooo00o(@InterfaceC1993ka byte[] bArr, int i, int i2, @InterfaceC1993ka C4454ooO0Oo00 c4454ooO0Oo00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c4454ooO0Oo00, "format");
        AbstractC0888OooOoo.OooOOoo.OooO00o(i, i2, bArr.length);
        if (i == i2) {
            return "";
        }
        String str = c4454ooO0Oo00.OooO0o0() ? OooO0O0 : OooO00o;
        C4454ooO0Oo00.OooO0O0 oooO0O0OooO0OO = c4454ooO0Oo00.OooO0OO();
        int iOooO0oO = oooO0O0OooO0OO.OooO0oO();
        int iOooO0o = oooO0O0OooO0OO.OooO0o();
        String strOooO0OO = oooO0O0OooO0OO.OooO0OO();
        String strOooO0o0 = oooO0O0OooO0OO.OooO0o0();
        String strOooO0Oo = oooO0O0OooO0OO.OooO0Oo();
        String strOooO0oo = oooO0O0OooO0OO.OooO0oo();
        int iOooO0o2 = OooO0o(i2 - i, iOooO0oO, iOooO0o, strOooO0oo.length(), strOooO0Oo.length(), strOooO0OO.length(), strOooO0o0.length());
        StringBuilder sb = new StringBuilder(iOooO0o2);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < i2; i5++) {
            byte b = bArr[i5];
            int i6 = b & 255;
            if (i3 == iOooO0oO) {
                sb.append('\n');
                i3 = 0;
            } else {
                if (i4 == iOooO0o) {
                    sb.append(strOooO0oo);
                }
                if (i4 != 0) {
                    sb.append(strOooO0Oo);
                }
                sb.append(strOooO0OO);
                sb.append(str.charAt(i6 >> 4));
                sb.append(str.charAt(b & 15));
                sb.append(strOooO0o0);
                i4++;
                i3++;
            }
            i4 = 0;
            if (i4 != 0) {
                sb.append(strOooO0Oo);
            }
            sb.append(strOooO0OO);
            sb.append(str.charAt(i6 >> 4));
            sb.append(str.charAt(b & 15));
            sb.append(strOooO0o0);
            i4++;
            i3++;
        }
        if (iOooO0o2 != sb.length()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String Oooo0O0(byte b, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOooO(b, c4454ooO0Oo00);
    }

    public static /* synthetic */ String Oooo0OO(int i, C4454ooO0Oo00 c4454ooO0Oo00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return OooOooo(i, c4454ooO0Oo00);
    }

    public static /* synthetic */ String Oooo0o(short s, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return Oooo00O(s, c4454ooO0Oo00);
    }

    public static /* synthetic */ String Oooo0o0(long j, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return Oooo000(j, c4454ooO0Oo00);
    }

    public static /* synthetic */ String Oooo0oO(byte[] bArr, int i, int i2, C4454ooO0Oo00 c4454ooO0Oo00, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 4) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return Oooo00o(bArr, i, i2, c4454ooO0Oo00);
    }

    public static /* synthetic */ String Oooo0oo(byte[] bArr, C4454ooO0Oo00 c4454ooO0Oo00, int i, Object obj) {
        if ((i & 1) != 0) {
            c4454ooO0Oo00 = C4454ooO0Oo00.OooO0Oo.OooO00o();
        }
        return Oooo0(bArr, c4454ooO0Oo00);
    }

    public static final long OoooO00(long j, long j2, int i) {
        if (j <= 0 || j2 <= 0) {
            return 0L;
        }
        long j3 = i;
        return (j + j3) / (j2 + j3);
    }
}
