package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.wk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/RandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
public final class C5427wk {
    @InterfaceC5048qt(version = "1.3")
    public static final long OooO(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, @InterfaceC1993ka OOOOO0O ooooo0o) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "<this>");
        C4897ooooo0.OooOOOo(ooooo0o, "range");
        if (ooooo0o.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + ooooo0o);
        }
        long jOooO = ooooo0o.OooO();
        long jOooO0oo = ooooo0o.OooO0oo();
        if (jOooO < Long.MAX_VALUE) {
            return abstractC5369vk.OooOOo0(jOooO0oo, ooooo0o.OooO() + 1);
        }
        return jOooO0oo > Long.MIN_VALUE ? abstractC5369vk.OooOOo0(ooooo0o.OooO0oo() - 1, ooooo0o.OooO()) + 1 : abstractC5369vk.OooOOOO();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final AbstractC5369vk OooO00o(int i) {
        return new FK(i, i >> 31);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final AbstractC5369vk OooO0O0(long j) {
        return new FK((int) j, (int) (j >> 32));
    }

    @InterfaceC1993ka
    public static final String OooO0OO(@InterfaceC1993ka Object obj, @InterfaceC1993ka Object obj2) {
        C4897ooooo0.OooOOOo(obj, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        C4897ooooo0.OooOOOo(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void OooO0Oo(double d, double d2) {
        if (d2 <= d) {
            throw new IllegalArgumentException(OooO0OO(Double.valueOf(d), Double.valueOf(d2)).toString());
        }
    }

    public static final void OooO0o(long j, long j2) {
        if (j2 <= j) {
            throw new IllegalArgumentException(OooO0OO(Long.valueOf(j), Long.valueOf(j2)).toString());
        }
    }

    public static final void OooO0o0(int i, int i2) {
        if (i2 <= i) {
            throw new IllegalArgumentException(OooO0OO(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    public static final int OooO0oO(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final int OooO0oo(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        if (!c4661ooOoOoo.isEmpty()) {
            if (c4661ooOoOoo.OooO() < Integer.MAX_VALUE) {
                return abstractC5369vk.OooOOO(c4661ooOoOoo.OooO0oo(), c4661ooOoOoo.OooO() + 1);
            }
            return c4661ooOoOoo.OooO0oo() > Integer.MIN_VALUE ? abstractC5369vk.OooOOO(c4661ooOoOoo.OooO0oo() - 1, c4661ooOoOoo.OooO()) + 1 : abstractC5369vk.OooOO0o();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + c4661ooOoOoo);
    }

    public static final int OooOO0(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }
}
