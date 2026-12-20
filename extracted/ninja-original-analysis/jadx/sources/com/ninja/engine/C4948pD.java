package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.pD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4818oooOoo0O
@InterfaceC5048qt(version = "1.5")
@InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
public final class C4948pD implements Comparable<C4948pD> {
    public static final int OooOo = 32;
    public static final int OooOo0 = 0;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);
    public static final int OooOo0O = -1;
    public static final int OooOo0o = 4;
    public final int OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.pD$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    @InterfaceC4719oooO000o
    @InterfaceC5299ui
    public /* synthetic */ C4948pD(int i) {
        this.OooOOoo = i;
    }

    @InterfaceC4629ooOoO0
    public static final int OooO0OO(int i, int i2) {
        return OooOO0o(i & i2);
    }

    public static final /* synthetic */ C4948pD OooO0Oo(int i) {
        return new C4948pD(i);
    }

    @InterfaceC4629ooOoO0
    public static final int OooO0o(int i, long j) {
        return Long.compare(C5399wD.OooOO0o(((long) i) & 4294967295L) ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static final int OooO0o0(int i, byte b) {
        return Integer.compare(i ^ Integer.MIN_VALUE, OooOO0o(b & 255) ^ Integer.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static int OooOO0(int i, int i2) {
        return C5340vE.OooO0OO(i, i2);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOO0O(int i, short s) {
        return Integer.compare(i ^ Integer.MIN_VALUE, OooOO0o(s & MD.OooOo0O) ^ Integer.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOO(int i, byte b) {
        return C1265aD.OooO00o(i, OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOO0(int i) {
        return OooOO0o(i - 1);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOOOO(int i, long j) {
        return C1463dD.OooO00o(C5399wD.OooOO0o(((long) i) & 4294967295L), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOOo(int i, int i2) {
        return C5340vE.OooO0Oo(i, i2);
    }

    public static boolean OooOOo(int i, Object obj) {
        return (obj instanceof C4948pD) && i == ((C4948pD) obj).ooOO();
    }

    @InterfaceC4629ooOoO0
    public static final int OooOOo0(int i, short s) {
        return C1265aD.OooO00o(i, OooOO0o(s & MD.OooOo0O));
    }

    public static final boolean OooOOoo(int i, int i2) {
        return i == i2;
    }

    @InterfaceC4629ooOoO0
    public static final long OooOo0(int i, long j) {
        return C1463dD.OooO00o(C5399wD.OooOO0o(((long) i) & 4294967295L), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo00(int i, byte b) {
        return C1265aD.OooO00o(i, OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo0O(int i, int i2) {
        return C1265aD.OooO00o(i, i2);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOo0o(int i, short s) {
        return C1265aD.OooO00o(i, OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final int OooOoO(int i) {
        return OooOO0o(i + 1);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOoOO(int i) {
        return OooOO0o(~i);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOoo(int i, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) i) & 4294967295L) - j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOoo0(int i, byte b) {
        return OooOO0o(i - OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OooOooO(int i, int i2) {
        return OooOO0o(i - i2);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOooo(int i, short s) {
        return OooOO0o(i - OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final C5339vD Oooo(int i, int i2) {
        return JD.o000oOoO(i, i2);
    }

    @InterfaceC4629ooOoO0
    public static final short Oooo0(int i, short s) {
        return MD.OooOO0o((short) C1328bD.OooO00o(i, OooOO0o(s & MD.OooOo0O)));
    }

    @InterfaceC4629ooOoO0
    public static final byte Oooo000(int i, byte b) {
        return C1605fD.OooOO0o((byte) C1328bD.OooO00o(i, OooOO0o(b & 255)));
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo00O(int i, long j) {
        return C1392cD.OooO00o(C5399wD.OooOO0o(((long) i) & 4294967295L), j);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo00o(int i, int i2) {
        return C1328bD.OooO00o(i, i2);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0O0(int i, int i2) {
        return OooOO0o(i | i2);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0OO(int i, byte b) {
        return OooOO0o(i + OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0o(int i, int i2) {
        return OooOO0o(i + i2);
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo0o0(int i, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) i) & 4294967295L) + j);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo0oO(int i, short s) {
        return OooOO0o(i + OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final C5339vD Oooo0oo(int i, int i2) {
        return new C5339vD(i, i2, null);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO(int i, short s) {
        return C1328bD.OooO00o(i, OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooO0(int i, long j) {
        return C1392cD.OooO00o(C5399wD.OooOO0o(((long) i) & 4294967295L), j);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO00(int i, byte b) {
        return C1328bD.OooO00o(i, OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final int OoooO0O(int i, int i2) {
        return C5340vE.OooO0o0(i, i2);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOO0(int i, int i2) {
        return OooOO0o(i << i2);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOOO(int i, byte b) {
        return OooOO0o(i * OooOO0o(b & 255));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooOOo(int i, long j) {
        return C5399wD.OooOO0o(C5399wD.OooOO0o(((long) i) & 4294967295L) * j);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOo0(int i, int i2) {
        return OooOO0o(i * i2);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooOoO(int i, short s) {
        return OooOO0o(i * OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC4629ooOoO0
    public static final byte OoooOoo(int i) {
        return (byte) i;
    }

    @InterfaceC4629ooOoO0
    public static final double Ooooo00(int i) {
        return C5340vE.OooO0o(i);
    }

    @InterfaceC4629ooOoO0
    public static final float Ooooo0o(int i) {
        return (float) C5340vE.OooO0o(i);
    }

    @InterfaceC4629ooOoO0
    public static final long OooooOO(int i) {
        return ((long) i) & 4294967295L;
    }

    @InterfaceC4629ooOoO0
    public static final short OooooOo(int i) {
        return (short) i;
    }

    @InterfaceC4629ooOoO0
    public static final byte Oooooo(int i) {
        return C1605fD.OooOO0o((byte) i);
    }

    @InterfaceC1993ka
    public static String Oooooo0(int i) {
        return String.valueOf(((long) i) & 4294967295L);
    }

    @InterfaceC4629ooOoO0
    public static final long Ooooooo(int i) {
        return C5399wD.OooOO0o(((long) i) & 4294967295L);
    }

    @InterfaceC4629ooOoO0
    public static final int o000oOoO(int i, int i2) {
        return OooOO0o(i >>> i2);
    }

    @InterfaceC4629ooOoO0
    public static final int o00O0O(int i, int i2) {
        return OooOO0o(i ^ i2);
    }

    @InterfaceC4629ooOoO0
    public static final short o0OoOo0(int i) {
        return MD.OooOO0o((short) i);
    }

    @InterfaceC4629ooOoO0
    public final int OooO0oo(int i) {
        return C5340vE.OooO0OO(ooOO(), i);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C4948pD c4948pD) {
        return C5340vE.OooO0OO(ooOO(), c4948pD.ooOO());
    }

    public boolean equals(Object obj) {
        return OooOOo(this.OooOOoo, obj);
    }

    public int hashCode() {
        return OooOoO0(this.OooOOoo);
    }

    public final /* synthetic */ int ooOO() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public String toString() {
        return Oooooo0(this.OooOOoo);
    }

    @InterfaceC4719oooO000o
    @InterfaceC5299ui
    public static int OooOO0o(int i) {
        return i;
    }

    public static int OooOoO0(int i) {
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final int OooooO0(int i) {
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final int OoooooO(int i) {
        return i;
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo() {
    }
}
