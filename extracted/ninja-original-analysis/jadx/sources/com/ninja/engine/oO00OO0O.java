package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class oO00OO0O {
    @InterfaceC1993ka
    public static final <T> InterfaceC4587ooOOoOoO<T> OooO00o(@InterfaceC0687Ja InterfaceC4709oooO interfaceC4709oooO) {
        return new oO0O0OOO(interfaceC4709oooO);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4587ooOOoOoO<T> OooO0O0(T t) {
        oO0O0OOO oo0o0ooo = new oO0O0OOO(null);
        oo0o0ooo.o0OO00O(t);
        return oo0o0ooo;
    }

    public static /* synthetic */ InterfaceC4587ooOOoOoO OooO0OO(InterfaceC4709oooO interfaceC4709oooO, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC4709oooO = null;
        }
        return OooO00o(interfaceC4709oooO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean OooO0Oo(@InterfaceC1993ka InterfaceC4587ooOOoOoO<T> interfaceC4587ooOOoOoO, @InterfaceC1993ka Object obj) {
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        return thOooO0o0 == null ? interfaceC4587ooOOoOoO.o0OO00O(obj) : interfaceC4587ooOOoOoO.OooOO0O(thOooO0o0);
    }
}
