package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO00o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3218oO00o0 {
    public static final int OooO00o = 16;

    @InterfaceC1993ka
    public static final C1514dx OooO0O0 = new C1514dx("CLOSED");

    @InterfaceC1993ka
    public static final <N extends AbstractC3309oO0OOOoo<N>> N OooO0O0(@InterfaceC1993ka N n) {
        while (true) {
            Object objOooO0o0 = n.OooO0o0();
            if (objOooO0o0 == OooO0O0) {
                return n;
            }
            AbstractC3309oO0OOOoo abstractC3309oO0OOOoo = (AbstractC3309oO0OOOoo) objOooO0o0;
            if (abstractC3309oO0OOOoo != null) {
                n = (N) abstractC3309oO0OOOoo;
            } else if (n.OooOO0()) {
                return n;
            }
        }
    }

    public static final <S extends AbstractC0506Cp<S>> Object OooO0OO(S s, long j, InterfaceC4244oo0OO0oo<? super Long, ? super S, ? extends S> interfaceC4244oo0OO0oo) {
        while (true) {
            if (s.OooOOOO() >= j && !s.OooO0oO()) {
                return C0527Dp.OooO0O0(s);
            }
            Object objOooO0o0 = s.OooO0o0();
            if (objOooO0o0 == OooO0O0) {
                return C0527Dp.OooO0O0(OooO0O0);
            }
            S sOoooo00 = (S) ((AbstractC3309oO0OOOoo) objOooO0o0);
            if (sOoooo00 == null) {
                sOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(s.OooOOOO() + 1), s);
                if (s.OooOOO0(sOoooo00)) {
                    if (s.OooO0oO()) {
                        s.OooOO0o();
                    }
                }
            }
            s = (Object) sOoooo00;
        }
    }

    public static /* synthetic */ void OooO0Oo() {
    }
}
