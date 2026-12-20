package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.vE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "UnsignedKt")
public final class C5340vE {
    @InterfaceC5299ui
    public static final long OooO(long j, long j2) {
        long j3;
        if (j2 < 0) {
            return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0 ? j : C5399wD.OooOO0o(j - j2);
        }
        if (j >= 0) {
            j3 = j % j2;
        } else {
            long j4 = j - ((((j >>> 1) / j2) << 1) * j2);
            if (Long.compare(C5399wD.OooOO0o(j4) ^ Long.MIN_VALUE, C5399wD.OooOO0o(j2) ^ Long.MIN_VALUE) < 0) {
                j2 = 0;
            }
            j3 = j4 - j2;
        }
        return C5399wD.OooOO0o(j3);
    }

    @InterfaceC5299ui
    public static final int OooO00o(double d) {
        if (Double.isNaN(d) || d <= OooO0o(0)) {
            return 0;
        }
        if (d >= OooO0o(-1)) {
            return -1;
        }
        return C4948pD.OooOO0o(d <= 2.147483647E9d ? (int) d : C4948pD.OooOO0o((int) (d - ((double) Integer.MAX_VALUE))) + C4948pD.OooOO0o(Integer.MAX_VALUE));
    }

    @InterfaceC5299ui
    public static final long OooO0O0(double d) {
        if (Double.isNaN(d) || d <= OooOO0(0L)) {
            return 0L;
        }
        if (d >= OooOO0(-1L)) {
            return -1L;
        }
        return C5399wD.OooOO0o(d < 9.223372036854776E18d ? (long) d : C5399wD.OooOO0o((long) (d - 9.223372036854776E18d)) - Long.MIN_VALUE);
    }

    @InterfaceC5299ui
    public static final int OooO0OO(int i, int i2) {
        return C4897ooooo0.OooOo00(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    @InterfaceC5299ui
    public static final int OooO0Oo(int i, int i2) {
        return C4948pD.OooOO0o((int) ((((long) i) & 4294967295L) / (((long) i2) & 4294967295L)));
    }

    @InterfaceC5299ui
    public static final double OooO0o(int i) {
        return ((double) (Integer.MAX_VALUE & i)) + (((double) ((i >>> 31) << 30)) * ((double) 2));
    }

    @InterfaceC5299ui
    public static final int OooO0o0(int i, int i2) {
        return C4948pD.OooOO0o((int) ((((long) i) & 4294967295L) % (((long) i2) & 4294967295L)));
    }

    @InterfaceC5299ui
    public static final int OooO0oO(long j, long j2) {
        return C4897ooooo0.OooOo0(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    @InterfaceC5299ui
    public static final long OooO0oo(long j, long j2) {
        if (j2 < 0) {
            return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0 ? C5399wD.OooOO0o(0L) : C5399wD.OooOO0o(1L);
        }
        if (j >= 0) {
            return C5399wD.OooOO0o(j / j2);
        }
        long j3 = ((j >>> 1) / j2) << 1;
        return C5399wD.OooOO0o(j3 + ((long) (Long.compare(C5399wD.OooOO0o(j - (j3 * j2)) ^ Long.MIN_VALUE, C5399wD.OooOO0o(j2) ^ Long.MIN_VALUE) < 0 ? 0 : 1)));
    }

    @InterfaceC5299ui
    public static final double OooOO0(long j) {
        return ((j >>> 11) * ((double) 2048)) + (j & 2047);
    }

    @InterfaceC1993ka
    public static final String OooOO0O(long j) {
        return OooOO0o(j, 10);
    }

    @InterfaceC1993ka
    public static final String OooOO0o(long j, int i) {
        if (j >= 0) {
            String string = Long.toString(j, C3018o0oOoo0O.OooO00o(i));
            C4897ooooo0.OooOOOO(string, "toString(...)");
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, C3018o0oOoo0O.OooO00o(i));
        C4897ooooo0.OooOOOO(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j4, C3018o0oOoo0O.OooO00o(i));
        C4897ooooo0.OooOOOO(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }
}
