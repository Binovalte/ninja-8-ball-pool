package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0971Qa extends C0942Pa {
    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final int o0000(float f) {
        return Float.floatToIntBits(f);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o00000(float f) {
        return Float.isNaN(f);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o000000(double d) {
        return Double.isInfinite(d);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o000000O(float f) {
        return Float.isInfinite(f);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o000000o(double d) {
        return Double.isNaN(d);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final long o00000O(long j, int i) {
        return Long.rotateLeft(j, i);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o00000O0(int i, int i2) {
        return Integer.rotateLeft(i, i2);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o00000OO(int i, int i2) {
        return Integer.rotateRight(i, i2);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final long o00000Oo(long j, int i) {
        return Long.rotateRight(j, i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o00000o0(int i) {
        return Integer.highestOneBit(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o00000oO(int i) {
        return Integer.lowestOneBit(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final long o00000oo(long j) {
        return Long.lowestOneBit(j);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final long o0000O00(double d) {
        return Double.doubleToLongBits(d);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final long o0000Ooo(long j) {
        return Long.highestOneBit(j);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final long o0000oO(double d) {
        return Double.doubleToRawLongBits(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final int o0000oo(float f) {
        return Float.floatToRawIntBits(f);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o000OOo(float f) {
        return (Float.isInfinite(f) || Float.isNaN(f)) ? false : true;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o00oO0O(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0O0O00(double d) {
        return (Double.isInfinite(d) || Double.isNaN(d)) ? false : true;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0OO00O(C3585oOOO0ooO c3585oOOO0ooO, long j) {
        C4897ooooo0.OooOOOo(c3585oOOO0ooO, "<this>");
        return Double.longBitsToDouble(j);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o0OOO0o(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o0Oo0oo(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o0ooOO0(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o0ooOOo(int i) {
        return Integer.bitCount(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int o0ooOoO(long j) {
        return Long.bitCount(j);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float oo0o0Oo(C4005oOooooOo c4005oOooooOo, int i) {
        C4897ooooo0.OooOOOo(c4005oOooooOo, "<this>");
        return Float.intBitsToFloat(i);
    }
}
