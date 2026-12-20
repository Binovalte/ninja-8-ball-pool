package com.ninja.engine;

import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;

/* JADX INFO: loaded from: classes.dex */
public final class O0O0000 {
    @InterfaceC1993ka
    public static final O0O0 OooO00o(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        C4897ooooo0.OooOOOo(abstractC0265OooO0oo, "<this>");
        do {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = (LifecycleCoroutineScopeImpl) abstractC0265OooO0oo.OooO0OO().get();
            if (lifecycleCoroutineScopeImpl2 != null) {
                return lifecycleCoroutineScopeImpl2;
            }
            lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(abstractC0265OooO0oo, Lw.OooO0OO(null, 1, null).OoooOO0(C3564oOOO00Oo.OooO0o0().o0000o0O()));
        } while (!O0O000.OooO00o(abstractC0265OooO0oo.OooO0OO(), null, lifecycleCoroutineScopeImpl));
        lifecycleCoroutineScopeImpl.OooOO0();
        return lifecycleCoroutineScopeImpl;
    }
}
