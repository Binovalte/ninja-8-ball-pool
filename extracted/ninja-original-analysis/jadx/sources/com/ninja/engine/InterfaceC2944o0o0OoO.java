package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2944o0o0OoO<E> extends InterfaceC1157Wp<E>, InterfaceC1132Vk<E> {

    @InterfaceC1993ka
    public static final OooO0O0 OooO0O0 = OooO0O0.OooO00o;
    public static final int OooO0OO = Integer.MAX_VALUE;
    public static final int OooO0Oo = 0;
    public static final int OooO0o = -2;
    public static final int OooO0o0 = -1;
    public static final int OooO0oO = -3;

    @InterfaceC1993ka
    public static final String OooO0oo = "kotlinx.coroutines.channels.defaultBuffer";

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OoO$OooO00o */
    public static final class OooO00o {
        @InterfaceC1993ka
        public static <E> InterfaceC0727Kp<E> OooO0O0(@InterfaceC1993ka InterfaceC2944o0o0OoO<E> interfaceC2944o0o0OoO) {
            return InterfaceC1132Vk.OooO00o.OooO0Oo(interfaceC2944o0o0OoO);
        }

        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC0661Il(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean OooO0OO(@InterfaceC1993ka InterfaceC2944o0o0OoO<E> interfaceC2944o0o0OoO, E e) {
            return InterfaceC1157Wp.OooO00o.OooO0OO(interfaceC2944o0o0OoO, e);
        }

        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC0661Il(expression = "tryReceive().getOrNull()", imports = {}))
        public static <E> E OooO0Oo(@InterfaceC1993ka InterfaceC2944o0o0OoO<E> interfaceC2944o0o0OoO) {
            return (E) InterfaceC1132Vk.OooO00o.OooO0oo(interfaceC2944o0o0OoO);
        }

        @G
        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
        public static <E> Object OooO0o0(@InterfaceC1993ka InterfaceC2944o0o0OoO<E> interfaceC2944o0o0OoO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO) {
            return InterfaceC1132Vk.OooO00o.OooO(interfaceC2944o0o0OoO, interfaceC3787oOo00OOO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OoO$OooO0O0 */
    public static final class OooO0O0 {
        public static final int OooO0O0 = Integer.MAX_VALUE;
        public static final int OooO0OO = 0;
        public static final int OooO0Oo = -1;
        public static final int OooO0o = -3;
        public static final int OooO0o0 = -2;

        @InterfaceC1993ka
        public static final String OooO0oO = "kotlinx.coroutines.channels.defaultBuffer";
        public static final /* synthetic */ OooO0O0 OooO00o = new OooO0O0();
        public static final int OooO0oo = C2222nx.OooO0O0("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        public final int OooO00o() {
            return OooO0oo;
        }
    }
}
