package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public interface InterfaceC3294oO0O0ooo extends InterfaceC3333oO0OoO.OooO0O0 {

    @InterfaceC1993ka
    public static final OooO0O0 OooO = OooO0O0.OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0ooo$OooO00o */
    public static final class OooO00o {
        public static <R> R OooO00o(@InterfaceC1993ka InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
            C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
            return (R) InterfaceC3333oO0OoO.OooO0O0.OooO00o.OooO00o(interfaceC3294oO0O0ooo, r, interfaceC4244oo0OO0oo);
        }

        @InterfaceC0687Ja
        public static <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0O0(@InterfaceC1993ka InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
            C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
            if (!(oooO0OO instanceof AbstractC0886OooOoO0)) {
                if (InterfaceC3294oO0O0ooo.OooO != oooO0OO) {
                    return null;
                }
                C4897ooooo0.OooOOO(interfaceC3294oO0O0ooo, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return interfaceC3294oO0O0ooo;
            }
            AbstractC0886OooOoO0 abstractC0886OooOoO0 = (AbstractC0886OooOoO0) oooO0OO;
            if (!abstractC0886OooOoO0.OooO00o(interfaceC3294oO0O0ooo.getKey())) {
                return null;
            }
            E e = (E) abstractC0886OooOoO0.OooO0O0(interfaceC3294oO0O0ooo);
            if (e instanceof InterfaceC3333oO0OoO.OooO0O0) {
                return e;
            }
            return null;
        }

        @InterfaceC1993ka
        public static InterfaceC3333oO0OoO OooO0OO(@InterfaceC1993ka InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
            C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
            if (!(oooO0OO instanceof AbstractC0886OooOoO0)) {
                return InterfaceC3294oO0O0ooo.OooO == oooO0OO ? C3750oOOooOo.OooOOoo : interfaceC3294oO0O0ooo;
            }
            AbstractC0886OooOoO0 abstractC0886OooOoO0 = (AbstractC0886OooOoO0) oooO0OO;
            return (!abstractC0886OooOoO0.OooO00o(interfaceC3294oO0O0ooo.getKey()) || abstractC0886OooOoO0.OooO0O0(interfaceC3294oO0O0ooo) == null) ? interfaceC3294oO0O0ooo : C3750oOOooOo.OooOOoo;
        }

        @InterfaceC1993ka
        public static InterfaceC3333oO0OoO OooO0Oo(@InterfaceC1993ka InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
            C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
            return InterfaceC3333oO0OoO.OooO0O0.OooO00o.OooO0Oo(interfaceC3294oO0O0ooo, interfaceC3333oO0OoO);
        }

        public static void OooO0o0(@InterfaceC1993ka InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C4897ooooo0.OooOOOo(interfaceC3787oOo00OOO, "continuation");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0ooo$OooO0O0 */
    public static final class OooO0O0 implements InterfaceC3333oO0OoO.OooO0OO<InterfaceC3294oO0O0ooo> {
        public static final /* synthetic */ OooO0O0 OooOOoo = new OooO0O0();
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO);

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC0687Ja
    <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO);

    @InterfaceC1993ka
    <T> InterfaceC3787oOo00OOO<T> o00Oo0(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO);

    void o00oO0o(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO);
}
