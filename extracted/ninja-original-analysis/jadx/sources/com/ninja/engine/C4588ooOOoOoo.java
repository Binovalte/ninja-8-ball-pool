package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4588ooOOoOoo extends OooOo {

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);

    @InterfaceC1993ka
    public final String OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoOoo$OooO00o */
    public static final class OooO00o implements InterfaceC3333oO0OoO.OooO0OO<C4588ooOOoOoo> {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C4588ooOOoOoo(@InterfaceC1993ka String str) {
        super(OooOo0);
        this.OooOo00 = str;
    }

    public static /* synthetic */ C4588ooOOoOoo o0000Oo(C4588ooOOoOoo c4588ooOOoOoo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c4588ooOOoOoo.OooOo00;
        }
        return c4588ooOOoOoo.o0000Oo0(str);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4588ooOOoOoo) && C4897ooooo0.OooO0oO(this.OooOo00, ((C4588ooOOoOoo) obj).OooOo00);
    }

    public int hashCode() {
        return this.OooOo00.hashCode();
    }

    @InterfaceC1993ka
    public final String o0000OOo() {
        return this.OooOo00;
    }

    @InterfaceC1993ka
    public final C4588ooOOoOoo o0000Oo0(@InterfaceC1993ka String str) {
        return new C4588ooOOoOoo(str);
    }

    @InterfaceC1993ka
    public final String o0000OoO() {
        return this.OooOo00;
    }

    @InterfaceC1993ka
    public String toString() {
        return "CoroutineName(" + this.OooOo00 + ')';
    }
}
