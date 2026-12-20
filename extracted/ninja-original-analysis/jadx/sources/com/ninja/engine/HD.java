package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nURandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URandom.kt\nkotlin/random/URandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
public final class HD {
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, int i, int i2) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "$this$nextUInt");
        OooO00o(i, i2);
        return C4948pD.OooOO0o(abstractC5369vk.OooOOO(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) ^ Integer.MIN_VALUE);
    }

    public static final void OooO00o(int i, int i2) {
        if (Integer.compare(i2 ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE) <= 0) {
            throw new IllegalArgumentException(C5427wk.OooO0OO(C4948pD.OooO0Oo(i), C4948pD.OooO0Oo(i2)).toString());
        }
    }

    public static final void OooO0O0(long j, long j2) {
        if (Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE) <= 0) {
            throw new IllegalArgumentException(C5427wk.OooO0OO(C5399wD.OooO0Oo(j), C5399wD.OooO0Oo(j2)).toString());
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] OooO0OO(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, int i) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "<this>");
        return C1667gD.OooO0o0(abstractC5369vk.OooO0Oo(i));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] OooO0Oo(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, @InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "$this$nextUBytes");
        C4897ooooo0.OooOOOo(bArr, "array");
        abstractC5369vk.OooO0o0(bArr);
        return bArr;
    }

    public static /* synthetic */ byte[] OooO0o(AbstractC5369vk abstractC5369vk, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = C1667gD.OooOOO(bArr);
        }
        return OooO0o0(abstractC5369vk, bArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] OooO0o0(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, @InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "$this$nextUBytes");
        C4897ooooo0.OooOOOo(bArr, "array");
        abstractC5369vk.OooO0o(bArr, i, i2);
        return bArr;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO0oO(@InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "<this>");
        return C4948pD.OooOO0o(abstractC5369vk.OooOO0o());
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO0oo(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, @InterfaceC1993ka C5339vD c5339vD) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "<this>");
        C4897ooooo0.OooOOOo(c5339vD, "range");
        if (!c5339vD.isEmpty()) {
            if (Integer.compare(c5339vD.OooO() ^ Integer.MIN_VALUE, (-1) ^ Integer.MIN_VALUE) < 0) {
                return OooO(abstractC5369vk, c5339vD.OooO0oo(), C4948pD.OooOO0o(c5339vD.OooO() + 1));
            }
            return Integer.compare(c5339vD.OooO0oo() ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) > 0 ? C4948pD.OooOO0o(OooO(abstractC5369vk, C4948pD.OooOO0o(c5339vD.OooO0oo() - 1), c5339vD.OooO()) + 1) : OooO0oO(abstractC5369vk);
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + c5339vD);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooOO0(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, int i) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "$this$nextUInt");
        return OooO(abstractC5369vk, 0, i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooOO0O(@InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "<this>");
        return C5399wD.OooOO0o(abstractC5369vk.OooOOOO());
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooOO0o(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, @InterfaceC1993ka CD cd) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "<this>");
        C4897ooooo0.OooOOOo(cd, "range");
        if (cd.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + cd);
        }
        int iCompare = Long.compare(cd.OooO() ^ Long.MIN_VALUE, (-1) ^ Long.MIN_VALUE);
        long jOooO0oo = cd.OooO0oo();
        if (iCompare < 0) {
            return OooOOO(abstractC5369vk, jOooO0oo, C5399wD.OooOO0o(cd.OooO() + C5399wD.OooOO0o(((long) 1) & 4294967295L)));
        }
        if (Long.compare(jOooO0oo ^ Long.MIN_VALUE, 0 ^ Long.MIN_VALUE) <= 0) {
            return OooOO0O(abstractC5369vk);
        }
        long j = ((long) 1) & 4294967295L;
        return C5399wD.OooOO0o(OooOOO(abstractC5369vk, C5399wD.OooOO0o(cd.OooO0oo() - C5399wD.OooOO0o(j)), cd.OooO()) + C5399wD.OooOO0o(j));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooOOO(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, long j, long j2) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "$this$nextULong");
        OooO0O0(j, j2);
        return C5399wD.OooOO0o(abstractC5369vk.OooOOo0(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) ^ Long.MIN_VALUE);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooOOO0(@InterfaceC1993ka AbstractC5369vk abstractC5369vk, long j) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "$this$nextULong");
        return OooOOO(abstractC5369vk, 0L, j);
    }
}
