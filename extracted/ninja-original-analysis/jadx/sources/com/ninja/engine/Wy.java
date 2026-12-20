package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Wy {
    @InterfaceC1993ka
    public static final <T> Vy<T> OooO00o(@InterfaceC1993ka ThreadLocal<T> threadLocal, T t) {
        return new Yy(t, threadLocal);
    }

    public static /* synthetic */ Vy OooO0O0(ThreadLocal threadLocal, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = threadLocal.get();
        }
        return OooO00o(threadLocal, obj);
    }

    @InterfaceC0687Ja
    public static final Object OooO0OO(@InterfaceC1993ka ThreadLocal<?> threadLocal, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (interfaceC3787oOo00OOO.OooO().OooO0O0(new C1313az(threadLocal)) != null) {
            return C1736hE.OooO00o;
        }
        throw new IllegalStateException(("ThreadLocal " + threadLocal + " is missing from context " + interfaceC3787oOo00OOO.OooO()).toString());
    }

    public static final Object OooO0Oo(ThreadLocal<?> threadLocal, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    public static final Object OooO0o(ThreadLocal<?> threadLocal, InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    @InterfaceC0687Ja
    public static final Object OooO0o0(@InterfaceC1993ka ThreadLocal<?> threadLocal, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
        return C2971o0oOo000.OooO00o(interfaceC3787oOo00OOO.OooO().OooO0O0(new C1313az(threadLocal)) != null);
    }
}
