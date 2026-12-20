package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public interface D8 {
    boolean OooO00o(@InterfaceC0687Ja Object obj);

    @InterfaceC0687Ja
    Object OooO0O0(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);

    boolean OooO0OO();

    void OooO0Oo(@InterfaceC0687Ja Object obj);

    @InterfaceC1993ka
    InterfaceC0758Lp<Object, D8> OooO0o();

    boolean OooO0o0(@InterfaceC1993ka Object obj);

    public static final class OooO00o {
        public static /* synthetic */ Object OooO0O0(D8 d8, Object obj, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            return d8.OooO0O0(obj, interfaceC3787oOo00OOO);
        }

        public static /* synthetic */ boolean OooO0OO(D8 d8, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            return d8.OooO00o(obj);
        }

        public static /* synthetic */ void OooO0Oo(D8 d8, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            d8.OooO0Oo(obj);
        }

        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "Mutex.onLock deprecated without replacement. For additional details please refer to #2794")
        public static /* synthetic */ void OooO00o() {
        }
    }
}
