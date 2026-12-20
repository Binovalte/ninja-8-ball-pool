package com.ninja.engine;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.iv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1840iv extends AbstractC0913OoooO0<C1716gv<?>> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO00o = AtomicReferenceFieldUpdater.newUpdater(C1840iv.class, Object.class, "_state");

    @InterfaceC1993ka
    volatile /* synthetic */ Object _state = null;

    @Override // com.ninja.engine.AbstractC0913OoooO0
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1993ka C1716gv<?> c1716gv) {
        if (this._state != null) {
            return false;
        }
        this._state = C1784hv.OooO00o;
        return true;
    }

    @InterfaceC0687Ja
    public final Object OooO0Oo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        if (!C0902Oooo0o.OooO00o(OooO00o, this, C1784hv.OooO00o, c2897o0o00o0)) {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            c2897o0o00o0.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
        }
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : C1736hE.OooO00o;
    }

    public final void OooO0o() {
        while (true) {
            Object obj = this._state;
            if (obj == null || obj == C1784hv.OooO0O0) {
                return;
            }
            if (obj == C1784hv.OooO00o) {
                if (C0902Oooo0o.OooO00o(OooO00o, this, obj, C1784hv.OooO0O0)) {
                    return;
                }
            } else if (C0902Oooo0o.OooO00o(OooO00o, this, obj, C1784hv.OooO00o)) {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                ((C2897o0o00o0) obj).OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
                return;
            }
        }
    }

    @Override // com.ninja.engine.AbstractC0913OoooO0
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public InterfaceC3787oOo00OOO<C1736hE>[] OooO0O0(@InterfaceC1993ka C1716gv<?> c1716gv) {
        this._state = null;
        return C0914OoooO00.OooO00o;
    }

    public final boolean OooO0oO() {
        Object andSet = OooO00o.getAndSet(this, C1784hv.OooO00o);
        C4897ooooo0.OooOOO0(andSet);
        return andSet == C1784hv.OooO0O0;
    }
}
