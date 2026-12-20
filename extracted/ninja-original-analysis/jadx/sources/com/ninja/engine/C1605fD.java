package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.fD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4818oooOoo0O
@InterfaceC5048qt(version = "1.5")
@InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
public final class C1605fD implements Comparable<C1605fD> {
    public static final int OooOo = 8;
    public static final byte OooOo0 = 0;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);
    public static final byte OooOo0O = -1;
    public static final int OooOo0o = 1;
    public final byte OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.fD$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    @InterfaceC4719oooO000o
    @InterfaceC5299ui
    public /* synthetic */ C1605fD(byte b) {
        this.OooOOoo = b;
    }

    @InterfaceC4629ooOoO0
    public static final byte OooO0OO(byte b, byte b2) {
        return OooOO0o((byte) (b & b2));
    }

    public static final /* synthetic */ C1605fD OooO0Oo(byte b) {
        return new C1605fD(b);
    }

    @InterfaceC4629ooOoO0
    public static int OooO0o(byte b, byte b2) {
        return C4897ooooo0.OooOo00(b & 255, b2 & 255);
    }

    @InterfaceC4629ooOoO0
    public static final int OooO0oo(byte b, long j) {
        return Long.compare(C5399wD.OooOO0o(((long) b) & 255) ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOO0(byte b, int i) {
        return Integer.compare(C4948pD.OooOO0o(b & 255) ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOO0O(byte b, short s) {
        return C4897ooooo0.OooOo00(b & 255, s & MD.OooOo0O);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOO(byte b, byte b2) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(b2 & 255));
    }

    @InterfaceC4629ooOoO0
    public static final byte OooOOO0(byte b) {
        return OooOO0o((byte) (b - 1));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOOOO(byte b, long j) {
        return C1463dD.OooO00o(C5399wD.OooOO0o(((long) b) & 255), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOOo(byte b, int i) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(b & 255), i);
    }

    public static boolean OooOOo(byte b, Object obj) {
        return (obj instanceof C1605fD) && b == ((C1605fD) obj).Ooooooo();
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOo0(byte b, short s) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(s & MD.OooOo0O));
    }

    public static final boolean OooOOoo(byte b, byte b2) {
        return b == b2;
    }

    @InterfaceC4629ooOoO0
    public static final long OooOo0(byte b, long j) {
        return C1463dD.OooO00o(C5399wD.OooOO0o(((long) b) & 255), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo00(byte b, byte b2) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(b2 & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo0O(byte b, int i) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(b & 255), i);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo0o(byte b, short s) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final byte OooOoO(byte b) {
        return OooOO0o((byte) (b + 1));
    }

    @InterfaceC4629ooOoO0
    public static final byte OooOoOO(byte b) {
        return OooOO0o((byte) (~b));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOoo(byte b, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) b) & 255) - j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOoo0(byte b, byte b2) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) - C4948pD.OooOO0o(b2 & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OooOooO(byte b, int i) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) - i);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOooo(byte b, short s) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) - C4948pD.OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final C5339vD Oooo(byte b, byte b2) {
        return JD.o000oOoO(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(b2 & 255));
    }

    @InterfaceC4629ooOoO0
    public static final short Oooo0(byte b, short s) {
        return MD.OooOO0o((short) C1328bD.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(s & MD.OooOo0O)));
    }

    @InterfaceC4629ooOoO0
    public static final byte Oooo000(byte b, byte b2) {
        return OooOO0o((byte) C1328bD.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(b2 & 255)));
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo00O(byte b, long j) {
        return C1392cD.OooO00o(C5399wD.OooOO0o(((long) b) & 255), j);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo00o(byte b, int i) {
        return C1328bD.OooO00o(C4948pD.OooOO0o(b & 255), i);
    }

    @InterfaceC4629ooOoO0
    public static final byte Oooo0O0(byte b, byte b2) {
        return OooOO0o((byte) (b | b2));
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0OO(byte b, byte b2) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) + C4948pD.OooOO0o(b2 & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0o(byte b, int i) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) + i);
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo0o0(byte b, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) b) & 255) + j);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0oO(byte b, short s) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) + C4948pD.OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final C5339vD Oooo0oo(byte b, byte b2) {
        return new C5339vD(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(b2 & 255), null);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO(byte b, short s) {
        return C1328bD.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooO0(byte b, long j) {
        return C1392cD.OooO00o(C5399wD.OooOO0o(((long) b) & 255), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO00(byte b, byte b2) {
        return C1328bD.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(b2 & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO0O(byte b, int i) {
        return C1328bD.OooO00o(C4948pD.OooOO0o(b & 255), i);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOO0(byte b, byte b2) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) * C4948pD.OooOO0o(b2 & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOOO(byte b, int i) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) * i);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOOo(byte b, short s) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(b & 255) * C4948pD.OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final double OoooOoO(byte b) {
        return b & 255;
    }

    @InterfaceC4629ooOoO0
    public static final float OoooOoo(byte b) {
        return b & 255;
    }

    @InterfaceC4629ooOoO0
    public static final int Ooooo00(byte b) {
        return b & 255;
    }

    @InterfaceC4629ooOoO0
    public static final long Ooooo0o(byte b) {
        return ((long) b) & 255;
    }

    @InterfaceC4629ooOoO0
    public static final short OooooO0(byte b) {
        return (short) (b & 255);
    }

    @InterfaceC1993ka
    public static String OooooOO(byte b) {
        return String.valueOf(b & 255);
    }

    @InterfaceC4629ooOoO0
    public static final long Oooooo(byte b) {
        return C5399wD.OooOO0o(((long) b) & 255);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooooo0(byte b) {
        return C4948pD.OooOO0o(b & 255);
    }

    @InterfaceC4629ooOoO0
    public static final short OoooooO(byte b) {
        return MD.OooOO0o((short) (b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final long o000oOoO(byte b, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) b) & 255) * j);
    }

    @InterfaceC4629ooOoO0
    public static final byte o0OoOo0(byte b, byte b2) {
        return OooOO0o((byte) (b ^ b2));
    }

    @InterfaceC4629ooOoO0
    public final int OooO0o0(byte b) {
        return C4897ooooo0.OooOo00(Ooooooo() & 255, b & 255);
    }

    public final /* synthetic */ byte Ooooooo() {
        return this.OooOOoo;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C1605fD c1605fD) {
        return C4897ooooo0.OooOo00(Ooooooo() & 255, c1605fD.Ooooooo() & 255);
    }

    public boolean equals(Object obj) {
        return OooOOo(this.OooOOoo, obj);
    }

    public int hashCode() {
        return OooOoO0(this.OooOOoo);
    }

    @InterfaceC1993ka
    public String toString() {
        return OooooOO(this.OooOOoo);
    }

    @InterfaceC4719oooO000o
    @InterfaceC5299ui
    public static byte OooOO0o(byte b) {
        return b;
    }

    public static int OooOoO0(byte b) {
        return b;
    }

    @InterfaceC4629ooOoO0
    public static final byte OoooOo0(byte b) {
        return b;
    }

    @InterfaceC4629ooOoO0
    public static final byte OooooOo(byte b) {
        return b;
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo() {
    }
}
