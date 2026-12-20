package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oooo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4837oooo00o<E> extends C2947o0o0OoOo<E> implements InterfaceC2334o000o0O<E> {
    public C4837oooo00o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC2944o0o0OoO<E> interfaceC2944o0o0OoO, boolean z) {
        super(interfaceC3333oO0OoO, interfaceC2944o0o0OoO, false, z);
        o0000OO((InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O));
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public void o000O000(@InterfaceC0687Ja Throwable th) {
        InterfaceC2944o0o0OoO<E> interfaceC2944o0o0OoOO000Oo0o = o000Oo0o();
        CancellationException cancellationExceptionOooO00o = null;
        if (th != null) {
            cancellationExceptionOooO00o = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionOooO00o == null) {
                cancellationExceptionOooO00o = C3842oOoOOO0o.OooO00o(C3453oO0oooo0.OooO00o(this) + " was cancelled", th);
            }
        }
        interfaceC2944o0o0OoOO000Oo0o.OooO0Oo(cancellationExceptionOooO00o);
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public boolean o000OO(@InterfaceC1993ka Throwable th) {
        C3361oO0o0000.OooO0O0(OooO(), th);
        return true;
    }
}
