package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Xy {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final C1514dx OooO00o = new C1514dx("NO_THREAD_ELEMENTS");

    @InterfaceC1993ka
    public static final InterfaceC4244oo0OO0oo<Object, InterfaceC3333oO0OoO.OooO0O0, Object> OooO0O0 = OooO00o.OooOo00;

    @InterfaceC1993ka
    public static final InterfaceC4244oo0OO0oo<Vy<?>, InterfaceC3333oO0OoO.OooO0O0, Vy<?>> OooO0OO = OooO0O0.OooOo00;

    @InterfaceC1993ka
    public static final InterfaceC4244oo0OO0oo<C1720gz, InterfaceC3333oO0OoO.OooO0O0, C1720gz> OooO0Oo = OooO0OO.OooOo00;

    public static final class OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo<Object, InterfaceC3333oO0OoO.OooO0O0, Object> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            if (!(oooO0O0 instanceof Vy)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? oooO0O0 : Integer.valueOf(iIntValue + 1);
        }
    }

    public static final class OooO0O0 extends O000OO0O implements InterfaceC4244oo0OO0oo<Vy<?>, InterfaceC3333oO0OoO.OooO0O0, Vy<?>> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Vy<?> Ooooo00(@InterfaceC0687Ja Vy<?> vy, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            if (vy != null) {
                return vy;
            }
            if (oooO0O0 instanceof Vy) {
                return (Vy) oooO0O0;
            }
            return null;
        }
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4244oo0OO0oo<C1720gz, InterfaceC3333oO0OoO.OooO0O0, C1720gz> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C1720gz Ooooo00(@InterfaceC1993ka C1720gz c1720gz, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            if (oooO0O0 instanceof Vy) {
                Vy<?> vy = (Vy) oooO0O0;
                c1720gz.OooO00o(vy, vy.o0000O(c1720gz.OooO00o));
            }
            return c1720gz;
        }
    }

    public static final void OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC0687Ja Object obj) {
        if (obj == OooO00o) {
            return;
        }
        if (obj instanceof C1720gz) {
            ((C1720gz) obj).OooO0O0(interfaceC3333oO0OoO);
            return;
        }
        Object objOooOO0o = interfaceC3333oO0OoO.OooOO0o(null, OooO0OO);
        if (objOooOO0o == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((Vy) objOooOO0o).o00000oo(interfaceC3333oO0OoO, obj);
    }

    @InterfaceC1993ka
    public static final Object OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        Object objOooOO0o = interfaceC3333oO0OoO.OooOO0o(0, OooO0O0);
        C4897ooooo0.OooOOO0(objOooOO0o);
        return objOooOO0o;
    }

    @InterfaceC0687Ja
    public static final Object OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC0687Ja Object obj) {
        if (obj == null) {
            obj = OooO0O0(interfaceC3333oO0OoO);
        }
        if (obj == 0) {
            return OooO00o;
        }
        return obj instanceof Integer ? interfaceC3333oO0OoO.OooOO0o(new C1720gz(interfaceC3333oO0OoO, ((Number) obj).intValue()), OooO0Oo) : ((Vy) obj).o0000O(interfaceC3333oO0OoO);
    }
}
