package com.ninja.engine;

import com.ninja.engine.AbstractC3309oO0OOOoo;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oO0OOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3309oO0OOOoo<N extends AbstractC3309oO0OOOoo<N>> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO00o = AtomicReferenceFieldUpdater.newUpdater(AbstractC3309oO0OOOoo.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO0O0 = AtomicReferenceFieldUpdater.newUpdater(AbstractC3309oO0OOOoo.class, Object.class, "_prev");

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _next = null;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _prev;

    public AbstractC3309oO0OOOoo(@InterfaceC0687Ja N n) {
        this._prev = n;
    }

    public final boolean OooO() {
        return OooO0Oo() == null;
    }

    public final void OooO0O0() {
        OooO0O0.lazySet(this, null);
    }

    public final N OooO0OO() {
        N n = (N) OooO0o();
        while (n != null && n.OooO0oO()) {
            n = (N) n._prev;
        }
        return n;
    }

    @InterfaceC0687Ja
    public final N OooO0Oo() {
        Object objOooO0o0 = OooO0o0();
        if (objOooO0o0 == C3218oO00o0.OooO0O0) {
            return null;
        }
        return (N) objOooO0o0;
    }

    @InterfaceC0687Ja
    public final N OooO0o() {
        return (N) this._prev;
    }

    public final Object OooO0o0() {
        return this._next;
    }

    public abstract boolean OooO0oO();

    public final N OooO0oo() {
        N n = (N) OooO0Oo();
        while (true) {
            C4897ooooo0.OooOOO0(n);
            if (!n.OooO0oO()) {
                return n;
            }
            n = (N) n.OooO0Oo();
        }
    }

    public final boolean OooOO0() {
        return C0902Oooo0o.OooO00o(OooO00o, this, null, C3218oO00o0.OooO0O0);
    }

    @InterfaceC0687Ja
    public final N OooOO0O(@InterfaceC1993ka InterfaceC4236oo0OO00o interfaceC4236oo0OO00o) {
        Object objOooO0o0 = OooO0o0();
        if (objOooO0o0 != C3218oO00o0.OooO0O0) {
            return (N) objOooO0o0;
        }
        interfaceC4236oo0OO00o.OooOO0O();
        throw new O000000O();
    }

    public final void OooOO0o() {
        while (true) {
            AbstractC3309oO0OOOoo abstractC3309oO0OOOooOooO0OO = OooO0OO();
            AbstractC3309oO0OOOoo abstractC3309oO0OOOooOooO0oo = OooO0oo();
            abstractC3309oO0OOOooOooO0oo._prev = abstractC3309oO0OOOooOooO0OO;
            if (abstractC3309oO0OOOooOooO0OO != null) {
                abstractC3309oO0OOOooOooO0OO._next = abstractC3309oO0OOOooOooO0oo;
            }
            if (!abstractC3309oO0OOOooOooO0oo.OooO0oO() && (abstractC3309oO0OOOooOooO0OO == null || !abstractC3309oO0OOOooOooO0OO.OooO0oO())) {
                return;
            }
        }
    }

    public final boolean OooOOO0(@InterfaceC1993ka N n) {
        return C0902Oooo0o.OooO00o(OooO00o, this, null, n);
    }
}
