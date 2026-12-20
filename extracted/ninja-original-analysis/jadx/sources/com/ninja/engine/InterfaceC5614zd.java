package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
@InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "This is internal API and may be removed in the future releases")
public interface InterfaceC5614zd extends InterfaceC4709oooO {

    /* JADX INFO: renamed from: com.ninja.engine.zd$OooO00o */
    public static final class OooO00o {
        public static <R> R OooO0O0(@InterfaceC1993ka InterfaceC5614zd interfaceC5614zd, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
            return (R) InterfaceC4709oooO.OooO00o.OooO0Oo(interfaceC5614zd, r, interfaceC4244oo0OO0oo);
        }

        @InterfaceC0687Ja
        public static <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0OO(@InterfaceC1993ka InterfaceC5614zd interfaceC5614zd, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
            return (E) InterfaceC4709oooO.OooO00o.OooO0o0(interfaceC5614zd, oooO0OO);
        }

        @InterfaceC1993ka
        public static InterfaceC3333oO0OoO OooO0Oo(@InterfaceC1993ka InterfaceC5614zd interfaceC5614zd, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
            return InterfaceC4709oooO.OooO00o.OooO0oO(interfaceC5614zd, oooO0OO);
        }

        @InterfaceC1993ka
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        public static InterfaceC4709oooO OooO0o(@InterfaceC1993ka InterfaceC5614zd interfaceC5614zd, @InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
            return InterfaceC4709oooO.OooO00o.OooO(interfaceC5614zd, interfaceC4709oooO);
        }

        @InterfaceC1993ka
        public static InterfaceC3333oO0OoO OooO0o0(@InterfaceC1993ka InterfaceC5614zd interfaceC5614zd, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
            return InterfaceC4709oooO.OooO00o.OooO0oo(interfaceC5614zd, interfaceC3333oO0OoO);
        }
    }

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    CancellationException o00000O();
}
