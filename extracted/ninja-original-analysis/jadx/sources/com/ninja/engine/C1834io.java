package com.ninja.engine;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.savedstate.Recreator;

/* JADX INFO: renamed from: com.ninja.engine.io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1834io {

    @InterfaceC1993ka
    public static final OooO00o OooO0Oo = new OooO00o(null);

    @InterfaceC1993ka
    public final InterfaceC1909jo OooO00o;

    @InterfaceC1993ka
    public final androidx.savedstate.OooO00o OooO0O0;
    public boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.io$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final C1834io OooO00o(@InterfaceC1993ka InterfaceC1909jo interfaceC1909jo) {
            C4897ooooo0.OooOOOo(interfaceC1909jo, "owner");
            return new C1834io(interfaceC1909jo, null);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C1834io(InterfaceC1909jo interfaceC1909jo) {
        this.OooO00o = interfaceC1909jo;
        this.OooO0O0 = new androidx.savedstate.OooO00o();
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final C1834io OooO00o(@InterfaceC1993ka InterfaceC1909jo interfaceC1909jo) {
        return OooO0Oo.OooO00o(interfaceC1909jo);
    }

    @InterfaceC1993ka
    public final androidx.savedstate.OooO00o OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC5202t0
    public final void OooO0OO() {
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = this.OooO00o.OooO00o();
        if (abstractC0265OooO0ooOooO00o.OooO0O0() != AbstractC0265OooO0oo.OooO0O0.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        abstractC0265OooO0ooOooO00o.OooO00o(new Recreator(this.OooO00o));
        this.OooO0O0.OooO0oO(abstractC0265OooO0ooOooO00o);
        this.OooO0OO = true;
    }

    @InterfaceC5202t0
    public final void OooO0Oo(@InterfaceC0687Ja Bundle bundle) {
        if (!this.OooO0OO) {
            OooO0OO();
        }
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = this.OooO00o.OooO00o();
        if (!abstractC0265OooO0ooOooO00o.OooO0O0().OooO0Oo(AbstractC0265OooO0oo.OooO0O0.STARTED)) {
            this.OooO0O0.OooO0oo(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + abstractC0265OooO0ooOooO00o.OooO0O0()).toString());
    }

    @InterfaceC5202t0
    public final void OooO0o0(@InterfaceC1993ka Bundle bundle) {
        C4897ooooo0.OooOOOo(bundle, "outBundle");
        this.OooO0O0.OooO(bundle);
    }

    public /* synthetic */ C1834io(InterfaceC1909jo interfaceC1909jo, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC1909jo);
    }
}
