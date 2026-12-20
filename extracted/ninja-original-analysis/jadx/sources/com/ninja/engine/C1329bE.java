package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.bE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1329bE<T> implements InterfaceC4070oo000oo0<T> {

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOo0;

    @InterfaceC1993ka
    public final Object OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.bE$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4070oo000oo0;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoO0, interfaceC3787oOo00OOO);
            oooO00o.OooOo = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(T t, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(t, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.bE$OooO00o for r3v1 'this'  com.ninja.engine.oOo00OOO
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r3.OooOo0o
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                com.ninja.engine.C1301an.OooOOO(r4)
                goto L27
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                com.ninja.engine.C1301an.OooOOO(r4)
                java.lang.Object r4 = r3.OooOo
                com.ninja.engine.oo000oo0<T> r1 = r3.OooOoO0
                r3.OooOo0o = r2
                java.lang.Object r4 = r1.OooO0Oo(r4, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                com.ninja.engine.hE r4 = com.ninja.engine.C1736hE.OooO00o
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C1329bE.OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    public C1329bE(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        this.OooOOoo = interfaceC3333oO0OoO;
        this.OooOo00 = Xy.OooO0O0(interfaceC3333oO0OoO);
        this.OooOo0 = new OooO00o(interfaceC4070oo000oo0, null);
    }

    @Override // com.ninja.engine.InterfaceC4070oo000oo0
    @InterfaceC0687Ja
    public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO0OO = C3021o0oOooOO.OooO0OO(this.OooOOoo, t, this.OooOo00, this.OooOo0, interfaceC3787oOo00OOO);
        return objOooO0OO == C4721oooO00O0.OooOO0o() ? objOooO0OO : C1736hE.OooO00o;
    }
}
