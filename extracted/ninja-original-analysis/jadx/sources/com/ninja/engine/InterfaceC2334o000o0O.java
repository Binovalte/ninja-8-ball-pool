package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o000o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5546yb
public interface InterfaceC2334o000o0O<E> extends InterfaceC3366oO0o0O0, InterfaceC1132Vk<E> {

    /* JADX INFO: renamed from: com.ninja.engine.o000o0O$OooO00o */
    public static final class OooO00o {
        @InterfaceC1993ka
        public static <E> InterfaceC0727Kp<E> OooO0O0(@InterfaceC1993ka InterfaceC2334o000o0O<E> interfaceC2334o000o0O) {
            return InterfaceC1132Vk.OooO00o.OooO0Oo(interfaceC2334o000o0O);
        }

        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC0661Il(expression = "tryReceive().getOrNull()", imports = {}))
        public static <E> E OooO0OO(@InterfaceC1993ka InterfaceC2334o000o0O<E> interfaceC2334o000o0O) {
            return (E) InterfaceC1132Vk.OooO00o.OooO0oo(interfaceC2334o000o0O);
        }

        @G
        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
        public static <E> Object OooO0Oo(@InterfaceC1993ka InterfaceC2334o000o0O<E> interfaceC2334o000o0O, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO) {
            return InterfaceC1132Vk.OooO00o.OooO(interfaceC2334o000o0O, interfaceC3787oOo00OOO);
        }
    }

    @InterfaceC1993ka
    InterfaceC2944o0o0OoO<E> OooO0oo();
}
