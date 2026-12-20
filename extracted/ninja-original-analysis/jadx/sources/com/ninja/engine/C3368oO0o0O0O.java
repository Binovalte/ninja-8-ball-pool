package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3368oO0o0O0O {
    public static final Object OooO(InterfaceC3787oOo00OOO<? super InterfaceC3333oO0OoO> interfaceC3787oOo00OOO) {
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    @InterfaceC1993ka
    public static final InterfaceC3366oO0o0O0 OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        if (interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O) == null) {
            interfaceC3333oO0OoO = interfaceC3333oO0OoO.OoooOO0(C4778oooOOO00.OooO0OO(null, 1, null));
        }
        return new C3291oO0O0oOo(interfaceC3333oO0OoO);
    }

    @InterfaceC1993ka
    public static final InterfaceC3366oO0o0O0 OooO0O0() {
        return new C3291oO0O0oOo(Lw.OooO0OO(null, 1, null).OoooOO0(C3564oOOO00Oo.OooO0o0()));
    }

    public static final void OooO0OO(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka String str, @InterfaceC0687Ja Throwable th) {
        OooO0Oo(interfaceC3366oO0o0O0, C3842oOoOOO0o.OooO00o(str, th));
    }

    public static final void OooO0Oo(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja CancellationException cancellationException) {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3366oO0o0O0.getCoroutineContext().OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO != null) {
            interfaceC4709oooO.OooO0Oo(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC3366oO0o0O0).toString());
    }

    public static /* synthetic */ void OooO0o(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        OooO0Oo(interfaceC3366oO0o0O0, cancellationException);
    }

    public static /* synthetic */ void OooO0o0(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        OooO0OO(interfaceC3366oO0o0O0, str, th);
    }

    @InterfaceC0687Ja
    public static final <R> Object OooO0oO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        C0852Oo c0852Oo = new C0852Oo(interfaceC3787oOo00OOO.OooO(), interfaceC3787oOo00OOO);
        Object objOooO0o = C1464dE.OooO0o(c0852Oo, c0852Oo, interfaceC4244oo0OO0oo);
        if (objOooO0o == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooO0o;
    }

    @InterfaceC0687Ja
    public static final Object OooO0oo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super InterfaceC3333oO0OoO> interfaceC3787oOo00OOO) {
        return interfaceC3787oOo00OOO.OooO();
    }

    public static final void OooOO0(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
        C4775oooOO0oo.OooOoO(interfaceC3366oO0o0O0.getCoroutineContext());
    }

    public static final boolean OooOO0O(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3366oO0o0O0.getCoroutineContext().OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO != null) {
            return interfaceC4709oooO.OooO0o0();
        }
        return true;
    }

    @InterfaceC1993ka
    public static final InterfaceC3366oO0o0O0 OooOOO0(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return new C3291oO0O0oOo(interfaceC3366oO0o0O0.getCoroutineContext().OoooOO0(interfaceC3333oO0OoO));
    }

    public static /* synthetic */ void OooOO0o(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
    }
}
