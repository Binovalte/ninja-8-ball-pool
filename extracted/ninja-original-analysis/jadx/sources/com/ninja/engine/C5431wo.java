package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.wo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n1661#1:1851\n1661#1:1852\n1661#1:1853\n1715#1:1854\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1680#1:1851\n1682#1:1852\n1685#1:1853\n1721#1:1854\n*E\n"})
public final class C5431wo {
    public static final long OooO00o = -9187201950435737472L;
    public static final long OooO0O0 = 128;
    public static final long OooO0OO = 254;
    public static final long OooO0Oo = 255;
    public static final int OooO0o = 8;
    public static final int OooO0oO = 7;
    public static final int OooO0oo = 6;
    public static final int OooOO0 = -862048943;
    public static final long OooOO0O = 72340172838076673L;
    public static final long OooOO0o = -9187201950435737472L;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final long[] OooO0o0 = {-9187201950435737345L, -1};

    @InterfaceC1993ka
    public static final C5588z8 OooO = new C5588z8(0);

    public static final boolean OooO(long j) {
        return j != 0;
    }

    @InterfaceC1993ka
    public static final <K, V> AbstractC5373vo<K, V> OooO00o() {
        C5588z8 c5588z8 = OooO;
        C4897ooooo0.OooOOO(c5588z8, "null cannot be cast to non-null type androidx.collection.ScatterMap<K of androidx.collection.ScatterMapKt.emptyScatterMap, V of androidx.collection.ScatterMapKt.emptyScatterMap>");
        return c5588z8;
    }

    public static final int OooO0O0(long j) {
        return Long.numberOfTrailingZeros(j) >> 3;
    }

    public static final long OooO0o(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "metadata");
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        return (((-i3) >> 63) & (jArr[i2 + 1] << (64 - i3))) | (jArr[i2] >>> i3);
    }

    public static final int OooO0oO(int i) {
        return i >>> 7;
    }

    public static final int OooO0oo(int i) {
        return i & 127;
    }

    public static final int OooOO0(@InterfaceC0687Ja Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * OooOO0;
        return iHashCode ^ (iHashCode << 16);
    }

    public static final boolean OooOO0O(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "metadata");
        return ((jArr[i >> 3] >> ((i & 7) << 3)) & 255) == 254;
    }

    public static final boolean OooOO0o(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "metadata");
        return ((jArr[i >> 3] >> ((i & 7) << 3)) & 255) == 128;
    }

    public static final boolean OooOOO(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "metadata");
        return ((jArr[i >> 3] >> ((i & 7) << 3)) & 255) < 128;
    }

    @InterfaceC5299ui
    public static final boolean OooOOO0(long j) {
        return j < 128;
    }

    public static final int OooOOOO(int i) {
        if (i == 7) {
            return 6;
        }
        return i - (i / 8);
    }

    @InterfaceC5299ui
    public static final int OooOOOo(long j) {
        return Long.numberOfTrailingZeros(j) >> 3;
    }

    @InterfaceC5299ui
    public static final long OooOOo(long j) {
        return j & ((~j) << 7) & (-9187201950435737472L);
    }

    public static final long OooOOo0(long j) {
        return j & ((~j) << 6) & (-9187201950435737472L);
    }

    @InterfaceC5299ui
    public static final long OooOOoo(long j, int i) {
        long j2 = j ^ (((long) i) * OooOO0O);
        return (~j2) & (j2 - OooOO0O) & (-9187201950435737472L);
    }

    public static final int OooOo(int i) {
        if (i > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i);
        }
        return 0;
    }

    @InterfaceC1993ka
    public static final <K, V> C5588z8<K, V> OooOo0(@InterfaceC1993ka C1996kd<? extends K, ? extends V>... c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        C5588z8<K, V> c5588z8 = new C5588z8<>(c1996kdArr.length);
        c5588z8.Ooooooo(c1996kdArr);
        return c5588z8;
    }

    @InterfaceC1993ka
    public static final <K, V> C5588z8<K, V> OooOo00() {
        return new C5588z8<>(0, 1, null);
    }

    public static final long OooOo0O(long j) {
        return j & (j - 1);
    }

    public static final int OooOo0o(int i) {
        if (i == 0) {
            return 6;
        }
        return (i * 2) + 1;
    }

    public static final int OooOoO(int i) {
        if (i == 7) {
            return 8;
        }
        return i + ((i - 1) / 7);
    }

    @InterfaceC5299ui
    public static final long OooOoO0(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "data");
        return (jArr[i >> 3] >> ((i & 7) << 3)) & 255;
    }

    public static final void OooOoOO(@InterfaceC1993ka long[] jArr, int i, long j) {
        C4897ooooo0.OooOOOo(jArr, "data");
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (j << i3) | (jArr[i2] & (~(255 << i3)));
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooO0OO() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooO0Oo() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooO0o0() {
    }
}
