package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3456oOO0<T> extends InterfaceC4709oooO {

    /* JADX INFO: renamed from: com.ninja.engine.oOO0$OooO00o */
    public static final class OooO00o {
        public static <T, R> R OooO0O0(@InterfaceC1993ka InterfaceC3456oOO0<? extends T> interfaceC3456oOO0, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
            return (R) InterfaceC4709oooO.OooO00o.OooO0Oo(interfaceC3456oOO0, r, interfaceC4244oo0OO0oo);
        }

        @InterfaceC0687Ja
        public static <T, E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0OO(@InterfaceC1993ka InterfaceC3456oOO0<? extends T> interfaceC3456oOO0, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
            return (E) InterfaceC4709oooO.OooO00o.OooO0o0(interfaceC3456oOO0, oooO0OO);
        }

        @InterfaceC1993ka
        public static <T> InterfaceC3333oO0OoO OooO0Oo(@InterfaceC1993ka InterfaceC3456oOO0<? extends T> interfaceC3456oOO0, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
            return InterfaceC4709oooO.OooO00o.OooO0oO(interfaceC3456oOO0, oooO0OO);
        }

        @InterfaceC1993ka
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        public static <T> InterfaceC4709oooO OooO0o(@InterfaceC1993ka InterfaceC3456oOO0<? extends T> interfaceC3456oOO0, @InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
            return InterfaceC4709oooO.OooO00o.OooO(interfaceC3456oOO0, interfaceC4709oooO);
        }

        @InterfaceC1993ka
        public static <T> InterfaceC3333oO0OoO OooO0o0(@InterfaceC1993ka InterfaceC3456oOO0<? extends T> interfaceC3456oOO0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
            return InterfaceC4709oooO.OooO00o.OooO0oo(interfaceC3456oOO0, interfaceC3333oO0OoO);
        }
    }

    @InterfaceC3872oOoOo0O
    T OooOOo();

    @InterfaceC1993ka
    InterfaceC0727Kp<T> OooOoO0();

    @InterfaceC3872oOoOo0O
    @InterfaceC0687Ja
    Throwable OooOoo0();

    @InterfaceC0687Ja
    Object o00ooo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO);
}
