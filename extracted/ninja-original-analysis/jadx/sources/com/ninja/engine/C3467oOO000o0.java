package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO000o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3467oOO000o0<T, R> extends AbstractC3465oOO000Oo<T, R> implements InterfaceC3787oOo00OOO<R> {

    @InterfaceC1993ka
    public InterfaceC4245oo0OOO00<? super AbstractC3465oOO000Oo<?, ?>, Object, ? super InterfaceC3787oOo00OOO<Object>, ? extends Object> OooOOoo;

    @InterfaceC0687Ja
    public InterfaceC3787oOo00OOO<Object> OooOo0;

    @InterfaceC0687Ja
    public Object OooOo00;

    @InterfaceC1993ka
    public Object OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.oOO000o0$OooO00o */
    @InterfaceC1585eu({"SMAP\nContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Continuation.kt\nkotlin/coroutines/ContinuationKt$Continuation$1\n+ 2 DeepRecursive.kt\nkotlin/DeepRecursiveScopeImpl\n*L\n1#1,161:1\n182#2,6:162\n*E\n"})
    public static final class OooO00o implements InterfaceC3787oOo00OOO<Object> {
        public final /* synthetic */ InterfaceC3333oO0OoO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo0;
        public final /* synthetic */ C3467oOO000o0 OooOo00;
        public final /* synthetic */ InterfaceC3787oOo00OOO OooOo0O;

        public OooO00o(InterfaceC3333oO0OoO interfaceC3333oO0OoO, C3467oOO000o0 c3467oOO000o0, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            this.OooOOoo = interfaceC3333oO0OoO;
            this.OooOo00 = c3467oOO000o0;
            this.OooOo0 = interfaceC4245oo0OOO00;
            this.OooOo0O = interfaceC3787oOo00OOO;
        }

        @Override // com.ninja.engine.InterfaceC3787oOo00OOO
        @InterfaceC1993ka
        public InterfaceC3333oO0OoO OooO() {
            return this.OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC3787oOo00OOO
        public void OooOo0O(@InterfaceC1993ka Object obj) {
            this.OooOo00.OooOOoo = this.OooOo0;
            this.OooOo00.OooOo0 = this.OooOo0O;
            this.OooOo00.OooOo0O = obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3467oOO000o0(@InterfaceC1993ka InterfaceC4245oo0OOO00<? super AbstractC3465oOO000Oo<T, R>, ? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, T t) {
        super(null);
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "block");
        this.OooOOoo = interfaceC4245oo0OOO00;
        this.OooOo00 = t;
        C4897ooooo0.OooOOO(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.OooOo0 = this;
        this.OooOo0O = oOO000OO.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return C3750oOOooOo.OooOOoo;
    }

    @Override // com.ninja.engine.AbstractC3465oOO000Oo
    @InterfaceC0687Ja
    public <U, S> Object OooO00o(@InterfaceC1993ka oOO000O0<U, S> ooo000o0, U u, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super S> interfaceC3787oOo00OOO) {
        InterfaceC4245oo0OOO00<AbstractC3465oOO000Oo<U, S>, U, InterfaceC3787oOo00OOO<? super S>, Object> interfaceC4245oo0OOO00OooO00o = ooo000o0.OooO00o();
        C4897ooooo0.OooOOO(interfaceC4245oo0OOO00OooO00o, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<kotlin.DeepRecursiveScope<*, *>, kotlin.Any?, kotlin.Any?>{ kotlin.DeepRecursiveKt.DeepRecursiveFunctionBlock }");
        InterfaceC4245oo0OOO00<? super AbstractC3465oOO000Oo<?, ?>, Object, ? super InterfaceC3787oOo00OOO<Object>, ? extends Object> interfaceC4245oo0OOO00 = this.OooOOoo;
        if (interfaceC4245oo0OOO00OooO00o != interfaceC4245oo0OOO00) {
            this.OooOOoo = interfaceC4245oo0OOO00OooO00o;
            C4897ooooo0.OooOOO(interfaceC3787oOo00OOO, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.OooOo0 = OooOO0(interfaceC4245oo0OOO00, interfaceC3787oOo00OOO);
        } else {
            C4897ooooo0.OooOOO(interfaceC3787oOo00OOO, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.OooOo0 = interfaceC3787oOo00OOO;
        }
        this.OooOo00 = u;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        if (objOooOO0o == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOO0o;
    }

    @Override // com.ninja.engine.AbstractC3465oOO000Oo
    @InterfaceC0687Ja
    public Object OooO0O0(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        C4897ooooo0.OooOOO(interfaceC3787oOo00OOO, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.OooOo0 = interfaceC3787oOo00OOO;
        this.OooOo00 = t;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        if (objOooOO0o == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOO0o;
    }

    public final InterfaceC3787oOo00OOO<Object> OooOO0(InterfaceC4245oo0OOO00<? super AbstractC3465oOO000Oo<?, ?>, Object, ? super InterfaceC3787oOo00OOO<Object>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
        return new OooO00o(C3750oOOooOo.OooOOoo, this, interfaceC4245oo0OOO00, interfaceC3787oOo00OOO);
    }

    public final R OooOO0O() {
        Object objOooO00o;
        while (true) {
            R r = (R) this.OooOo0O;
            InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO = this.OooOo0;
            if (interfaceC3787oOo00OOO == null) {
                C1301an.OooOOO(r);
                return r;
            }
            if (C1241Zm.OooO0Oo(oOO000OO.OooO00o, r)) {
                try {
                    InterfaceC4245oo0OOO00<? super AbstractC3465oOO000Oo<?, ?>, Object, ? super InterfaceC3787oOo00OOO<Object>, ? extends Object> interfaceC4245oo0OOO00 = this.OooOOoo;
                    Object obj = this.OooOo00;
                    objOooO00o = !(interfaceC4245oo0OOO00 instanceof AbstractC2685o0O0oooo) ? C4711oooO00.OooOO0O(interfaceC4245oo0OOO00, this, obj, interfaceC3787oOo00OOO) : ((InterfaceC4245oo0OOO00) YB.OooOOo0(interfaceC4245oo0OOO00, 3)).OooOo0o(this, obj, interfaceC3787oOo00OOO);
                    if (objOooO00o != C4721oooO00O0.OooOO0o()) {
                        C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                        r = (R) C1241Zm.OooO0O0(objOooO00o);
                    }
                } catch (Throwable th) {
                    C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                    objOooO00o = C1301an.OooO00o(th);
                }
            } else {
                this.OooOo0O = oOO000OO.OooO00o;
            }
            interfaceC3787oOo00OOO.OooOo0O(r);
        }
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public void OooOo0O(@InterfaceC1993ka Object obj) {
        this.OooOo0 = null;
        this.OooOo0O = obj;
    }
}
