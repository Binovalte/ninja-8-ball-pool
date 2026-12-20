package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4087oo00O0Oo {

    @InterfaceC1993ka
    public static final InterfaceC4234oo0OO00<Object, Object> OooO00o = OooO0O0.OooOo00;

    @InterfaceC1993ka
    public static final InterfaceC4244oo0OO0oo<Object, Object, Boolean> OooO0O0 = OooO00o.OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0Oo$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo<Object, Object, Boolean> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean Ooooo00(@InterfaceC0687Ja Object obj, @InterfaceC0687Ja Object obj2) {
            return Boolean.valueOf(C4897ooooo0.OooO0oO(obj, obj2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        return interfaceC4066oo000oO instanceof InterfaceC1644fv ? interfaceC4066oo000oO : OooO0Oo(interfaceC4066oo000oO, OooO00o, OooO0O0);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super T, Boolean> interfaceC4244oo0OO0oo) {
        return OooO0Oo(interfaceC4066oo000oO, OooO00o, (InterfaceC4244oo0OO0oo) YB.OooOOo0(interfaceC4244oo0OO0oo, 2));
    }

    @InterfaceC1993ka
    public static final <T, K> InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        return OooO0Oo(interfaceC4066oo000oO, interfaceC4234oo0OO00, OooO0O0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4234oo0OO00<? super T, ? extends Object> interfaceC4234oo0OO00, InterfaceC4244oo0OO0oo<Object, Object, Boolean> interfaceC4244oo0OO0oo) {
        if (interfaceC4066oo000oO instanceof C3572oOOO0OOo) {
            C3572oOOO0OOo c3572oOOO0OOo = (C3572oOOO0OOo) interfaceC4066oo000oO;
            if (c3572oOOO0OOo.OooOo00 == interfaceC4234oo0OO00 && c3572oOOO0OOo.OooOo0 == interfaceC4244oo0OO0oo) {
                return interfaceC4066oo000oO;
            }
        }
        return new C3572oOOO0OOo(interfaceC4066oo000oO, interfaceC4234oo0OO00, interfaceC4244oo0OO0oo);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0Oo$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Object, Object> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        public final Object OooOoO(@InterfaceC0687Ja Object obj) {
            return obj;
        }
    }

    public static /* synthetic */ void OooO0o() {
    }

    public static /* synthetic */ void OooO0o0() {
    }
}
