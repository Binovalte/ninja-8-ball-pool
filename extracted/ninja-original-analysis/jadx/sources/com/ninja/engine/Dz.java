package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.9")
@InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
public interface Dz {

    @InterfaceC1993ka
    public static final OooO00o OooO00o = OooO00o.OooO00o;

    public static final class OooO00o {
        public static final /* synthetic */ OooO00o OooO00o = new OooO00o();
    }

    public static final class OooO0O0 implements OooO0OO {

        @InterfaceC1993ka
        public static final OooO0O0 OooO0O0 = new OooO0O0();

        @InterfaceC4818oooOoo0O
        @InterfaceC5048qt(version = "1.9")
        @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
        public static final class OooO00o implements InterfaceC3346oO0Ooo0o {
            public final long OooOOoo;

            public /* synthetic */ OooO00o(long j) {
                this.OooOOoo = j;
            }

            public static final /* synthetic */ OooO00o OooO0o(long j) {
                return new OooO00o(j);
            }

            public static final int OooO0oo(long j, long j2) {
                return C3664oOOo00o0.OooOO0o(OooOOo(j, j2), C3664oOOo00o0.OooOo00.OoooOOO());
            }

            public static int OooOO0(long j, @InterfaceC1993ka InterfaceC3346oO0Ooo0o interfaceC3346oO0Ooo0o) {
                C4897ooooo0.OooOOOo(interfaceC3346oO0Ooo0o, "other");
                return OooO0o(j).compareTo(interfaceC3346oO0Ooo0o);
            }

            public static long OooOO0o(long j) {
                return S6.OooO0O0.OooO0Oo(j);
            }

            public static final boolean OooOOO(long j, long j2) {
                return j == j2;
            }

            public static boolean OooOOO0(long j, Object obj) {
                return (obj instanceof OooO00o) && j == ((OooO00o) obj).OooOoO0();
            }

            public static boolean OooOOOO(long j) {
                return C3664oOOo00o0.OooooOO(OooOO0o(j));
            }

            public static boolean OooOOOo(long j) {
                return !C3664oOOo00o0.OooooOO(OooOO0o(j));
            }

            public static final long OooOOo(long j, long j2) {
                return S6.OooO0O0.OooO0OO(j, j2);
            }

            public static int OooOOo0(long j) {
                return C4038oo00000.OooO00o(j);
            }

            public static String OooOo(long j) {
                return "ValueTimeMark(reading=" + j + ')';
            }

            public static long OooOo0(long j, @InterfaceC1993ka InterfaceC3346oO0Ooo0o interfaceC3346oO0Ooo0o) {
                C4897ooooo0.OooOOOo(interfaceC3346oO0Ooo0o, "other");
                if (interfaceC3346oO0Ooo0o instanceof OooO00o) {
                    return OooOOo(j, ((OooO00o) interfaceC3346oO0Ooo0o).OooOoO0());
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) OooOo(j)) + " and " + interfaceC3346oO0Ooo0o);
            }

            public static long OooOo00(long j, long j2) {
                return S6.OooO0O0.OooO0O0(j, C3664oOOo00o0.o0Oo0oo(j2));
            }

            public static long OooOo0o(long j, long j2) {
                return S6.OooO0O0.OooO0O0(j, j2);
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
            public int compareTo(@InterfaceC1993ka InterfaceC3346oO0Ooo0o interfaceC3346oO0Ooo0o) {
                return InterfaceC3346oO0Ooo0o.OooO00o.OooO00o(this, interfaceC3346oO0Ooo0o);
            }

            @Override // com.ninja.engine.InterfaceC3346oO0Ooo0o, com.ninja.engine.InterfaceC5578yz
            public /* bridge */ /* synthetic */ InterfaceC3346oO0Ooo0o OooO00o(long j) {
                return OooO0o(OooOOoo(j));
            }

            @Override // com.ninja.engine.InterfaceC3346oO0Ooo0o, com.ninja.engine.InterfaceC5578yz
            public /* bridge */ /* synthetic */ InterfaceC3346oO0Ooo0o OooO0O0(long j) {
                return OooO0o(OooOo0O(j));
            }

            @Override // com.ninja.engine.InterfaceC5578yz
            public boolean OooO0OO() {
                return OooOOOo(this.OooOOoo);
            }

            @Override // com.ninja.engine.InterfaceC5578yz
            public long OooO0Oo() {
                return OooOO0o(this.OooOOoo);
            }

            @Override // com.ninja.engine.InterfaceC5578yz
            public boolean OooO0o0() {
                return OooOOOO(this.OooOOoo);
            }

            @Override // com.ninja.engine.InterfaceC3346oO0Ooo0o
            public long OooO0oO(@InterfaceC1993ka InterfaceC3346oO0Ooo0o interfaceC3346oO0Ooo0o) {
                C4897ooooo0.OooOOOo(interfaceC3346oO0Ooo0o, "other");
                return OooOo0(this.OooOOoo, interfaceC3346oO0Ooo0o);
            }

            public long OooOOoo(long j) {
                return OooOo00(this.OooOOoo, j);
            }

            public long OooOo0O(long j) {
                return OooOo0o(this.OooOOoo, j);
            }

            public final /* synthetic */ long OooOoO0() {
                return this.OooOOoo;
            }

            @Override // com.ninja.engine.InterfaceC3346oO0Ooo0o
            public boolean equals(Object obj) {
                return OooOOO0(this.OooOOoo, obj);
            }

            @Override // com.ninja.engine.InterfaceC3346oO0Ooo0o
            public int hashCode() {
                return OooOOo0(this.OooOOoo);
            }

            public String toString() {
                return OooOo(this.OooOOoo);
            }

            @Override // com.ninja.engine.InterfaceC5578yz
            public /* bridge */ /* synthetic */ InterfaceC5578yz OooO00o(long j) {
                return OooO0o(OooOOoo(j));
            }

            @Override // com.ninja.engine.InterfaceC5578yz
            public /* bridge */ /* synthetic */ InterfaceC5578yz OooO0O0(long j) {
                return OooO0o(OooOo0O(j));
            }

            public static long OooOO0O(long j) {
                return j;
            }
        }

        @Override // com.ninja.engine.Dz.OooO0OO, com.ninja.engine.Dz
        public /* bridge */ /* synthetic */ InterfaceC3346oO0Ooo0o OooO00o() {
            return OooO00o.OooO0o(OooO0O0());
        }

        public long OooO0O0() {
            return S6.OooO0O0.OooO0o0();
        }

        @InterfaceC1993ka
        public String toString() {
            return S6.OooO0O0.toString();
        }

        @Override // com.ninja.engine.Dz
        public /* bridge */ /* synthetic */ InterfaceC5578yz OooO00o() {
            return OooO00o.OooO0o(OooO0O0());
        }
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    public interface OooO0OO extends Dz {
        @Override // com.ninja.engine.Dz
        @InterfaceC1993ka
        InterfaceC3346oO0Ooo0o OooO00o();
    }

    @InterfaceC1993ka
    InterfaceC5578yz OooO00o();
}
