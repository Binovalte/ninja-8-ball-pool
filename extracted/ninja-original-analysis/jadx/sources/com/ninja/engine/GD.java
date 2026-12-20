package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class GD {
    public static final int OooO00o(int i, int i2, int i3) {
        int iOooO00o = C1328bD.OooO00o(i, i3);
        int iOooO00o2 = C1328bD.OooO00o(i2, i3);
        int iCompare = Integer.compare(iOooO00o ^ Integer.MIN_VALUE, iOooO00o2 ^ Integer.MIN_VALUE);
        int iOooOO0o = C4948pD.OooOO0o(iOooO00o - iOooO00o2);
        return iCompare >= 0 ? iOooOO0o : C4948pD.OooOO0o(iOooOO0o + i3);
    }

    public static final long OooO0O0(long j, long j2, long j3) {
        long jOooO00o = C1392cD.OooO00o(j, j3);
        long jOooO00o2 = C1392cD.OooO00o(j2, j3);
        int iCompare = Long.compare(jOooO00o ^ Long.MIN_VALUE, jOooO00o2 ^ Long.MIN_VALUE);
        long jOooOO0o = C5399wD.OooOO0o(jOooO00o - jOooO00o2);
        return iCompare >= 0 ? jOooOO0o : C5399wD.OooOO0o(jOooOO0o + j3);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final long OooO0OO(long j, long j2, long j3) {
        long jOooO0O0;
        if (j3 > 0) {
            if (Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) >= 0) {
                return j2;
            }
            jOooO0O0 = j2 - OooO0O0(j2, j, C5399wD.OooOO0o(j3));
        } else {
            if (j3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) <= 0) {
                return j2;
            }
            jOooO0O0 = j2 + OooO0O0(j, j2, C5399wD.OooOO0o(-j3));
        }
        return C5399wD.OooOO0o(jOooO0O0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final int OooO0Oo(int i, int i2, int i3) {
        int iOooO00o;
        if (i3 > 0) {
            if (Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) >= 0) {
                return i2;
            }
            iOooO00o = i2 - OooO00o(i2, i, C4948pD.OooOO0o(i3));
        } else {
            if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) <= 0) {
                return i2;
            }
            iOooO00o = i2 + OooO00o(i, i2, C4948pD.OooOO0o(-i3));
        }
        return C4948pD.OooOO0o(iOooO00o);
    }
}
