package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class WC {
    @InterfaceC4004oOooooOO
    public static final void OooO(@InterfaceC1993ka long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "array");
        OooO0o0(jArr, i, i2 - 1);
    }

    @InterfaceC4004oOooooOO
    public static final int OooO00o(long[] jArr, int i, int i2) {
        long jOooOO0o = C5457xD.OooOO0o(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compare(C5457xD.OooOO0o(jArr, i) ^ Long.MIN_VALUE, jOooOO0o ^ Long.MIN_VALUE) < 0) {
                i++;
            }
            while (Long.compare(C5457xD.OooOO0o(jArr, i2) ^ Long.MIN_VALUE, jOooOO0o ^ Long.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jOooOO0o2 = C5457xD.OooOO0o(jArr, i);
                C5457xD.OooOOoo(jArr, i, C5457xD.OooOO0o(jArr, i2));
                C5457xD.OooOOoo(jArr, i2, jOooOO0o2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @InterfaceC4004oOooooOO
    public static final int OooO0O0(byte[] bArr, int i, int i2) {
        int i3;
        byte bOooOO0o = C1667gD.OooOO0o(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bOooOO0o & 255;
                if (C4897ooooo0.OooOo00(C1667gD.OooOO0o(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (C4897ooooo0.OooOo00(C1667gD.OooOO0o(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bOooOO0o2 = C1667gD.OooOO0o(bArr, i);
                C1667gD.OooOOoo(bArr, i, C1667gD.OooOO0o(bArr, i2));
                C1667gD.OooOOoo(bArr, i2, bOooOO0o2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @InterfaceC4004oOooooOO
    public static final int OooO0OO(short[] sArr, int i, int i2) {
        int i3;
        short sOooOO0o = ND.OooOO0o(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iOooOO0o = ND.OooOO0o(sArr, i) & MD.OooOo0O;
                i3 = sOooOO0o & MD.OooOo0O;
                if (C4897ooooo0.OooOo00(iOooOO0o, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (C4897ooooo0.OooOo00(ND.OooOO0o(sArr, i2) & MD.OooOo0O, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sOooOO0o2 = ND.OooOO0o(sArr, i);
                ND.OooOOoo(sArr, i, ND.OooOO0o(sArr, i2));
                ND.OooOOoo(sArr, i2, sOooOO0o2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @InterfaceC4004oOooooOO
    public static final int OooO0Oo(int[] iArr, int i, int i2) {
        int iOooOO0o = C5008qD.OooOO0o(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compare(C5008qD.OooOO0o(iArr, i) ^ Integer.MIN_VALUE, iOooOO0o ^ Integer.MIN_VALUE) < 0) {
                i++;
            }
            while (Integer.compare(C5008qD.OooOO0o(iArr, i2) ^ Integer.MIN_VALUE, iOooOO0o ^ Integer.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iOooOO0o2 = C5008qD.OooOO0o(iArr, i);
                C5008qD.OooOOoo(iArr, i, C5008qD.OooOO0o(iArr, i2));
                C5008qD.OooOOoo(iArr, i2, iOooOO0o2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @InterfaceC4004oOooooOO
    public static final void OooO0o(byte[] bArr, int i, int i2) {
        int iOooO0O0 = OooO0O0(bArr, i, i2);
        int i3 = iOooO0O0 - 1;
        if (i < i3) {
            OooO0o(bArr, i, i3);
        }
        if (iOooO0O0 < i2) {
            OooO0o(bArr, iOooO0O0, i2);
        }
    }

    @InterfaceC4004oOooooOO
    public static final void OooO0o0(long[] jArr, int i, int i2) {
        int iOooO00o = OooO00o(jArr, i, i2);
        int i3 = iOooO00o - 1;
        if (i < i3) {
            OooO0o0(jArr, i, i3);
        }
        if (iOooO00o < i2) {
            OooO0o0(jArr, iOooO00o, i2);
        }
    }

    @InterfaceC4004oOooooOO
    public static final void OooO0oO(short[] sArr, int i, int i2) {
        int iOooO0OO = OooO0OO(sArr, i, i2);
        int i3 = iOooO0OO - 1;
        if (i < i3) {
            OooO0oO(sArr, i, i3);
        }
        if (iOooO0OO < i2) {
            OooO0oO(sArr, iOooO0OO, i2);
        }
    }

    @InterfaceC4004oOooooOO
    public static final void OooO0oo(int[] iArr, int i, int i2) {
        int iOooO0Oo = OooO0Oo(iArr, i, i2);
        int i3 = iOooO0Oo - 1;
        if (i < i3) {
            OooO0oo(iArr, i, i3);
        }
        if (iOooO0Oo < i2) {
            OooO0oo(iArr, iOooO0Oo, i2);
        }
    }

    @InterfaceC4004oOooooOO
    public static final void OooOO0(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "array");
        OooO0o(bArr, i, i2 - 1);
    }

    @InterfaceC4004oOooooOO
    public static final void OooOO0O(@InterfaceC1993ka short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "array");
        OooO0oO(sArr, i, i2 - 1);
    }

    @InterfaceC4004oOooooOO
    public static final void OooOO0o(@InterfaceC1993ka int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "array");
        OooO0oo(iArr, i, i2 - 1);
    }
}
