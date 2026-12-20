package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/Random\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
@InterfaceC5048qt(version = "1.3")
public abstract class AbstractC5369vk {

    @InterfaceC1993ka
    public static final OooO00o OooOOoo = new OooO00o(null);

    @InterfaceC1993ka
    public static final AbstractC5369vk OooOo00 = C1759hg.OooO00o.OooO0O0();

    /* JADX INFO: renamed from: com.ninja.engine.vk$OooO00o */
    public static final class OooO00o extends AbstractC5369vk implements Serializable {

        /* JADX INFO: renamed from: com.ninja.engine.vk$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0147OooO00o implements Serializable {

            @InterfaceC1993ka
            public static final C0147OooO00o OooOOoo = new C0147OooO00o();
            public static final long OooOo00 = 0;

            public final Object OooO00o() {
                return AbstractC5369vk.OooOOoo;
            }
        }

        public OooO00o() {
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public double OooO(double d) {
            return AbstractC5369vk.OooOo00.OooO(d);
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public int OooO0O0(int i) {
            return AbstractC5369vk.OooOo00.OooO0O0(i);
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public boolean OooO0OO() {
            return AbstractC5369vk.OooOo00.OooO0OO();
        }

        @Override // com.ninja.engine.AbstractC5369vk
        @InterfaceC1993ka
        public byte[] OooO0Oo(int i) {
            return AbstractC5369vk.OooOo00.OooO0Oo(i);
        }

        @Override // com.ninja.engine.AbstractC5369vk
        @InterfaceC1993ka
        public byte[] OooO0o(@InterfaceC1993ka byte[] bArr, int i, int i2) {
            C4897ooooo0.OooOOOo(bArr, "array");
            return AbstractC5369vk.OooOo00.OooO0o(bArr, i, i2);
        }

        @Override // com.ninja.engine.AbstractC5369vk
        @InterfaceC1993ka
        public byte[] OooO0o0(@InterfaceC1993ka byte[] bArr) {
            C4897ooooo0.OooOOOo(bArr, "array");
            return AbstractC5369vk.OooOo00.OooO0o0(bArr);
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public double OooO0oo() {
            return AbstractC5369vk.OooOo00.OooO0oo();
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public double OooOO0(double d, double d2) {
            return AbstractC5369vk.OooOo00.OooOO0(d, d2);
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public float OooOO0O() {
            return AbstractC5369vk.OooOo00.OooOO0O();
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public int OooOO0o() {
            return AbstractC5369vk.OooOo00.OooOO0o();
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public int OooOOO(int i, int i2) {
            return AbstractC5369vk.OooOo00.OooOOO(i, i2);
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public int OooOOO0(int i) {
            return AbstractC5369vk.OooOo00.OooOOO0(i);
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public long OooOOOO() {
            return AbstractC5369vk.OooOo00.OooOOOO();
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public long OooOOOo(long j) {
            return AbstractC5369vk.OooOo00.OooOOOo(j);
        }

        public final Object OooOOo() {
            return C0147OooO00o.OooOOoo;
        }

        @Override // com.ninja.engine.AbstractC5369vk
        public long OooOOo0(long j, long j2) {
            return AbstractC5369vk.OooOo00.OooOOo0(j, j2);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public static /* synthetic */ byte[] OooO0oO(AbstractC5369vk abstractC5369vk, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return abstractC5369vk.OooO0o(bArr, i, i2);
    }

    public double OooO(double d) {
        return OooOO0(0.0d, d);
    }

    public abstract int OooO0O0(int i);

    public boolean OooO0OO() {
        return OooO0O0(1) != 0;
    }

    @InterfaceC1993ka
    public byte[] OooO0Oo(int i) {
        return OooO0o0(new byte[i]);
    }

    @InterfaceC1993ka
    public byte[] OooO0o(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "array");
        if (!new C4661ooOoOoo(0, bArr.length).OooOOO0(i) || !new C4661ooOoOoo(0, bArr.length).OooOOO0(i2)) {
            throw new IllegalArgumentException(("fromIndex (" + i + ") or toIndex (" + i2 + ") are out of range: 0.." + bArr.length + '.').toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(("fromIndex (" + i + ") must be not greater than toIndex (" + i2 + ").").toString());
        }
        int i3 = (i2 - i) / 4;
        for (int i4 = 0; i4 < i3; i4++) {
            int iOooOO0o = OooOO0o();
            bArr[i] = (byte) iOooOO0o;
            bArr[i + 1] = (byte) (iOooOO0o >>> 8);
            bArr[i + 2] = (byte) (iOooOO0o >>> 16);
            bArr[i + 3] = (byte) (iOooOO0o >>> 24);
            i += 4;
        }
        int i5 = i2 - i;
        int iOooO0O0 = OooO0O0(i5 * 8);
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i + i6] = (byte) (iOooO0O0 >>> (i6 * 8));
        }
        return bArr;
    }

    @InterfaceC1993ka
    public byte[] OooO0o0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "array");
        return OooO0o(bArr, 0, bArr.length);
    }

    public double OooO0oo() {
        return C1901jg.OooO0Oo(OooO0O0(26), OooO0O0(27));
    }

    public double OooOO0(double d, double d2) {
        double dOooO0oo;
        C5427wk.OooO0Oo(d, d2);
        double d3 = d2 - d;
        if (!Double.isInfinite(d3) || Double.isInfinite(d) || Double.isNaN(d) || Double.isInfinite(d2) || Double.isNaN(d2)) {
            dOooO0oo = d + (OooO0oo() * d3);
        } else {
            double d4 = 2;
            double dOooO0oo2 = OooO0oo() * ((d2 / d4) - (d / d4));
            dOooO0oo = d + dOooO0oo2 + dOooO0oo2;
        }
        return dOooO0oo >= d2 ? Math.nextAfter(d2, Double.NEGATIVE_INFINITY) : dOooO0oo;
    }

    public float OooOO0O() {
        return OooO0O0(24) / 1.6777216E7f;
    }

    public int OooOO0o() {
        return OooO0O0(32);
    }

    public int OooOOO(int i, int i2) {
        int iOooOO0o;
        int i3;
        int iOooO0O0;
        C5427wk.OooO0o0(i, i2);
        int i4 = i2 - i;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iOooO0O0 = OooO0O0(C5427wk.OooO0oO(i4));
            } else {
                do {
                    iOooOO0o = OooOO0o() >>> 1;
                    i3 = iOooOO0o % i4;
                } while ((iOooOO0o - i3) + (i4 - 1) < 0);
                iOooO0O0 = i3;
            }
            return i + iOooO0O0;
        }
        while (true) {
            int iOooOO0o2 = OooOO0o();
            if (i <= iOooOO0o2 && iOooOO0o2 < i2) {
                return iOooOO0o2;
            }
        }
    }

    public int OooOOO0(int i) {
        return OooOOO(0, i);
    }

    public long OooOOOO() {
        return (((long) OooOO0o()) << 32) + ((long) OooOO0o());
    }

    public long OooOOOo(long j) {
        return OooOOo0(0L, j);
    }

    public long OooOOo0(long j, long j2) {
        long jOooOOOO;
        long j3;
        long jOooO0O0;
        int iOooOO0o;
        C5427wk.OooO0o(j, j2);
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iOooOO0o = OooO0O0(C5427wk.OooO0oO(i));
                } else if (i2 == 1) {
                    iOooOO0o = OooOO0o();
                } else {
                    jOooO0O0 = (((long) OooO0O0(C5427wk.OooO0oO(i2))) << 32) + (((long) OooOO0o()) & 4294967295L);
                }
                jOooO0O0 = ((long) iOooOO0o) & 4294967295L;
            } else {
                do {
                    jOooOOOO = OooOOOO() >>> 1;
                    j3 = jOooOOOO % j4;
                } while ((jOooOOOO - j3) + (j4 - 1) < 0);
                jOooO0O0 = j3;
            }
            return j + jOooO0O0;
        }
        while (true) {
            long jOooOOOO2 = OooOOOO();
            if (j <= jOooOOOO2 && jOooOOOO2 < j2) {
                return jOooOOOO2;
            }
        }
    }
}
