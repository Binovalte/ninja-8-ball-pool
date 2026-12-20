package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.5")
@InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
public final class CD extends AD implements InterfaceC3096o0ooo00O<C5399wD>, InterfaceC2197nc<C5399wD> {

    @InterfaceC1993ka
    public static final OooO00o OooOo0o = new OooO00o(null);

    @InterfaceC1993ka
    public static final CD OooOo = new CD(-1, 0, null);

    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final CD OooO00o() {
            return CD.OooOo;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public CD(long j, long j2) {
        super(j, j2, 1L, null);
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooOO0o(((C5399wD) comparable).ooOO());
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ Comparable OooO0O0() {
        return C5399wD.OooO0Oo(OooOOOo());
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ Comparable OooO0o0() {
        return C5399wD.OooO0Oo(OooOOO0());
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O
    public /* bridge */ /* synthetic */ Comparable OooO0oO() {
        return C5399wD.OooO0Oo(OooOOOO());
    }

    public boolean OooOO0o(long j) {
        return Long.compare(OooO0oo() ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE) <= 0 && Long.compare(j ^ Long.MIN_VALUE, OooO() ^ Long.MIN_VALUE) <= 0;
    }

    public long OooOOO0() {
        if (OooO() != -1) {
            return C5399wD.OooOO0o(OooO() + C5399wD.OooOO0o(((long) 1) & 4294967295L));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString());
    }

    public long OooOOOO() {
        return OooO();
    }

    public long OooOOOo() {
        return OooO0oo();
    }

    @Override // com.ninja.engine.AD
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof CD) {
            if (!isEmpty() || !((CD) obj).isEmpty()) {
                CD cd = (CD) obj;
                if (OooO0oo() != cd.OooO0oo() || OooO() != cd.OooO()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.ninja.engine.AD
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return ((int) C5399wD.OooOO0o(OooO() ^ C5399wD.OooOO0o(OooO() >>> 32))) + (((int) C5399wD.OooOO0o(OooO0oo() ^ C5399wD.OooOO0o(OooO0oo() >>> 32))) * 31);
    }

    @Override // com.ninja.engine.AD, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return Long.compare(OooO0oo() ^ Long.MIN_VALUE, OooO() ^ Long.MIN_VALUE) > 0;
    }

    @Override // com.ninja.engine.AD
    @InterfaceC1993ka
    public String toString() {
        return ((Object) C5399wD.Oooooo0(OooO0oo())) + ".." + ((Object) C5399wD.Oooooo0(OooO()));
    }

    public /* synthetic */ CD(long j, long j2, C3469oOO000oo c3469oOO000oo) {
        this(j, j2);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC3495oOO0O0o(message = "Can throw an exception when it's impossible to represent the value with ULong type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    public static /* synthetic */ void OooOOO() {
    }
}
