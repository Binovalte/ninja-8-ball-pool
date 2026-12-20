package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Xp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1179Xp<E> extends AbstractC1137Vp {
    public final E OooOo0O;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC2898o0o00o00<C1736hE> OooOo0o;

    /* JADX WARN: Multi-variable type inference failed */
    public C1179Xp(E e, @InterfaceC1993ka InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
        this.OooOo0O = e;
        this.OooOo0o = interfaceC2898o0o00o00;
    }

    @Override // com.ninja.engine.AbstractC1137Vp
    public void o0000O() {
        this.OooOo0o.o00oO0O(C2899o0o00o0O.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC1137Vp
    public void o0000OO(@InterfaceC1993ka C3082o0ooOO0O<?> c3082o0ooOO0O) {
        InterfaceC2898o0o00o00<C1736hE> interfaceC2898o0o00o00 = this.OooOo0o;
        C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
        interfaceC2898o0o00o00.OooOo0O(C1241Zm.OooO0O0(C1301an.OooO00o(c3082o0ooOO0O.o0000o0())));
    }

    @Override // com.ninja.engine.AbstractC1137Vp
    public E o0000OO0() {
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.AbstractC1137Vp
    @InterfaceC0687Ja
    public C1514dx o0000OOO(@InterfaceC0687Ja OoO00.C0856OooO0Oo c0856OooO0Oo) {
        if (this.OooOo0o.OooOOOo(C1736hE.OooO00o, c0856OooO0Oo != null ? c0856OooO0Oo.OooO0OO : null) == null) {
            return null;
        }
        if (c0856OooO0Oo != null) {
            c0856OooO0Oo.OooO0Oo();
        }
        return C2899o0o00o0O.OooO0Oo;
    }

    @Override // com.ninja.engine.OoO00
    @InterfaceC1993ka
    public String toString() {
        return C3453oO0oooo0.OooO00o(this) + '@' + C3453oO0oooo0.OooO0O0(this) + '(' + o0000OO0() + ')';
    }
}
