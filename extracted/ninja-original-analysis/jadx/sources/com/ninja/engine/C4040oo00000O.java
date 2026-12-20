package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nFloatFloatPair.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 2 PackingUtils.kt\nandroidx/collection/PackingUtilsKt\n+ 3 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n*L\n1#1,85:1\n48#1:93\n54#1:95\n24#2,3:86\n22#3:89\n22#3:90\n22#3:91\n22#3:92\n22#3:94\n*S KotlinDebug\n*F\n+ 1 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n*L\n83#1:93\n83#1:95\n42#1:86,3\n48#1:89\n54#1:90\n67#1:91\n81#1:92\n83#1:94\n*E\n"})
@InterfaceC4818oooOoo0O
public final class C4040oo00000O {

    @InterfaceC4816oooOoo0
    public final long OooO00o;

    public /* synthetic */ C4040oo00000O(long j) {
        this.OooO00o = j;
    }

    public static final /* synthetic */ C4040oo00000O OooO00o(long j) {
        return new C4040oo00000O(j);
    }

    public static final float OooO0O0(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float OooO0OO(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static long OooO0Oo(float f, float f2) {
        return OooO0o0((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    public static boolean OooO0o(long j, Object obj) {
        return (obj instanceof C4040oo00000O) && j == ((C4040oo00000O) obj).OooOOO0();
    }

    public static final boolean OooO0oO(long j, long j2) {
        return j == j2;
    }

    public static final float OooO0oo(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float OooOO0(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static int OooOO0O(long j) {
        return C4038oo00000.OooO00o(j);
    }

    @InterfaceC1993ka
    public static String OooOO0o(long j) {
        return '(' + Float.intBitsToFloat((int) (j >> 32)) + ", " + Float.intBitsToFloat((int) (j & 4294967295L)) + ')';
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
