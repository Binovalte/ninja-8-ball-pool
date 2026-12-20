package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nIntIntPair.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntIntPair.kt\nandroidx/collection/IntIntPair\n+ 2 PackingUtils.kt\nandroidx/collection/PackingUtilsKt\n*L\n1#1,83:1\n33#2:84\n*S KotlinDebug\n*F\n+ 1 IntIntPair.kt\nandroidx/collection/IntIntPair\n*L\n41#1:84\n*E\n"})
@InterfaceC4818oooOoo0O
public final class C4650ooOoOOo {

    @InterfaceC4816oooOoo0
    public final long OooO00o;

    public /* synthetic */ C4650ooOoOOo(long j) {
        this.OooO00o = j;
    }

    public static final /* synthetic */ C4650ooOoOOo OooO00o(long j) {
        return new C4650ooOoOOo(j);
    }

    public static final int OooO0O0(long j) {
        return (int) (j >> 32);
    }

    public static final int OooO0OO(long j) {
        return (int) (j & 4294967295L);
    }

    public static long OooO0Oo(int i, int i2) {
        return OooO0o0((((long) i2) & 4294967295L) | (((long) i) << 32));
    }

    public static boolean OooO0o(long j, Object obj) {
        return (obj instanceof C4650ooOoOOo) && j == ((C4650ooOoOOo) obj).OooOOO0();
    }

    public static final boolean OooO0oO(long j, long j2) {
        return j == j2;
    }

    public static final int OooO0oo(long j) {
        return (int) (j >> 32);
    }

    public static final int OooOO0(long j) {
        return (int) (j & 4294967295L);
    }

    public static int OooOO0O(long j) {
        return C4038oo00000.OooO00o(j);
    }

    @InterfaceC1993ka
    public static String OooOO0o(long j) {
        return '(' + OooO0oo(j) + ", " + OooOO0(j) + ')';
    }

    public final /* synthetic */ long OooOOO0() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        return OooO0o(this.OooO00o, obj);
    }

    public int hashCode() {
        return OooOO0O(this.OooO00o);
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOO0o(this.OooO00o);
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooO() {
    }

    public static long OooO0o0(long j) {
        return j;
    }
}
