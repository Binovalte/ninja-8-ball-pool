package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public final class S6 implements Dz.OooO0OO {

    @InterfaceC1993ka
    public static final S6 OooO0O0 = new S6();
    public static final long OooO0OO = System.nanoTime();

    private final long OooO0o() {
        return System.nanoTime() - OooO0OO;
    }

    @Override // com.ninja.engine.Dz.OooO0OO, com.ninja.engine.Dz
    public /* bridge */ /* synthetic */ InterfaceC3346oO0Ooo0o OooO00o() {
        return Dz.OooO0O0.OooO00o.OooO0o(OooO0o0());
    }

    public final long OooO0O0(long j, long j2) {
        return Dz.OooO0O0.OooO00o.OooOO0O(C3704oOOoO0o0.OooO0Oo(j, EnumC3670oOOo0O0O.NANOSECONDS, j2));
    }

    public final long OooO0OO(long j, long j2) {
        return C3704oOOoO0o0.OooO0oo(j, j2, EnumC3670oOOo0O0O.NANOSECONDS);
    }

    public final long OooO0Oo(long j) {
        return C3704oOOoO0o0.OooO0o(OooO0o(), j, EnumC3670oOOo0O0O.NANOSECONDS);
    }

    public long OooO0o0() {
        return Dz.OooO0O0.OooO00o.OooOO0O(OooO0o());
    }

    @InterfaceC1993ka
    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    @Override // com.ninja.engine.Dz
    public /* bridge */ /* synthetic */ InterfaceC5578yz OooO00o() {
        return Dz.OooO0O0.OooO00o.OooO0o(OooO0o0());
    }
}
