package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Wp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1157Wp<E> {
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC0661Il(expression = "trySend(element).isSuccess", imports = {}))
    boolean OooO0o(E e);

    @InterfaceC3872oOoOo0O
    void OooOOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00);

    boolean Oooo();

    @InterfaceC1993ka
    InterfaceC0758Lp<E, InterfaceC1157Wp<E>> Oooo00O();

    boolean Oooo00o(@InterfaceC0687Ja Throwable th);

    @InterfaceC1993ka
    Object Oooo0oo(E e);

    @InterfaceC0687Ja
    Object OoooOOo(E e, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);

    /* JADX INFO: renamed from: com.ninja.engine.Wp$OooO00o */
    public static final class OooO00o {
        public static /* synthetic */ boolean OooO00o(InterfaceC1157Wp interfaceC1157Wp, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return interfaceC1157Wp.Oooo00o(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC0661Il(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean OooO0OO(@InterfaceC1993ka InterfaceC1157Wp<? super E> interfaceC1157Wp, E e) throws Throwable {
            Object objOooo0oo = interfaceC1157Wp.Oooo0oo(e);
            if (C2969o0oOo0.OooOOO0(objOooo0oo)) {
                return true;
            }
            Throwable thOooO0o = C2969o0oOo0.OooO0o(objOooo0oo);
            if (thOooO0o == null) {
                return false;
            }
            throw Qu.OooOOOo(thOooO0o);
        }

        @InterfaceC3872oOoOo0O
        public static /* synthetic */ void OooO0O0() {
        }
    }
}
