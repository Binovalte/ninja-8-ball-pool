package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public interface InterfaceC3333oO0OoO {

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoO$OooO00o */
    public static final class OooO00o {

        /* JADX INFO: renamed from: com.ninja.engine.oO0OoO$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0105OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo<InterfaceC3333oO0OoO, OooO0O0, InterfaceC3333oO0OoO> {
            public static final C0105OooO00o OooOo00 = new C0105OooO00o();

            public C0105OooO00o() {
                super(2);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final InterfaceC3333oO0OoO Ooooo00(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka OooO0O0 oooO0O0) {
                C3180oO000oO c3180oO000oO;
                C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "acc");
                C4897ooooo0.OooOOOo(oooO0O0, "element");
                InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO00o = interfaceC3333oO0OoO.OooO00o(oooO0O0.getKey());
                C3750oOOooOo c3750oOOooOo = C3750oOOooOo.OooOOoo;
                if (interfaceC3333oO0OoOOooO00o == c3750oOOooOo) {
                    return oooO0O0;
                }
                InterfaceC3294oO0O0ooo.OooO0O0 oooO0O1 = InterfaceC3294oO0O0ooo.OooO;
                InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo = (InterfaceC3294oO0O0ooo) interfaceC3333oO0OoOOooO00o.OooO0O0(oooO0O1);
                if (interfaceC3294oO0O0ooo == null) {
                    c3180oO000oO = new C3180oO000oO(interfaceC3333oO0OoOOooO00o, oooO0O0);
                } else {
                    InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO00o2 = interfaceC3333oO0OoOOooO00o.OooO00o(oooO0O1);
                    if (interfaceC3333oO0OoOOooO00o2 == c3750oOOooOo) {
                        return new C3180oO000oO(oooO0O0, interfaceC3294oO0O0ooo);
                    }
                    c3180oO000oO = new C3180oO000oO(new C3180oO000oO(interfaceC3333oO0OoOOooO00o2, oooO0O0), interfaceC3294oO0O0ooo);
                }
                return c3180oO000oO;
            }
        }

        @InterfaceC1993ka
        public static InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO2) {
            C4897ooooo0.OooOOOo(interfaceC3333oO0OoO2, "context");
            return interfaceC3333oO0OoO2 == C3750oOOooOo.OooOOoo ? interfaceC3333oO0OoO : (InterfaceC3333oO0OoO) interfaceC3333oO0OoO2.OooOO0o(interfaceC3333oO0OoO, C0105OooO00o.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoO$OooO0O0 */
    public interface OooO0O0 extends InterfaceC3333oO0OoO {

        /* JADX INFO: renamed from: com.ninja.engine.oO0OoO$OooO0O0$OooO00o */
        public static final class OooO00o {
            public static <R> R OooO00o(@InterfaceC1993ka OooO0O0 oooO0O0, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
                C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
                return interfaceC4244oo0OO0oo.Ooooo00(r, oooO0O0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @InterfaceC0687Ja
            public static <E extends OooO0O0> E OooO0O0(@InterfaceC1993ka OooO0O0 oooO0O0, @InterfaceC1993ka OooO0OO<E> oooO0OO) {
                C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
                if (!C4897ooooo0.OooO0oO(oooO0O0.getKey(), oooO0OO)) {
                    return null;
                }
                C4897ooooo0.OooOOO(oooO0O0, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return oooO0O0;
            }

            @InterfaceC1993ka
            public static InterfaceC3333oO0OoO OooO0OO(@InterfaceC1993ka OooO0O0 oooO0O0, @InterfaceC1993ka OooO0OO<?> oooO0OO) {
                C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
                return C4897ooooo0.OooO0oO(oooO0O0.getKey(), oooO0OO) ? C3750oOOooOo.OooOOoo : oooO0O0;
            }

            @InterfaceC1993ka
            public static InterfaceC3333oO0OoO OooO0Oo(@InterfaceC1993ka OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
                C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
                return OooO00o.OooO00o(oooO0O0, interfaceC3333oO0OoO);
            }
        }

        @Override // com.ninja.engine.InterfaceC3333oO0OoO
        @InterfaceC1993ka
        InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka OooO0OO<?> oooO0OO);

        @Override // com.ninja.engine.InterfaceC3333oO0OoO
        @InterfaceC0687Ja
        <E extends OooO0O0> E OooO0O0(@InterfaceC1993ka OooO0OO<E> oooO0OO);

        @Override // com.ninja.engine.InterfaceC3333oO0OoO
        <R> R OooOO0o(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super OooO0O0, ? extends R> interfaceC4244oo0OO0oo);

        @InterfaceC1993ka
        OooO0OO<?> getKey();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoO$OooO0OO */
    public interface OooO0OO<E extends OooO0O0> {
    }

    @InterfaceC1993ka
    InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka OooO0OO<?> oooO0OO);

    @InterfaceC0687Ja
    <E extends OooO0O0> E OooO0O0(@InterfaceC1993ka OooO0OO<E> oooO0OO);

    <R> R OooOO0o(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super OooO0O0, ? extends R> interfaceC4244oo0OO0oo);

    @InterfaceC1993ka
    InterfaceC3333oO0OoO OoooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO);
}
