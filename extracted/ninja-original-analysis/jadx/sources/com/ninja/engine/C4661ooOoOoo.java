package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4661ooOoOoo extends C4660ooOoOoOo implements InterfaceC3096o0ooo00O<Integer>, InterfaceC2197nc<Integer> {

    @InterfaceC1993ka
    public static final OooO00o OooOo0o = new OooO00o(null);

    @InterfaceC1993ka
    public static final C4661ooOoOoo OooOo = new C4661ooOoOoo(1, 0);

    /* JADX INFO: renamed from: com.ninja.engine.ooOoOoo$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final C4661ooOoOoo OooO00o() {
            return C4661ooOoOoo.OooOo;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C4661ooOoOoo(int i, int i2) {
        super(i, i2, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooOOO0(((Number) comparable).intValue());
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOO, reason: merged with bridge method [inline-methods] */
    public Integer OooO0o0() {
        if (OooO() != Integer.MAX_VALUE) {
            return Integer.valueOf(OooO() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString());
    }

    public boolean OooOOO0(int i) {
        return OooO0oo() <= i && i <= OooO();
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public Integer OooO0oO() {
        return Integer.valueOf(OooO());
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOo0, reason: merged with bridge method [inline-methods] */
    public Integer OooO0O0() {
        return Integer.valueOf(OooO0oo());
    }

    @Override // com.ninja.engine.C4660ooOoOoOo
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C4661ooOoOoo) {
            if (!isEmpty() || !((C4661ooOoOoo) obj).isEmpty()) {
                C4661ooOoOoo c4661ooOoOoo = (C4661ooOoOoo) obj;
                if (OooO0oo() != c4661ooOoOoo.OooO0oo() || OooO() != c4661ooOoOoo.OooO()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.ninja.engine.C4660ooOoOoOo
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (OooO0oo() * 31) + OooO();
    }

    @Override // com.ninja.engine.C4660ooOoOoOo, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return OooO0oo() > OooO();
    }

    @Override // com.ninja.engine.C4660ooOoOoOo
    @InterfaceC1993ka
    public String toString() {
        return OooO0oo() + ".." + OooO();
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC3495oOO0O0o(message = "Can throw an exception when it's impossible to represent the value with Int type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    public static /* synthetic */ void OooOOOO() {
    }
}
