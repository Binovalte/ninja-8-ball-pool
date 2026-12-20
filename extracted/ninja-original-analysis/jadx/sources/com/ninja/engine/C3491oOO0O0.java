package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3491oOO0O0 {

    @InterfaceC1993ka
    public static final C3491oOO0O0 OooO00o = new C3491oOO0O0();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oOO0O0$OooO00o */
    @InterfaceC1585eu({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n*L\n1#1,73:1\n*E\n"})
    public static final class OooO00o<T> extends AbstractC5418wb<T> {
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4867ooooO00o<?>, T, T, C1736hE> OooO0O0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(T t, InterfaceC4245oo0OOO00<? super InterfaceC4867ooooO00o<?>, ? super T, ? super T, C1736hE> interfaceC4245oo0OOO00) {
            super(t);
            this.OooO0O0 = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC5418wb
        public void OooO0OO(@InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o, T t, T t2) {
            C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
            this.OooO0O0.OooOo0o(interfaceC4867ooooO00o, t, t2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oOO0O0$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$vetoable$1\n*L\n1#1,73:1\n*E\n"})
    public static final class OooO0O0<T> extends AbstractC5418wb<T> {
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4867ooooO00o<?>, T, T, Boolean> OooO0O0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(T t, InterfaceC4245oo0OOO00<? super InterfaceC4867ooooO00o<?>, ? super T, ? super T, Boolean> interfaceC4245oo0OOO00) {
            super(t);
            this.OooO0O0 = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC5418wb
        public boolean OooO0Oo(@InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o, T t, T t2) {
            C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
            return this.OooO0O0.OooOo0o(interfaceC4867ooooO00o, t, t2).booleanValue();
        }
    }

    @InterfaceC1993ka
    public final <T> InterfaceC0957Pk<Object, T> OooO00o() {
        return new C2057la();
    }

    @InterfaceC1993ka
    public final <T> InterfaceC0957Pk<Object, T> OooO0O0(T t, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4867ooooO00o<?>, ? super T, ? super T, C1736hE> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "onChange");
        return new OooO00o(t, interfaceC4245oo0OOO00);
    }

    @InterfaceC1993ka
    public final <T> InterfaceC0957Pk<Object, T> OooO0OO(T t, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4867ooooO00o<?>, ? super T, ? super T, Boolean> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "onChange");
        return new OooO0O0(t, interfaceC4245oo0OOO00);
    }
}
