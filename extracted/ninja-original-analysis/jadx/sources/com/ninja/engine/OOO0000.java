package com.ninja.engine;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class OOO0000<E> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO00o = AtomicReferenceFieldUpdater.newUpdater(OOO0000.class, Object.class, "_cur");

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _cur;

    public OOO0000(boolean z) {
        this._cur = new C3768oOo00000(8, z);
    }

    public final boolean OooO00o(@InterfaceC1993ka E e) {
        while (true) {
            C3768oOo00000 c3768oOo00000 = (C3768oOo00000) this._cur;
            int iOooO00o = c3768oOo00000.OooO00o(e);
            if (iOooO00o == 0) {
                return true;
            }
            if (iOooO00o == 1) {
                C0902Oooo0o.OooO00o(OooO00o, this, c3768oOo00000, c3768oOo00000.OooOO0O());
            } else if (iOooO00o == 2) {
                return false;
            }
        }
    }

    public final void OooO0O0() {
        while (true) {
            C3768oOo00000 c3768oOo00000 = (C3768oOo00000) this._cur;
            if (c3768oOo00000.OooO0Oo()) {
                return;
            } else {
                C0902Oooo0o.OooO00o(OooO00o, this, c3768oOo00000, c3768oOo00000.OooOO0O());
            }
        }
    }

    public final int OooO0OO() {
        return ((C3768oOo00000) this._cur).OooO0o();
    }

    public final boolean OooO0Oo() {
        return ((C3768oOo00000) this._cur).OooO0oO();
    }

    @InterfaceC1993ka
    public final <R> List<R> OooO0o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, ? extends R> interfaceC4234oo0OO00) {
        return ((C3768oOo00000) this._cur).OooO(interfaceC4234oo0OO00);
    }

    public final boolean OooO0o0() {
        return ((C3768oOo00000) this._cur).OooO0oo();
    }

    @InterfaceC0687Ja
    public final E OooO0oO() {
        while (true) {
            C3768oOo00000 c3768oOo00000 = (C3768oOo00000) this._cur;
            E e = (E) c3768oOo00000.OooOO0o();
            if (e != C3768oOo00000.OooOo00) {
                return e;
            }
            C0902Oooo0o.OooO00o(OooO00o, this, c3768oOo00000, c3768oOo00000.OooOO0O());
        }
    }
}
