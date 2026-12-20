package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.vD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.5")
@InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
public final class C5339vD extends C5215tD implements InterfaceC3096o0ooo00O<C4948pD>, InterfaceC2197nc<C4948pD> {

    @InterfaceC1993ka
    public static final C5339vD OooOo;

    @InterfaceC1993ka
    public static final OooO00o OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.vD$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final C5339vD OooO00o() {
            return C5339vD.OooOo;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    static {
        C3469oOO000oo c3469oOO000oo = null;
        OooOo0o = new OooO00o(c3469oOO000oo);
        OooOo = new C5339vD(-1, 0, c3469oOO000oo);
    }

    public C5339vD(int i, int i2) {
        super(i, i2, 1, null);
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooOO0o(((C4948pD) comparable).ooOO());
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ Comparable OooO0O0() {
        return C4948pD.OooO0Oo(OooOOOo());
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ Comparable OooO0o0() {
        return C4948pD.OooO0Oo(OooOOO0());
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O
    public /* bridge */ /* synthetic */ Comparable OooO0oO() {
        return C4948pD.OooO0Oo(OooOOOO());
    }

    public boolean OooOO0o(int i) {
        return Integer.compare(OooO0oo() ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE) <= 0 && Integer.compare(i ^ Integer.MIN_VALUE, OooO() ^ Integer.MIN_VALUE) <= 0;
    }

    public int OooOOO0() {
        if (OooO() != -1) {
            return C4948pD.OooOO0o(OooO() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString());
    }

    public int OooOOOO() {
        return OooO();
    }

    public int OooOOOo() {
        return OooO0oo();
    }

    @Override // com.ninja.engine.C5215tD
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C5339vD) {
            if (!isEmpty() || !((C5339vD) obj).isEmpty()) {
                C5339vD c5339vD = (C5339vD) obj;
                if (OooO0oo() != c5339vD.OooO0oo() || OooO() != c5339vD.OooO()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.ninja.engine.C5215tD
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (OooO0oo() * 31) + OooO();
    }

    @Override // com.ninja.engine.C5215tD, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return Integer.compare(OooO0oo() ^ Integer.MIN_VALUE, OooO() ^ Integer.MIN_VALUE) > 0;
    }

    @Override // com.ninja.engine.C5215tD
    @InterfaceC1993ka
    public String toString() {
        return ((Object) C4948pD.Oooooo0(OooO0oo())) + ".." + ((Object) C4948pD.Oooooo0(OooO()));
    }

    public /* synthetic */ C5339vD(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this(i, i2);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC3495oOO0O0o(message = "Can throw an exception when it's impossible to represent the value with UInt type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    public static /* synthetic */ void OooOOO() {
    }
}
