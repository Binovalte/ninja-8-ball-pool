package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4818oooOoo0O
@InterfaceC5048qt(version = "1.5")
@InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
public final class MD implements Comparable<MD> {
    public static final int OooOo = 16;
    public static final short OooOo0 = 0;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);
    public static final short OooOo0O = -1;
    public static final int OooOo0o = 2;
    public final short OooOOoo;

    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    @InterfaceC4719oooO000o
    @InterfaceC5299ui
    public /* synthetic */ MD(short s) {
        this.OooOOoo = s;
    }

    @InterfaceC4629ooOoO0
    public static final short OooO0OO(short s, short s2) {
        return OooOO0o((short) (s & s2));
    }

    public static final /* synthetic */ MD OooO0Oo(short s) {
        return new MD(s);
    }

    @InterfaceC4629ooOoO0
    public static final int OooO0o(short s, long j) {
        return Long.compare(C5399wD.OooOO0o(((long) s) & 65535) ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static final int OooO0o0(short s, byte b) {
        return C4897ooooo0.OooOo00(s & OooOo0O, b & 255);
    }

    @InterfaceC4629ooOoO0
    public static final int OooO0oo(short s, int i) {
        return Integer.compare(C4948pD.OooOO0o(s & OooOo0O) ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static int OooOO0O(short s, short s2) {
        return C4897ooooo0.OooOo00(s & OooOo0O, s2 & OooOo0O);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOO(short s, byte b) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final short OooOOO0(short s) {
        return OooOO0o((short) (s - 1));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOOOO(short s, long j) {
        return C1463dD.OooO00o(C5399wD.OooOO0o(((long) s) & 65535), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOOo(short s, int i) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), i);
    }

    public static boolean OooOOo(short s, Object obj) {
        return (obj instanceof MD) && s == ((MD) obj).Ooooooo();
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOo0(short s, short s2) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(s2 & OooOo0O));
    }

    public static final boolean OooOOoo(short s, short s2) {
        return s == s2;
    }

    @InterfaceC4629ooOoO0
    public static final long OooOo0(short s, long j) {
        return C1463dD.OooO00o(C5399wD.OooOO0o(((long) s) & 65535), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo00(short s, byte b) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo0O(short s, int i) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), i);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo0o(short s, short s2) {
        return C1265aD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(s2 & OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final short OooOoO(short s) {
        return OooOO0o((short) (s + 1));
    }

    @InterfaceC4629ooOoO0
    public static final short OooOoOO(short s) {
        return OooOO0o((short) (~s));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOoo(short s, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) s) & 65535) - j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOoo0(short s, byte b) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) - C4948pD.OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OooOooO(short s, int i) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) - i);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOooo(short s, short s2) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) - C4948pD.OooOO0o(s2 & OooOo0O));
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final C5339vD Oooo(short s, short s2) {
        return JD.o000oOoO(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(s2 & OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final short Oooo0(short s, short s2) {
        return OooOO0o((short) C1328bD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(s2 & OooOo0O)));
    }

    @InterfaceC4629ooOoO0
    public static final byte Oooo000(short s, byte b) {
        return C1605fD.OooOO0o((byte) C1328bD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(b & 255)));
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo00O(short s, long j) {
        return C1392cD.OooO00o(C5399wD.OooOO0o(((long) s) & 65535), j);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo00o(short s, int i) {
        return C1328bD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), i);
    }

    @InterfaceC4629ooOoO0
    public static final short Oooo0O0(short s, short s2) {
        return OooOO0o((short) (s | s2));
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0OO(short s, byte b) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) + C4948pD.OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0o(short s, int i) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) + i);
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo0o0(short s, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) s) & 65535) + j);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0oO(short s, short s2) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) + C4948pD.OooOO0o(s2 & OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final C5339vD Oooo0oo(short s, short s2) {
        return new C5339vD(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(s2 & OooOo0O), null);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO(short s, short s2) {
        return C1328bD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(s2 & OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooO0(short s, long j) {
        return C1392cD.OooO00o(C5399wD.OooOO0o(((long) s) & 65535), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO00(short s, byte b) {
        return C1328bD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), C4948pD.OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO0O(short s, int i) {
        return C1328bD.OooO00o(C4948pD.OooOO0o(s & OooOo0O), i);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOO0(short s, byte b) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) * C4948pD.OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOOO(short s, int i) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) * i);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOOo(short s, short s2) {
        return C4948pD.OooOO0o(C4948pD.OooOO0o(s & OooOo0O) * C4948pD.OooOO0o(s2 & OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final byte OoooOo0(short s) {
        return (byte) s;
    }

    @InterfaceC4629ooOoO0
    public static final double OoooOoO(short s) {
        return s & OooOo0O;
    }

    @InterfaceC4629ooOoO0
    public static final float OoooOoo(short s) {
        return s & OooOo0O;
    }

    @InterfaceC4629ooOoO0
    public static final int Ooooo00(short s) {
        return s & OooOo0O;
    }

    @InterfaceC4629ooOoO0
    public static final long Ooooo0o(short s) {
        return ((long) s) & 65535;
    }

    @InterfaceC1993ka
    public static String OooooOO(short s) {
        return String.valueOf(s & OooOo0O);
    }

    @InterfaceC4629ooOoO0
    public static final byte OooooOo(short s) {
        return C1605fD.OooOO0o((byte) s);
    }

    @InterfaceC4629ooOoO0
    public static final long Oooooo(short s) {
        return C5399wD.OooOO0o(((long) s) & 65535);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooooo0(short s) {
        return C4948pD.OooOO0o(s & OooOo0O);
    }

    @InterfaceC4629ooOoO0
    public static final long o000oOoO(short s, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) s) & 65535) * j);
    }

    @InterfaceC4629ooOoO0
    public static final short o0OoOo0(short s, short s2) {
        return OooOO0o((short) (s ^ s2));
    }

    @InterfaceC4629ooOoO0
    public final int OooOO0(short s) {
        return C4897ooooo0.OooOo00(Ooooooo() & OooOo0O, s & OooOo0O);
    }

    public final /* synthetic */ short Ooooooo() {
        return this.OooOOoo;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MD md) {
        return C4897ooooo0.OooOo00(Ooooooo() & OooOo0O, md.Ooooooo() & OooOo0O);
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
    public static short OooOO0o(short s) {
        return s;
    }

    public static int OooOoO0(short s) {
        return s;
    }

    @InterfaceC4629ooOoO0
    public static final short OooooO0(short s) {
        return s;
    }

    @InterfaceC4629ooOoO0
    public static final short OoooooO(short s) {
        return s;
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo() {
    }
}
