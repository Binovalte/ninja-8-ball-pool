package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3021o0oOooOO {
    @InterfaceC1993ka
    public static final <T> AbstractC2948o0o0Ooo0<T> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        AbstractC2948o0o0Ooo0<T> abstractC2948o0o0Ooo0 = interfaceC4066oo000oO instanceof AbstractC2948o0o0Ooo0 ? (AbstractC2948o0o0Ooo0) interfaceC4066oo000oO : null;
        if (abstractC2948o0o0Ooo0 == null) {
            return new C2964o0oOOoo(interfaceC4066oo000oO, null, 0, null, 14, null);
        }
        return abstractC2948o0o0Ooo0;
    }

    @InterfaceC0687Ja
    public static final <T, V> Object OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, V v, @InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super V, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoO, obj);
        try {
            Object objOoooo00 = ((InterfaceC4244oo0OO0oo) YB.OooOOo0(interfaceC4244oo0OO0oo, 2)).Ooooo00(v, new C0643Hu(interfaceC3787oOo00OOO, interfaceC3333oO0OoO));
            Xy.OooO00o(interfaceC3333oO0OoO, objOooO0OO);
            if (objOoooo00 == C4721oooO00O0.OooOO0o()) {
                C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
            }
            return objOoooo00;
        } catch (Throwable th) {
            Xy.OooO00o(interfaceC3333oO0OoO, objOooO0OO);
            throw th;
        }
    }

    public static /* synthetic */ Object OooO0Oo(InterfaceC3333oO0OoO interfaceC3333oO0OoO, Object obj, Object obj2, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = Xy.OooO0O0(interfaceC3333oO0OoO);
        }
        return OooO0OO(interfaceC3333oO0OoO, obj, obj2, interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> InterfaceC4070oo000oo0<T> OooO0o0(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return interfaceC4070oo000oo0 instanceof C1244Zp ? true : interfaceC4070oo000oo0 instanceof C1753ha ? interfaceC4070oo000oo0 : new C1329bE(interfaceC4070oo000oo0, interfaceC3333oO0OoO);
    }
}
