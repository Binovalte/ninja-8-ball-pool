package com.ninja.engine;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.o0O0ooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.8")
@InterfaceC4543ooOOO0oo
public class C2680o0O0ooO0 {
    public static final int OooO = 76;
    public static final int OooO0Oo = 8;
    public static final int OooO0o = 3;
    public static final int OooO0o0 = 6;
    public static final int OooO0oO = 4;
    public static final byte OooO0oo = 61;
    public static final int OooOO0 = 19;
    public final boolean OooO00o;
    public final boolean OooO0O0;

    @InterfaceC1993ka
    public static final OooO00o OooO0OO = new OooO00o(null);

    @InterfaceC1993ka
    public static final byte[] OooOO0O = {Xv.OooOo, 10};

    @InterfaceC1993ka
    public static final C2680o0O0ooO0 OooOO0o = new C2680o0O0ooO0(true, false);

    @InterfaceC1993ka
    public static final C2680o0O0ooO0 OooOOO0 = new C2680o0O0ooO0(false, true);

    /* JADX INFO: renamed from: com.ninja.engine.o0O0ooO0$OooO00o */
    public static final class OooO00o extends C2680o0O0ooO0 {
        /* JADX WARN: Illegal instructions before constructor call */
        public OooO00o() {
            boolean z = false;
            super(z, z, null);
        }

        @InterfaceC1993ka
        public final C2680o0O0ooO0 Oooo0() {
            return C2680o0O0ooO0.OooOO0o;
        }

        @InterfaceC1993ka
        public final C2680o0O0ooO0 Oooo00O() {
            return C2680o0O0ooO0.OooOOO0;
        }

        @InterfaceC1993ka
        public final byte[] Oooo00o() {
            return C2680o0O0ooO0.OooOO0O;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C2680o0O0ooO0(boolean z, boolean z2) {
        this.OooO00o = z;
        this.OooO0O0 = z2;
        if (z && z2) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public static /* synthetic */ byte[] OooOO0(C2680o0O0ooO0 c2680o0O0ooO0, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return c2680o0O0ooO0.OooO0oo(charSequence, i, i2);
    }

    public static /* synthetic */ byte[] OooOO0O(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return c2680o0O0ooO0.OooO(bArr, i, i2);
    }

    public static /* synthetic */ int OooOOOO(C2680o0O0ooO0 c2680o0O0ooO0, CharSequence charSequence, byte[] bArr, int i, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        int i5 = (i4 & 4) != 0 ? 0 : i;
        int i6 = (i4 & 8) != 0 ? 0 : i2;
        if ((i4 & 16) != 0) {
            i3 = charSequence.length();
        }
        return c2680o0O0ooO0.OooOOO0(charSequence, bArr, i5, i6, i3);
    }

    public static /* synthetic */ int OooOOOo(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        int i5 = (i4 & 4) != 0 ? 0 : i;
        int i6 = (i4 & 8) != 0 ? 0 : i2;
        if ((i4 & 16) != 0) {
            i3 = bArr.length;
        }
        return c2680o0O0ooO0.OooOOO(bArr, bArr2, i5, i6, i3);
    }

    public static /* synthetic */ String OooOOoo(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encode");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return c2680o0O0ooO0.OooOOo(bArr, i, i2);
    }

    public static /* synthetic */ int OooOo0(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeIntoByteArray");
        }
        int i5 = (i4 & 4) != 0 ? 0 : i;
        int i6 = (i4 & 8) != 0 ? 0 : i2;
        if ((i4 & 16) != 0) {
            i3 = bArr.length;
        }
        return c2680o0O0ooO0.OooOo00(bArr, bArr2, i5, i6, i3);
    }

    public static /* synthetic */ Appendable OooOoO0(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, Appendable appendable, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeToAppendable");
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = bArr.length;
        }
        return c2680o0O0ooO0.OooOo(bArr, appendable, i, i2);
    }

    public static /* synthetic */ byte[] OooOoOO(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeToByteArray");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return c2680o0O0ooO0.OooOoO(bArr, i, i2);
    }

    @InterfaceC1993ka
    public final byte[] OooO(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        OooO0oO(bArr.length, i, i2);
        int iOooOOo0 = OooOOo0(bArr, i, i2);
        byte[] bArr2 = new byte[iOooOOo0];
        if (OooOO0o(bArr, bArr2, 0, i, i2) == iOooOOo0) {
            return bArr2;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @InterfaceC1993ka
    public final String OooO0Oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b : bArr) {
            sb.append((char) b);
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public final void OooO0o(int i, int i2, int i3) {
        if (i2 < 0 || i2 > i) {
            throw new IndexOutOfBoundsException("destination offset: " + i2 + ", destination size: " + i);
        }
        int i4 = i2 + i3;
        if (i4 < 0 || i4 > i) {
            throw new IndexOutOfBoundsException("The destination array does not have enough capacity, destination offset: " + i2 + ", destination size: " + i + ", capacity needed: " + i3);
        }
    }

    @InterfaceC1993ka
    public final byte[] OooO0o0(@InterfaceC1993ka CharSequence charSequence, int i, int i2) {
        C4897ooooo0.OooOOOo(charSequence, ExecutorServiceC4317oo0o0OOO.OooOo00);
        OooO0oO(charSequence.length(), i, i2);
        byte[] bArr = new byte[i2 - i];
        int i3 = 0;
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt <= 255) {
                bArr[i3] = (byte) cCharAt;
                i3++;
            } else {
                bArr[i3] = 63;
                i3++;
            }
            i++;
        }
        return bArr;
    }

    public final void OooO0oO(int i, int i2, int i3) {
        AbstractC0888OooOoo.OooOOoo.OooO00o(i2, i3, i);
    }

    @InterfaceC1993ka
    public final byte[] OooO0oo(@InterfaceC1993ka CharSequence charSequence, int i, int i2) {
        byte[] bArrOooO0o0;
        C4897ooooo0.OooOOOo(charSequence, ExecutorServiceC4317oo0o0OOO.OooOo00);
        if (charSequence instanceof String) {
            OooO0oO(charSequence.length(), i, i2);
            String strSubstring = ((String) charSequence).substring(i, i2);
            C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
            Charset charset = C3019o0oOooO.OooO0oO;
            C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrOooO0o0 = strSubstring.getBytes(charset);
            C4897ooooo0.OooOOOO(bArrOooO0o0, "getBytes(...)");
        } else {
            bArrOooO0o0 = OooO0o0(charSequence, i, i2);
        }
        return OooOO0O(this, bArrOooO0o0, 0, 0, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x007b  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0082 A[SYNTHETIC] */
    public final int OooOO0o(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[] iArr = this.OooO00o ? C2682o0O0ooo.OooO0Oo : C2682o0O0ooo.OooO0O0;
        int i7 = -8;
        int i8 = i;
        int iOooOoo = i2;
        int i9 = 0;
        int i10 = -8;
        while (iOooOoo < i3) {
            if (i10 != i7 || iOooOoo + 3 >= i3) {
                i4 = bArr[iOooOoo] & 255;
                i5 = iArr[i4];
                if (i5 < 0) {
                    iOooOoo++;
                    i9 = (i9 << 6) | i5;
                    i6 = i10 + 6;
                    if (i6 >= 0) {
                        bArr2[i8] = (byte) (i9 >>> i6);
                        i9 &= (1 << i6) - 1;
                        i10 -= 2;
                        i8++;
                    } else {
                        i10 = i6;
                    }
                } else {
                    if (i5 == -2) {
                        iOooOoo = OooOoo(bArr, iOooOoo, i3, i10);
                        break;
                    }
                    if (this.OooO0O0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid symbol '");
                        sb.append((char) i4);
                        sb.append("'(");
                        String string = Integer.toString(i4, C3018o0oOoo0O.OooO00o(8));
                        C4897ooooo0.OooOOOO(string, "toString(...)");
                        sb.append(string);
                        sb.append(") at index ");
                        sb.append(iOooOoo);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    iOooOoo++;
                }
            } else {
                int i11 = iOooOoo + 4;
                int i12 = (iArr[bArr[iOooOoo] & 255] << 18) | (iArr[bArr[iOooOoo + 1] & 255] << 12) | (iArr[bArr[iOooOoo + 2] & 255] << 6) | iArr[bArr[iOooOoo + 3] & 255];
                if (i12 >= 0) {
                    bArr2[i8] = (byte) (i12 >> 16);
                    int i13 = i8 + 2;
                    bArr2[i8 + 1] = (byte) (i12 >> 8);
                    i8 += 3;
                    bArr2[i13] = (byte) i12;
                    iOooOoo = i11;
                } else {
                    i4 = bArr[iOooOoo] & 255;
                    i5 = iArr[i4];
                    if (i5 < 0) {
                        iOooOoo++;
                        i9 = (i9 << 6) | i5;
                        i6 = i10 + 6;
                        if (i6 >= 0) {
                            bArr2[i8] = (byte) (i9 >>> i6);
                            i9 &= (1 << i6) - 1;
                            i10 -= 2;
                            i8++;
                        } else {
                            i10 = i6;
                        }
                    } else {
                        if (i5 == -2) {
                            iOooOoo = OooOoo(bArr, iOooOoo, i3, i10);
                            break;
                        }
                        if (this.OooO0O0) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Invalid symbol '");
                            sb2.append((char) i4);
                            sb2.append("'(");
                            String string2 = Integer.toString(i4, C3018o0oOoo0O.OooO00o(8));
                            C4897ooooo0.OooOOOO(string2, "toString(...)");
                            sb2.append(string2);
                            sb2.append(") at index ");
                            sb2.append(iOooOoo);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        iOooOoo++;
                    }
                }
            }
            i7 = -8;
        }
        if (i10 == -2) {
            throw new IllegalArgumentException("The last unit of input does not have enough bits");
        }
        int iOooo000 = Oooo000(bArr, iOooOoo, i3);
        if (iOooo000 >= i3) {
            return i8 - i;
        }
        int i14 = bArr[iOooo000] & 255;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Symbol '");
        sb3.append((char) i14);
        sb3.append("'(");
        String string3 = Integer.toString(i14, C3018o0oOoo0O.OooO00o(8));
        C4897ooooo0.OooOOOO(string3, "toString(...)");
        sb3.append(string3);
        sb3.append(") at index ");
        sb3.append(iOooo000 - 1);
        sb3.append(" is prohibited after the pad character");
        throw new IllegalArgumentException(sb3.toString());
    }

    public final int OooOOO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka byte[] bArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(bArr2, "destination");
        OooO0oO(bArr.length, i2, i3);
        OooO0o(bArr2.length, i, OooOOo0(bArr, i2, i3));
        return OooOO0o(bArr, bArr2, i, i2, i3);
    }

    public final int OooOOO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka byte[] bArr, int i, int i2, int i3) {
        byte[] bArrOooO0o0;
        C4897ooooo0.OooOOOo(charSequence, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(bArr, "destination");
        if (charSequence instanceof String) {
            OooO0oO(charSequence.length(), i2, i3);
            String strSubstring = ((String) charSequence).substring(i2, i3);
            C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
            Charset charset = C3019o0oOooO.OooO0oO;
            C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrOooO0o0 = strSubstring.getBytes(charset);
            C4897ooooo0.OooOOOO(bArrOooO0o0, "getBytes(...)");
        } else {
            bArrOooO0o0 = OooO0o0(charSequence, i2, i3);
        }
        return OooOOOo(this, bArrOooO0o0, bArr, i, 0, 0, 24, null);
    }

    @InterfaceC1993ka
    public final String OooOOo(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        return new String(OooOoo0(bArr, i, i2), C3019o0oOooO.OooO0oO);
    }

    public final int OooOOo0(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        if (i3 == 0) {
            return 0;
        }
        if (i3 == 1) {
            throw new IllegalArgumentException("Input should have at list 2 symbols for Base64 decoding, startIndex: " + i + ", endIndex: " + i2);
        }
        if (this.OooO0O0) {
            while (i < i2) {
                int i4 = C2682o0O0ooo.OooO0O0[bArr[i] & 255];
                if (i4 < 0) {
                    if (i4 == -2) {
                        i3 -= i2 - i;
                        break;
                    }
                    i3--;
                }
                i++;
            }
        } else if (bArr[i2 - 1] == 61) {
            i3 = bArr[i2 + (-2)] == 61 ? i3 - 2 : i3 - 1;
        }
        return (int) ((((long) i3) * ((long) 6)) / ((long) 8));
    }

    @InterfaceC1993ka
    public final <A extends Appendable> A OooOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka A a, int i, int i2) throws IOException {
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(a, "destination");
        a.append(new String(OooOoo0(bArr, i, i2), C3019o0oOooO.OooO0oO));
        return a;
    }

    public final int OooOo00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka byte[] bArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(bArr2, "destination");
        return OooOo0O(bArr, bArr2, i, i2, i3);
    }

    public final int OooOo0O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka byte[] bArr2, int i, int i2, int i3) {
        int i4 = i2;
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(bArr2, "destination");
        OooO0oO(bArr.length, i4, i3);
        OooO0o(bArr2.length, i, OooOo0o(i3 - i4));
        byte[] bArr3 = this.OooO00o ? C2682o0O0ooo.OooO0OO : C2682o0O0ooo.OooO00o;
        int i5 = this.OooO0O0 ? 19 : Integer.MAX_VALUE;
        int i6 = i;
        while (i4 + 2 < i3) {
            int iMin = Math.min((i3 - i4) / 3, i5);
            for (int i7 = 0; i7 < iMin; i7++) {
                int i8 = bArr[i4] & 255;
                int i9 = i4 + 2;
                int i10 = bArr[i4 + 1] & 255;
                i4 += 3;
                int i11 = (i10 << 8) | (i8 << 16) | (bArr[i9] & 255);
                bArr2[i6] = bArr3[i11 >>> 18];
                bArr2[i6 + 1] = bArr3[(i11 >>> 12) & 63];
                int i12 = i6 + 3;
                bArr2[i6 + 2] = bArr3[(i11 >>> 6) & 63];
                i6 += 4;
                bArr2[i12] = bArr3[i11 & 63];
            }
            if (iMin == i5 && i4 != i3) {
                int i13 = i6 + 1;
                byte[] bArr4 = OooOO0O;
                bArr2[i6] = bArr4[0];
                i6 += 2;
                bArr2[i13] = bArr4[1];
            }
        }
        int i14 = i3 - i4;
        if (i14 == 1) {
            int i15 = (bArr[i4] & 255) << 4;
            bArr2[i6] = bArr3[i15 >>> 6];
            bArr2[i6 + 1] = bArr3[i15 & 63];
            int i16 = i6 + 3;
            bArr2[i6 + 2] = OooO0oo;
            i6 += 4;
            bArr2[i16] = OooO0oo;
            i4++;
        } else if (i14 == 2) {
            int i17 = i4 + 1;
            int i18 = bArr[i4] & 255;
            i4 += 2;
            int i19 = ((bArr[i17] & 255) << 2) | (i18 << 10);
            bArr2[i6] = bArr3[i19 >>> 12];
            bArr2[i6 + 1] = bArr3[(i19 >>> 6) & 63];
            int i20 = i6 + 3;
            bArr2[i6 + 2] = bArr3[i19 & 63];
            i6 += 4;
            bArr2[i20] = OooO0oo;
        }
        if (i4 == i3) {
            return i6 - i;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final int OooOo0o(int i) {
        int i2 = (i + 2) / 3;
        int i3 = (i2 * 4) + ((this.OooO0O0 ? (i2 - 1) / 19 : 0) * 2);
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException("Input is too big");
    }

    @InterfaceC1993ka
    public final byte[] OooOoO(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        return OooOoo0(bArr, i, i2);
    }

    public final int OooOoo(byte[] bArr, int i, int i2, int i3) {
        if (i3 == -8) {
            throw new IllegalArgumentException("Redundant pad character at index " + i);
        }
        if (i3 != -6) {
            if (i3 == -4) {
                i = Oooo000(bArr, i + 1, i2);
                if (i == i2 || bArr[i] != 61) {
                    throw new IllegalArgumentException("Missing one pad character at index " + i);
                }
            } else if (i3 != -2) {
                throw new IllegalStateException("Unreachable".toString());
            }
        }
        return i + 1;
    }

    @InterfaceC1993ka
    public final byte[] OooOoo0(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        OooO0oO(bArr.length, i, i2);
        byte[] bArr2 = new byte[OooOo0o(i2 - i)];
        OooOo0O(bArr, bArr2, 0, i, i2);
        return bArr2;
    }

    public final boolean OooOooO() {
        return this.OooO0O0;
    }

    public final boolean OooOooo() {
        return this.OooO00o;
    }

    public final int Oooo000(byte[] bArr, int i, int i2) {
        if (!this.OooO0O0) {
            return i;
        }
        while (i < i2) {
            if (C2682o0O0ooo.OooO0O0[bArr[i] & 255] != -1) {
                return i;
            }
            i++;
        }
        return i;
    }

    public /* synthetic */ C2680o0O0ooO0(boolean z, boolean z2, C3469oOO000oo c3469oOO000oo) {
        this(z, z2);
    }
}
