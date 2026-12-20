package com.ninja.engine;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3851oOoOOo0 {
    @InterfaceC1993ka
    public static final Executor OooO0O0(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo) {
        Executor executorO0000o0O;
        AbstractC3848oOoOOOoO abstractC3848oOoOOOoO = abstractC3343oO0Ooo instanceof AbstractC3848oOoOOOoO ? (AbstractC3848oOoOOOoO) abstractC3343oO0Ooo : null;
        return (abstractC3848oOoOOOoO == null || (executorO0000o0O = abstractC3848oOoOOOoO.o0000o0O()) == null) ? new ExecutorC3563oOOO00O(abstractC3343oO0Ooo) : executorO0000o0O;
    }

    @InterfaceC4821oooOooO0(name = InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO)
    @InterfaceC1993ka
    public static final AbstractC3343oO0Ooo OooO0OO(@InterfaceC1993ka Executor executor) {
        AbstractC3343oO0Ooo abstractC3343oO0Ooo;
        ExecutorC3563oOOO00O executorC3563oOOO00O = executor instanceof ExecutorC3563oOOO00O ? (ExecutorC3563oOOO00O) executor : null;
        return (executorC3563oOOO00O == null || (abstractC3343oO0Ooo = executorC3563oOOO00O.OooOOoo) == null) ? new C3976oOooOooO(executor) : abstractC3343oO0Ooo;
    }

    @InterfaceC4821oooOooO0(name = InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO)
    @InterfaceC1993ka
    public static final AbstractC3848oOoOOOoO OooO0Oo(@InterfaceC1993ka ExecutorService executorService) {
        return new C3976oOooOooO(executorService);
    }

    @InterfaceC3872oOoOo0O
    public static /* synthetic */ void OooO00o() {
    }
}
