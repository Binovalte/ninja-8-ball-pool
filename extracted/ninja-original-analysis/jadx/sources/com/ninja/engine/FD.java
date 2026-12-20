package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "UNumbersKt")
public final class FD {
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO(byte b) {
        return Integer.numberOfTrailingZeros(b | 256);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO00o(byte b) {
        return Integer.numberOfLeadingZeros(b & 255) - 24;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO0O0(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO0OO(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO0Oo(short s) {
        return Integer.numberOfLeadingZeros(s & MD.OooOo0O) - 16;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO0o(long j) {
        return Long.bitCount(j);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO0o0(byte b) {
        return Integer.bitCount(C4948pD.OooOO0o(b & 255));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO0oO(int i) {
        return Integer.bitCount(i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooO0oo(short s) {
        return Integer.bitCount(C4948pD.OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooOO0(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooOO0O(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooOO0o(short s) {
        return Integer.numberOfTrailingZeros(s | 65536);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final byte OooOOO(byte b, int i) {
        return C1605fD.OooOO0o(C0992Ra.o0000OOO(b, i));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long OooOOO0(long j, int i) {
        return C5399wD.OooOO0o(Long.rotateLeft(j, i));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int OooOOOO(int i, int i2) {
        return C4948pD.OooOO0o(Integer.rotateLeft(i, i2));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final short OooOOOo(short s, int i) {
        return MD.OooOO0o(C0992Ra.o0000OOo(s, i));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final byte OooOOo(byte b, int i) {
        return C1605fD.OooOO0o(C0992Ra.o0000Oo0(b, i));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long OooOOo0(long j, int i) {
        return C5399wD.OooOO0o(Long.rotateRight(j, i));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int OooOOoo(int i, int i2) {
        return C4948pD.OooOO0o(Integer.rotateRight(i, i2));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final short OooOo(short s) {
        return MD.OooOO0o((short) Integer.highestOneBit(s & MD.OooOo0O));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final byte OooOo0(byte b) {
        return C1605fD.OooOO0o((byte) Integer.highestOneBit(b & 255));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final short OooOo00(short s, int i) {
        return MD.OooOO0o(C0992Ra.o0000Oo(s, i));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final long OooOo0O(long j) {
        return C5399wD.OooOO0o(Long.highestOneBit(j));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooOo0o(int i) {
        return C4948pD.OooOO0o(Integer.highestOneBit(i));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final long OooOoO(long j) {
        return C5399wD.OooOO0o(Long.lowestOneBit(j));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final byte OooOoO0(byte b) {
        return C1605fD.OooOO0o((byte) Integer.lowestOneBit(b & 255));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final int OooOoOO(int i) {
        return C4948pD.OooOO0o(Integer.lowestOneBit(i));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class, InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final short OooOoo0(short s) {
        return MD.OooOO0o((short) Integer.lowestOneBit(s & MD.OooOo0O));
    }
}
