package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo000ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4071oo000ooO {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo000ooO$OooO00o */
    public static final class OooO00o<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOOoo;

        public OooO00o(InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
            this.OooOOoo = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO00o = C4071oo000ooO.OooO00o(new OooO0O0(this.OooOOoo, interfaceC4070oo000oo0, null), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo000ooO$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", f = "FlowCoroutine.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOoO;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC3366oO0o0O0, InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4245oo0OOO00<? super InterfaceC3366oO0o0O0, ? super InterfaceC4070oo000oo0<? super R>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4245oo0OOO00;
            this.OooOoO = interfaceC4070oo000oo0;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            oooO0O0.OooOo = obj;
            return oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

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
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0 = (InterfaceC3366oO0o0O0) this.OooOo;
                InterfaceC4245oo0OOO00<InterfaceC3366oO0o0O0, InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4245oo0OOO00 = this.OooOoO0;
                Object obj2 = this.OooOoO;
                this.OooOo0o = 1;
                if (interfaceC4245oo0OOO00.OooOo0o(interfaceC3366oO0o0O0, obj2, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    @InterfaceC0687Ja
    public static final <R> Object OooO00o(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        C4069oo000oo c4069oo000oo = new C4069oo000oo(interfaceC3787oOo00OOO.OooO(), interfaceC3787oOo00OOO);
        Object objOooO0o = C1464dE.OooO0o(c4069oo000oo, c4069oo000oo, interfaceC4244oo0OO0oo);
        if (objOooO0o == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooO0o;
    }

    @InterfaceC1993ka
    public static final <R> InterfaceC4066oo000oO<R> OooO0O0(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC3366oO0o0O0, ? super InterfaceC4070oo000oo0<? super R>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        return new OooO00o(interfaceC4245oo0OOO00);
    }
}
