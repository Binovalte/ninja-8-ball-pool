package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3010o0oOoOOo extends C3007o0oOoOO implements InterfaceC3096o0ooo00O<Character>, InterfaceC2197nc<Character> {

    @InterfaceC1993ka
    public static final OooO00o OooOo0o = new OooO00o(null);

    @InterfaceC1993ka
    public static final C3010o0oOoOOo OooOo = new C3010o0oOoOOo(1, 0);

    /* JADX INFO: renamed from: com.ninja.engine.o0oOoOOo$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final C3010o0oOoOOo OooO00o() {
            return C3010o0oOoOOo.OooOo;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C3010o0oOoOOo(char c, char c2) {
        super(c, c2, 1);
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooOOO0(((Character) comparable).charValue());
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOO, reason: merged with bridge method [inline-methods] */
    public Character OooO0o0() {
        if (OooO() != 65535) {
            return Character.valueOf((char) (OooO() + 1));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString());
    }

    public boolean OooOOO0(char c) {
        return C4897ooooo0.OooOo00(OooO0oo(), c) <= 0 && C4897ooooo0.OooOo00(c, OooO()) <= 0;
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public Character OooO0oO() {
        return Character.valueOf(OooO());
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOo0, reason: merged with bridge method [inline-methods] */
    public Character OooO0O0() {
        return Character.valueOf(OooO0oo());
    }

    @Override // com.ninja.engine.C3007o0oOoOO
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C3010o0oOoOOo) {
            if (!isEmpty() || !((C3010o0oOoOOo) obj).isEmpty()) {
                C3010o0oOoOOo c3010o0oOoOOo = (C3010o0oOoOOo) obj;
                if (OooO0oo() != c3010o0oOoOOo.OooO0oo() || OooO() != c3010o0oOoOOo.OooO()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.ninja.engine.C3007o0oOoOO
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (OooO0oo() * 31) + OooO();
    }

    @Override // com.ninja.engine.C3007o0oOoOO, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return C4897ooooo0.OooOo00(OooO0oo(), OooO()) > 0;
    }

    @Override // com.ninja.engine.C3007o0oOoOO
    @InterfaceC1993ka
    public String toString() {
        return OooO0oo() + ".." + OooO();
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC3495oOO0O0o(message = "Can throw an exception when it's impossible to represent the value with Char type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    public static /* synthetic */ void OooOOOO() {
    }
}
