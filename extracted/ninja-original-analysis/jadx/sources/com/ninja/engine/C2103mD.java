package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.mD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2103mD {
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final byte OooO(byte b, byte b2, byte b3) {
        return OooO0OO(b, OooO0OO(b2, b3));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final short OooO00o(short s, short s2) {
        return C4897ooooo0.OooOo00(s & MD.OooOo0O, 65535 & s2) >= 0 ? s : s2;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static int OooO0O0(int i, int i2) {
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) >= 0 ? i : i2;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final byte OooO0OO(byte b, byte b2) {
        return C4897ooooo0.OooOo00(b & 255, b2 & 255) >= 0 ? b : b2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final int OooO0Oo(int i, @InterfaceC1993ka int... iArr) {
        C4897ooooo0.OooOOOo(iArr, "other");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i2 = 0; i2 < iOooOOO; i2++) {
            i = OooO0O0(i, C5008qD.OooOO0o(iArr, i2));
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final short OooO0o(short s, short s2, short s3) {
        return OooO00o(s, OooO00o(s2, s3));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final long OooO0o0(long j, @InterfaceC1993ka long... jArr) {
        C4897ooooo0.OooOOOo(jArr, "other");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            j = OooOO0(j, C5457xD.OooOO0o(jArr, i));
        }
        return j;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int OooO0oO(int i, int i2, int i3) {
        return OooO0O0(i, OooO0O0(i2, i3));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final byte OooO0oo(byte b, @InterfaceC1993ka byte... bArr) {
        C4897ooooo0.OooOOOo(bArr, "other");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            b = OooO0OO(b, C1667gD.OooOO0o(bArr, i));
        }
        return b;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static long OooOO0(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) >= 0 ? j : j2;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long OooOO0O(long j, long j2, long j3) {
        return OooOO0(j, OooOO0(j2, j3));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final short OooOO0o(short s, @InterfaceC1993ka short... sArr) {
        C4897ooooo0.OooOOOo(sArr, "other");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            s = OooO00o(s, ND.OooOO0o(sArr, i));
        }
        return s;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static int OooOOO(int i, int i2) {
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) <= 0 ? i : i2;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final short OooOOO0(short s, short s2) {
        return C4897ooooo0.OooOo00(s & MD.OooOo0O, 65535 & s2) <= 0 ? s : s2;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final byte OooOOOO(byte b, byte b2) {
        return C4897ooooo0.OooOo00(b & 255, b2 & 255) <= 0 ? b : b2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final int OooOOOo(int i, @InterfaceC1993ka int... iArr) {
        C4897ooooo0.OooOOOo(iArr, "other");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i2 = 0; i2 < iOooOOO; i2++) {
            i = OooOOO(i, C5008qD.OooOO0o(iArr, i2));
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final short OooOOo(short s, short s2, short s3) {
        return OooOOO0(s, OooOOO0(s2, s3));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final long OooOOo0(long j, @InterfaceC1993ka long... jArr) {
        C4897ooooo0.OooOOOo(jArr, "other");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            j = OooOo0O(j, C5457xD.OooOO0o(jArr, i));
        }
        return j;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int OooOOoo(int i, int i2, int i3) {
        return OooOOO(i, OooOOO(i2, i3));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final short OooOo(short s, @InterfaceC1993ka short... sArr) {
        C4897ooooo0.OooOOOo(sArr, "other");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            s = OooOOO0(s, ND.OooOO0o(sArr, i));
        }
        return s;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final byte OooOo0(byte b, byte b2, byte b3) {
        return OooOOOO(b, OooOOOO(b2, b3));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final byte OooOo00(byte b, @InterfaceC1993ka byte... bArr) {
        C4897ooooo0.OooOOOo(bArr, "other");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            b = OooOOOO(b, C1667gD.OooOO0o(bArr, i));
        }
        return b;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static long OooOo0O(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) <= 0 ? j : j2;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long OooOo0o(long j, long j2, long j3) {
        return OooOo0O(j, OooOo0O(j2, j3));
    }
}
