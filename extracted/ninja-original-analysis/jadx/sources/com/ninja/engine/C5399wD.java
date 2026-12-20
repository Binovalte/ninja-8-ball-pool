package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.wD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4818oooOoo0O
@InterfaceC5048qt(version = "1.5")
@InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
public final class C5399wD implements Comparable<C5399wD> {
    public static final int OooOo = 64;
    public static final long OooOo0 = 0;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);
    public static final long OooOo0O = -1;
    public static final int OooOo0o = 8;
    public final long OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.wD$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    @InterfaceC4719oooO000o
    @InterfaceC5299ui
    public /* synthetic */ C5399wD(long j) {
        this.OooOOoo = j;
    }

    @InterfaceC4629ooOoO0
    public static final long OooO0OO(long j, long j2) {
        return OooOO0o(j & j2);
    }

    public static final /* synthetic */ C5399wD OooO0Oo(long j) {
        return new C5399wD(j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooO0o0(long j, byte b) {
        return Long.compare(j ^ Long.MIN_VALUE, OooOO0o(((long) b) & 255) ^ Long.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static int OooO0oo(long j, long j2) {
        return C5340vE.OooO0oO(j, j2);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOO0(long j, int i) {
        return Long.compare(j ^ Long.MIN_VALUE, OooOO0o(((long) i) & 4294967295L) ^ Long.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static final int OooOO0O(long j, short s) {
        return Long.compare(j ^ Long.MIN_VALUE, OooOO0o(((long) s) & 65535) ^ Long.MIN_VALUE);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOOO(long j, byte b) {
        return C1463dD.OooO00o(j, OooOO0o(((long) b) & 255));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOOO0(long j) {
        return OooOO0o(j - 1);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOOOO(long j, long j2) {
        return C5340vE.OooO0oo(j, j2);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOOOo(long j, int i) {
        return C1463dD.OooO00o(j, OooOO0o(((long) i) & 4294967295L));
    }

    public static boolean OooOOo(long j, Object obj) {
        return (obj instanceof C5399wD) && j == ((C5399wD) obj).ooOO();
    }

    @InterfaceC4629ooOoO0
    public static final long OooOOo0(long j, short s) {
        return C1463dD.OooO00o(j, OooOO0o(((long) s) & 65535));
    }

    public static final boolean OooOOoo(long j, long j2) {
        return j == j2;
    }

    @InterfaceC4629ooOoO0
    public static final long OooOo0(long j, long j2) {
        return C1463dD.OooO00o(j, j2);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOo00(long j, byte b) {
        return C1463dD.OooO00o(j, OooOO0o(((long) b) & 255));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOo0O(long j, int i) {
        return C1463dD.OooO00o(j, OooOO0o(((long) i) & 4294967295L));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOo0o(long j, short s) {
        return C1463dD.OooO00o(j, OooOO0o(((long) s) & 65535));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOoO(long j) {
        return OooOO0o(j + 1);
    }

    public static int OooOoO0(long j) {
        return C4038oo00000.OooO00o(j);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOoOO(long j) {
        return OooOO0o(~j);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOoo(long j, long j2) {
        return OooOO0o(j - j2);
    }

    @InterfaceC4629ooOoO0
    public static final long OooOoo0(long j, byte b) {
        return OooOO0o(j - OooOO0o(((long) b) & 255));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOooO(long j, int i) {
        return OooOO0o(j - OooOO0o(((long) i) & 4294967295L));
    }

    @InterfaceC4629ooOoO0
    public static final long OooOooo(long j, short s) {
        return OooOO0o(j - OooOO0o(((long) s) & 65535));
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final CD Oooo(long j, long j2) {
        return JD.OoooOOo(j, j2);
    }

    @InterfaceC4629ooOoO0
    public static final short Oooo0(long j, short s) {
        return MD.OooOO0o((short) C1392cD.OooO00o(j, OooOO0o(((long) s) & 65535)));
    }

    @InterfaceC4629ooOoO0
    public static final byte Oooo000(long j, byte b) {
        return C1605fD.OooOO0o((byte) C1392cD.OooO00o(j, OooOO0o(((long) b) & 255)));
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo00O(long j, long j2) {
        return C1392cD.OooO00o(j, j2);
    }

    @InterfaceC4629ooOoO0
    public static final int Oooo00o(long j, int i) {
        return C4948pD.OooOO0o((int) C1392cD.OooO00o(j, OooOO0o(((long) i) & 4294967295L)));
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo0O0(long j, long j2) {
        return OooOO0o(j | j2);
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo0OO(long j, byte b) {
        return OooOO0o(j + OooOO0o(((long) b) & 255));
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo0o(long j, int i) {
        return OooOO0o(j + OooOO0o(((long) i) & 4294967295L));
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo0o0(long j, long j2) {
        return OooOO0o(j + j2);
    }

    @InterfaceC4629ooOoO0
    public static final long Oooo0oO(long j, short s) {
        return OooOO0o(j + OooOO0o(((long) s) & 65535));
    }

    @InterfaceC4629ooOoO0
    public static final CD Oooo0oo(long j, long j2) {
        return new CD(j, j2, null);
    }

    @InterfaceC4629ooOoO0
    public static final long OoooO(long j, short s) {
        return C1392cD.OooO00o(j, OooOO0o(((long) s) & 65535));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooO0(long j, long j2) {
        return C5340vE.OooO(j, j2);
    }

    @InterfaceC4629ooOoO0
    public static final long OoooO00(long j, byte b) {
        return C1392cD.OooO00o(j, OooOO0o(((long) b) & 255));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooO0O(long j, int i) {
        return C1392cD.OooO00o(j, OooOO0o(((long) i) & 4294967295L));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooOO0(long j, int i) {
        return OooOO0o(j << i);
    }

    @InterfaceC4629ooOoO0
    public static final long OoooOOO(long j, byte b) {
        return OooOO0o(j * OooOO0o(((long) b) & 255));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooOOo(long j, long j2) {
        return OooOO0o(j * j2);
    }

    @InterfaceC4629ooOoO0
    public static final long OoooOo0(long j, int i) {
        return OooOO0o(j * OooOO0o(((long) i) & 4294967295L));
    }

    @InterfaceC4629ooOoO0
    public static final long OoooOoO(long j, short s) {
        return OooOO0o(j * OooOO0o(((long) s) & 65535));
    }

    @InterfaceC4629ooOoO0
    public static final byte OoooOoo(long j) {
        return (byte) j;
    }

    @InterfaceC4629ooOoO0
    public static final double Ooooo00(long j) {
        return C5340vE.OooOO0(j);
    }

    @InterfaceC4629ooOoO0
    public static final float Ooooo0o(long j) {
        return (float) C5340vE.OooOO0(j);
    }

    @InterfaceC4629ooOoO0
    public static final int OooooO0(long j) {
        return (int) j;
    }

    @InterfaceC4629ooOoO0
    public static final short OooooOo(long j) {
        return (short) j;
    }

    @InterfaceC4629ooOoO0
    public static final byte Oooooo(long j) {
        return C1605fD.OooOO0o((byte) j);
    }

    @InterfaceC1993ka
    public static String Oooooo0(long j) {
        return C5340vE.OooOO0O(j);
    }

    @InterfaceC4629ooOoO0
    public static final int OoooooO(long j) {
        return C4948pD.OooOO0o((int) j);
    }

    @InterfaceC4629ooOoO0
    public static final long o000oOoO(long j, int i) {
        return OooOO0o(j >>> i);
    }

    @InterfaceC4629ooOoO0
    public static final long o00O0O(long j, long j2) {
        return OooOO0o(j ^ j2);
    }

    @InterfaceC4629ooOoO0
    public static final short o0OoOo0(long j) {
        return MD.OooOO0o((short) j);
    }

    @InterfaceC4629ooOoO0
    public final int OooO0o(long j) {
        return C5340vE.OooO0oO(ooOO(), j);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C5399wD c5399wD) {
        return C5340vE.OooO0oO(ooOO(), c5399wD.ooOO());
    }

    public boolean equals(Object obj) {
        return OooOOo(this.OooOOoo, obj);
    }

    public int hashCode() {
        return OooOoO0(this.OooOOoo);
    }

    public final /* synthetic */ long ooOO() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public String toString() {
        return Oooooo0(this.OooOOoo);
    }

    @InterfaceC4719oooO000o
    @InterfaceC5299ui
    public static long OooOO0o(long j) {
        return j;
    }

    @InterfaceC4629ooOoO0
    public static final long OooooOO(long j) {
        return j;
    }

    @InterfaceC4629ooOoO0
    public static final long Ooooooo(long j) {
        return j;
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo() {
    }
}
