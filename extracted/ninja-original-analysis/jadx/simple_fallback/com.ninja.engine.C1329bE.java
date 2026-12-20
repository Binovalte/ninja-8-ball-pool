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

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4070oo000oo0<? super T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
            this.OooOoO0 = r1;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
            OooO00o r0 = new OooO00o(this.OooOoO0, r4);
            r0.OooOo = r3;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(T r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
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
            java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
            int r1 = r3.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L6;
            com.ninja.engine.C1301an.OooOOO(r4);
        L11:
            com.ninja.engine.C1736hE r4 = com.ninja.engine.C1736hE.OooO00o;
            return r4;
        L6:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw r4;
        L8:
            com.ninja.engine.C1301an.OooOOO(r4);
            java.lang.Object r4 = r3.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0<T> r1 = r3.OooOoO0;
            r3.OooOo0o = 1;
            T r4 = (T) r4;
            com.ninja.engine.InterfaceC3787oOo00OOO r3 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r3;
            java.lang.Object r4 = r1.OooO0Oo(r4, r3);
            if (r4 != r0) goto L11;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo(r1, r2);
        }
    }

    public C1329bE(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r2, @InterfaceC1993ka InterfaceC3333oO0OoO r3) {
        this.OooOOoo = r3;
        this.OooOo00 = Xy.OooO0O0(r3);
        this.OooOo0 = new OooO00o(r2, null);
    }

    @Override // com.ninja.engine.InterfaceC4070oo000oo0
    @InterfaceC0687Ja
    public Object OooO0Oo(T r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r5) {
        Object r6 = C3021o0oOooOO.OooO0OO(this.OooOOoo, r4, this.OooOo00, this.OooOo0, r5);
        if (r6 != C4886ooooOo.OooOO0o()) goto L6;
        return r6;
    L6:
        return C1736hE.OooO00o;
    }
}
