package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Ph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0950Ph<E> extends InterfaceC3366oO0o0O0, InterfaceC1157Wp<E> {

    /* JADX INFO: renamed from: com.ninja.engine.Ph$OooO00o */
    public static final class OooO00o {
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC0661Il(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean OooO00o(@InterfaceC1993ka InterfaceC0950Ph<? super E> interfaceC0950Ph, E e) {
            return InterfaceC1157Wp.OooO00o.OooO0OO(interfaceC0950Ph, e);
        }
    }

    @InterfaceC1993ka
    InterfaceC1157Wp<E> OooO0oo();
}
