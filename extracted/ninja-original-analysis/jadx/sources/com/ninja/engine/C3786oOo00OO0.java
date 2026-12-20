package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOo00OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3786oOo00OO0 extends C3187oO00O0o {
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final float Oooo(float f, float f2, float f3) {
        return Math.max(f, Math.max(f2, f3));
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final byte Oooo0(byte b, byte b2) {
        return (byte) Math.max((int) b, (int) b2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final byte Oooo0O0(byte b, byte b2, byte b3) {
        return (byte) Math.max((int) b, Math.max((int) b2, (int) b3));
    }

    @InterfaceC5048qt(version = "1.4")
    public static final byte Oooo0OO(byte b, @InterfaceC1993ka byte... bArr) {
        C4897ooooo0.OooOOOo(bArr, "other");
        for (byte b2 : bArr) {
            b = (byte) Math.max((int) b, (int) b2);
        }
        return b;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final double Oooo0o(double d, double d2, double d3) {
        return Math.max(d, Math.max(d2, d3));
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final double Oooo0o0(double d, double d2) {
        return Math.max(d, d2);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final double Oooo0oO(double d, @InterfaceC1993ka double... dArr) {
        C4897ooooo0.OooOOOo(dArr, "other");
        for (double d2 : dArr) {
            d = Math.max(d, d2);
        }
        return d;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final float Oooo0oo(float f, float f2) {
        return Math.max(f, f2);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final int OoooO(int i, @InterfaceC1993ka int... iArr) {
        C4897ooooo0.OooOOOo(iArr, "other");
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final int OoooO0(int i, int i2) {
        return Math.max(i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final float OoooO00(float f, @InterfaceC1993ka float... fArr) {
        C4897ooooo0.OooOOOo(fArr, "other");
        for (float f2 : fArr) {
            f = Math.max(f, f2);
        }
        return f;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final int OoooO0O(int i, int i2, int i3) {
        return Math.max(i, Math.max(i2, i3));
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final long OoooOO0(long j, long j2) {
        return Math.max(j, j2);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final long OoooOOO(long j, @InterfaceC1993ka long... jArr) {
        C4897ooooo0.OooOOOo(jArr, "other");
        for (long j2 : jArr) {
            j = Math.max(j, j2);
        }
        return j;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static <T extends Comparable<? super T>> T OoooOOo(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, C5236td.OooO00o);
        C4897ooooo0.OooOOOo(t2, "b");
        return t.compareTo(t2) >= 0 ? t : t2;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T OoooOo0(@InterfaceC1993ka T t, @InterfaceC1993ka T t2, @InterfaceC1993ka T t3) {
        C4897ooooo0.OooOOOo(t, C5236td.OooO00o);
        C4897ooooo0.OooOOOo(t2, "b");
        C4897ooooo0.OooOOOo(t3, "c");
        return (T) OoooOOo(t, OoooOOo(t2, t3));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T OoooOoO(@InterfaceC1993ka T t, @InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(t, C5236td.OooO00o);
        C4897ooooo0.OooOOOo(tArr, "other");
        for (T t2 : tArr) {
            t = (T) OoooOOo(t, t2);
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final short OoooOoo(short s, short s2) {
        return (short) Math.max((int) s, (int) s2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final short Ooooo00(short s, short s2, short s3) {
        return (short) Math.max((int) s, Math.max((int) s2, (int) s3));
    }

    @InterfaceC5048qt(version = "1.4")
    public static final short Ooooo0o(short s, @InterfaceC1993ka short... sArr) {
        C4897ooooo0.OooOOOo(sArr, "other");
        for (short s2 : sArr) {
            s = (short) Math.max((int) s, (int) s2);
        }
        return s;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final byte OooooO0(byte b, byte b2) {
        return (byte) Math.min((int) b, (int) b2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final byte OooooOO(byte b, byte b2, byte b3) {
        return (byte) Math.min((int) b, Math.min((int) b2, (int) b3));
    }

    @InterfaceC5048qt(version = "1.4")
    public static final byte OooooOo(byte b, @InterfaceC1993ka byte... bArr) {
        C4897ooooo0.OooOOOo(bArr, "other");
        for (byte b2 : bArr) {
            b = (byte) Math.min((int) b, (int) b2);
        }
        return b;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final double Oooooo(double d, double d2, double d3) {
        return Math.min(d, Math.min(d2, d3));
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final double Oooooo0(double d, double d2) {
        return Math.min(d, d2);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final double OoooooO(double d, @InterfaceC1993ka double... dArr) {
        C4897ooooo0.OooOOOo(dArr, "other");
        for (double d2 : dArr) {
            d = Math.min(d, d2);
        }
        return d;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final float Ooooooo(float f, float f2) {
        return Math.min(f, f2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final long o000oOoO(long j, long j2, long j3) {
        return Math.max(j, Math.max(j2, j3));
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final int o00O0O(int i, int i2) {
        return Math.min(i, i2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final int o00Oo0(int i, int i2, int i3) {
        return Math.min(i, Math.min(i2, i3));
    }

    @InterfaceC5048qt(version = "1.4")
    public static final int o00Ooo(int i, @InterfaceC1993ka int... iArr) {
        C4897ooooo0.OooOOOo(iArr, "other");
        for (int i2 : iArr) {
            i = Math.min(i, i2);
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final long o00o0O(long j, long j2) {
        return Math.min(j, j2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o00oO0O(@InterfaceC1993ka T t, @InterfaceC1993ka T t2, @InterfaceC1993ka T t3) {
        C4897ooooo0.OooOOOo(t, C5236td.OooO00o);
        C4897ooooo0.OooOOOo(t2, "b");
        C4897ooooo0.OooOOOo(t3, "c");
        return (T) o00oO0o(t, o00oO0o(t2, t3));
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o00oO0o(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, C5236td.OooO00o);
        C4897ooooo0.OooOOOo(t2, "b");
        return t.compareTo(t2) <= 0 ? t : t2;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final long o00ooo(long j, long j2, long j3) {
        return Math.min(j, Math.min(j2, j3));
    }

    @InterfaceC5048qt(version = "1.4")
    public static final short o0OOO0o(short s, @InterfaceC1993ka short... sArr) {
        C4897ooooo0.OooOOOo(sArr, "other");
        for (short s2 : sArr) {
            s = (short) Math.min((int) s, (int) s2);
        }
        return s;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final float o0OoOo0(float f, float f2, float f3) {
        return Math.min(f, Math.min(f2, f3));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o0ooOO0(@InterfaceC1993ka T t, @InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(t, C5236td.OooO00o);
        C4897ooooo0.OooOOOo(tArr, "other");
        for (T t2 : tArr) {
            t = (T) o00oO0o(t, t2);
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final short o0ooOOo(short s, short s2) {
        return (short) Math.min((int) s, (int) s2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final short o0ooOoO(short s, short s2, short s3) {
        return (short) Math.min((int) s, Math.min((int) s2, (int) s3));
    }

    @InterfaceC5048qt(version = "1.4")
    public static final long oo000o(long j, @InterfaceC1993ka long... jArr) {
        C4897ooooo0.OooOOOo(jArr, "other");
        for (long j2 : jArr) {
            j = Math.min(j, j2);
        }
        return j;
    }

    @InterfaceC5048qt(version = "1.4")
    public static final float ooOO(float f, @InterfaceC1993ka float... fArr) {
        C4897ooooo0.OooOOOo(fArr, "other");
        for (float f2 : fArr) {
            f = Math.min(f, f2);
        }
        return f;
    }
}
