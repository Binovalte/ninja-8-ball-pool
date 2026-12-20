package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3572oOOO0OOo<T> implements InterfaceC4066oo000oO<T> {

    @InterfaceC1993ka
    public final InterfaceC4066oo000oO<T> OooOOoo;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC4244oo0OO0oo<Object, Object, Boolean> OooOo0;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC4234oo0OO00<T, Object> OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0OOo$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C3572oOOO0OOo<T> OooOOoo;
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOo0;
        public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oOOO0OOo$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", i = {}, l = {81}, m = "emit", n = {}, s = {})
        public static final class C0109OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;
            public final /* synthetic */ OooO00o<T> OooOo0o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0109OooO00o(OooO00o<? super T> oooO00o, InterfaceC3787oOo00OOO<? super C0109OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo0o = oooO00o;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo |= Integer.MIN_VALUE;
                return this.OooOo0o.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(C3572oOOO0OOo<T> c3572oOOO0OOo, C1702gl.C1706OooO0oo<Object> c1706OooO0oo, InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0) {
            this.OooOOoo = c3572oOOO0OOo;
            this.OooOo00 = c1706OooO0oo;
            this.OooOo0 = interfaceC4070oo000oo0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C0109OooO00o c0109OooO00o;
            if (interfaceC3787oOo00OOO instanceof C0109OooO00o) {
                c0109OooO00o = (C0109OooO00o) interfaceC3787oOo00OOO;
                int i = c0109OooO00o.OooOo;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0109OooO00o.OooOo = i - Integer.MIN_VALUE;
                } else {
                    c0109OooO00o = new C0109OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                c0109OooO00o = new C0109OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = c0109OooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = c0109OooO00o.OooOo;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                T t2 = (T) this.OooOOoo.OooOo00.OooOoO(t);
                Object obj2 = this.OooOo00.OooOOoo;
                if (obj2 != C0650Ia.OooO00o && this.OooOOoo.OooOo0.Ooooo00(obj2, t2).booleanValue()) {
                    return C1736hE.OooO00o;
                }
                this.OooOo00.OooOOoo = t2;
                InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0 = this.OooOo0;
                c0109OooO00o.OooOo = 1;
                if (interfaceC4070oo000oo0.OooO0Oo(t, c0109OooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3572oOOO0OOo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Object> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4244oo0OO0oo<Object, Object, Boolean> interfaceC4244oo0OO0oo) {
        this.OooOOoo = interfaceC4066oo000oO;
        this.OooOo00 = interfaceC4234oo0OO00;
        this.OooOo0 = interfaceC4244oo0OO0oo;
    }

    @Override // com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C1702gl.C1706OooO0oo c1706OooO0oo = new C1702gl.C1706OooO0oo();
        c1706OooO0oo.OooOOoo = (T) C0650Ia.OooO00o;
        Object objOooO00o = this.OooOOoo.OooO00o(new OooO00o(this, c1706OooO0oo, interfaceC4070oo000oo0), interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }
}
