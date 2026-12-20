package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0OoO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2818o0OoO0o0 {
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    public static final <T> T OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo) throws InterruptedException {
        AbstractC3818oOoO abstractC3818oOoOOooO00o;
        C4335oo0o0ooO c4335oo0o0ooO;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo = (InterfaceC3294oO0O0ooo) interfaceC3333oO0OoO.OooO0O0(InterfaceC3294oO0O0ooo.OooO);
        if (interfaceC3294oO0O0ooo == null) {
            abstractC3818oOoOOooO00o = Zy.OooO00o.OooO0O0();
            c4335oo0o0ooO = C4335oo0o0ooO.OooOOoo;
            interfaceC3333oO0OoO = interfaceC3333oO0OoO.OoooOO0(abstractC3818oOoOOooO00o);
        } else {
            AbstractC3818oOoO abstractC3818oOoO = interfaceC3294oO0O0ooo instanceof AbstractC3818oOoO ? (AbstractC3818oOoO) interfaceC3294oO0O0ooo : null;
            if (abstractC3818oOoO == null) {
                abstractC3818oOoOOooO00o = Zy.OooO00o.OooO00o();
            } else {
                AbstractC3818oOoO abstractC3818oOoO2 = abstractC3818oOoO.o000Ooo() ? abstractC3818oOoO : null;
                if (abstractC3818oOoO2 == null) {
                    abstractC3818oOoOOooO00o = Zy.OooO00o.OooO00o();
                } else {
                    abstractC3818oOoOOooO00o = abstractC3818oOoO2;
                }
            }
            c4335oo0o0ooO = C4335oo0o0ooO.OooOOoo;
        }
        C2769o0OOoo0o c2769o0OOoo0o = new C2769o0OOoo0o(C3344oO0Ooo0.OooO0o0(c4335oo0o0ooO, interfaceC3333oO0OoO), threadCurrentThread, abstractC3818oOoOOooO00o);
        c2769o0OOoo0o.o000Oo0O(EnumC3371oO0o0OO0.DEFAULT, c2769o0OOoo0o, interfaceC4244oo0OO0oo);
        return (T) c2769o0OOoo0o.o000Oo0o();
    }

    public static /* synthetic */ Object OooO0O0(InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        return C2816o0OoO0Oo.OooO0o(interfaceC3333oO0OoO, interfaceC4244oo0OO0oo);
    }
}
