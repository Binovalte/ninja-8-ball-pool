package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2966o0oOOooO<T, R> extends AbstractC2965o0oOOoo0<T, R> {

    @InterfaceC1993ka
    public final InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.o0oOOooO$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOoO;
        public final /* synthetic */ C2966o0oOOooO<T, R> OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.o0oOOooO$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0092OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ C1702gl.C1706OooO0oo<InterfaceC4709oooO> OooOOoo;
            public final /* synthetic */ C2966o0oOOooO<T, R> OooOo0;
            public final /* synthetic */ InterfaceC3366oO0o0O0 OooOo00;
            public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOo0O;

            /* JADX INFO: renamed from: com.ninja.engine.o0oOOooO$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0093OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                public final /* synthetic */ C2966o0oOOooO<T, R> OooOo;
                public int OooOo0o;
                public final /* synthetic */ T OooOoO;
                public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOoO0;

                /* JADX WARN: Multi-variable type inference failed */
                public C0093OooO00o(C2966o0oOOooO<T, R> r1, InterfaceC4070oo000oo0<? super R> r2, T r3, InterfaceC3787oOo00OOO<? super C0093OooO00o> r4) {
                    this.OooOo = r1;
                    this.OooOoO0 = r2;
                    this.OooOoO = r3;
                    super(2, r4);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
                    return new C0093OooO00o(this.OooOo, this.OooOoO0, this.OooOoO, r5);
                }

                @InterfaceC0687Ja
                public final Object Oooo(@InterfaceC1993ka InterfaceC3366oO0o0O0 r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return ((C0093OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object r5) {
                    Object r0 = C4886ooooOo.OooOO0o();
                    int r1 = this.OooOo0o;
                    if (r1 == 0) goto L8;
                    if (r1 != 1) goto L7;
                    C1301an.OooOOO(r5);
                L12:
                    return C1736hE.OooO00o;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L8:
                    C1301an.OooOOO(r5);
                    InterfaceC4245oo0OOO00 r6 = C2966o0oOOooO.OooOo0(this.OooOo);
                    InterfaceC4070oo000oo0<R> r2 = this.OooOoO0;
                    T r3 = this.OooOoO;
                    this.OooOo0o = 1;
                    if (r6.OooOo0o(r2, r3, this) != r0) goto L12;
                    return r0;
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC3366oO0o0O0 r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return Oooo(r1, r2);
                }
            }

            /* JADX INFO: renamed from: com.ninja.engine.o0oOOooO$OooO00o$OooO00o$OooO0O0 */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", i = {0, 0}, l = {30}, m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
            public static final class OooO0O0 extends AbstractC3293oO0O0ooO {
                public Object OooOo;
                public Object OooOo0O;
                public Object OooOo0o;
                public final /* synthetic */ C0092OooO00o<T> OooOoO;
                public /* synthetic */ Object OooOoO0;
                public int OooOoOO;

                /* JADX WARN: Multi-variable type inference failed */
                public OooO0O0(C0092OooO00o<? super T> r1, InterfaceC3787oOo00OOO<? super OooO0O0> r2) {
                    this.OooOoO = r1;
                    super(r2);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                    this.OooOoO0 = r2;
                    this.OooOoOO |= Integer.MIN_VALUE;
                    return this.OooOoO.OooO0Oo(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0092OooO00o(C1702gl.C1706OooO0oo<InterfaceC4709oooO> r1, InterfaceC3366oO0o0O0 r2, C2966o0oOOooO<T, R> r3, InterfaceC4070oo000oo0<? super R> r4) {
                this.OooOOoo = r1;
                this.OooOo00 = r2;
                this.OooOo0 = r3;
                this.OooOo0O = r4;
            }

            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r9) {
                if ((r9 instanceof OooO0O0) == false) goto L7;
                OooO0O0 r0 = (OooO0O0) r9;
                int r1 = r0.OooOoOO;
                if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                r0.OooOoOO = r1 - Integer.MIN_VALUE;
            L8:
                Object r10 = r0.OooOoO0;
                Object r2 = C4886ooooOo.OooOO0o();
                int r3 = r0.OooOoOO;
                if (r3 == 0) goto L14;
                if (r3 != 1) goto L13;
                InterfaceC4709oooO r11 = (InterfaceC4709oooO) r0.OooOo;
                r8 = (T) r0.OooOo0o;
                C0092OooO00o<T> r4 = (C0092OooO00o) r0.OooOo0O;
                C1301an.OooOOO(r10);
            L20:
                C1702gl.C1706OooO0oo<InterfaceC4709oooO> r12 = r4.OooOOoo;
                r12.OooOOoo = (T) C2816o0OoO0Oo.OooO0o0(r4.OooOo00, null, EnumC3371oO0o0OO0.OooOo0O, new C0093OooO00o(r4.OooOo0, r4.OooOo0O, r8, null), 1, null);
                return C1736hE.OooO00o;
            L13:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L14:
                C1301an.OooOOO(r10);
                InterfaceC4709oooO r13 = this.OooOOoo.OooOOoo;
                if (r13 == null) goto L19;
                r13.OooO0Oo(new C3029o0oo000O());
                r0.OooOo0O = this;
                r0.OooOo0o = r8;
                r0.OooOo = r13;
                r0.OooOoOO = 1;
                if (r13.Oooooo(r0) != r2) goto L19;
                return r2;
            L19:
                r4 = this;
            L7:
                r0 = new OooO0O0(this, r9);
                goto L8
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(C2966o0oOOooO<T, R> r1, InterfaceC4070oo000oo0<? super R> r2, InterfaceC3787oOo00OOO<? super OooO00o> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            OooO00o r0 = new OooO00o(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC3366oO0o0O0 r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.o0oOOooO$OooO00o for r7v1 'this'  com.ninja.engine.oOo00OOO
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r8) {
            java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
            int r1 = r7.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L6;
            com.ninja.engine.C1301an.OooOOO(r8);
        L11:
            com.ninja.engine.C1736hE r8 = com.ninja.engine.C1736hE.OooO00o;
            return r8;
        L6:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw r8;
        L8:
            com.ninja.engine.C1301an.OooOOO(r8);
            java.lang.Object r8 = r7.OooOo;
            com.ninja.engine.InterfaceC3366oO0o0O0 r8 = (com.ninja.engine.InterfaceC3366oO0o0O0) r8;
            com.ninja.engine.C1702gl.C1706OooO0oo r1 = new com.ninja.engine.C1702gl.C1706OooO0oo();
            com.ninja.engine.C2966o0oOOooO<T, R> r3 = r7.OooOoO0;
            com.ninja.engine.InterfaceC4066oo000oO<S> r4 = r3.OooOo0O;
            com.ninja.engine.InterfaceC4070oo000oo0<R> r6 = r7.OooOoO;
            com.ninja.engine.C2966o0oOOooO.OooO00o.C0092OooO00o r5 = new com.ninja.engine.C2966o0oOOooO.OooO00o.C0092OooO00o(r1, r8, r3, r6);
            r7.OooOo0o = 1;
            com.ninja.engine.C2966o0oOOooO.OooO00o.C0092OooO00o r5 = r5;
            com.ninja.engine.InterfaceC3787oOo00OOO r7 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r7;
            java.lang.Object r8 = r4.OooO00o(r5, r7);
            if (r8 != r0) goto L11;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC3366oO0o0O0 r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo(r1, r2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2966o0oOOooO(@InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r1, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r2, @InterfaceC1993ka InterfaceC3333oO0OoO r3, int r4, @InterfaceC1993ka EnumC2803o0Oo0oOo r5) {
        super(r2, r3, r4, r5);
        this.OooOo0o = r1;
    }

    public static final /* synthetic */ InterfaceC4245oo0OOO00 OooOo0(C2966o0oOOooO r0) {
        return r0.OooOo0o;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public AbstractC2948o0o0Ooo0<R> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO r8, int r9, @InterfaceC1993ka EnumC2803o0Oo0oOo r10) {
        return new C2966o0oOOooO(this.OooOo0o, this.OooOo0O, r8, r9, r10);
    }

    @Override // com.ninja.engine.AbstractC2965o0oOOoo0
    @InterfaceC0687Ja
    public Object OooOo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r4) {
        Object r5 = C3368oO0o0O0O.OooO0oO(new OooO00o(this, r3, null), r4);
        if (r5 != C4886ooooOo.OooOO0o()) goto L6;
        return r5;
    L6:
        return C1736hE.OooO00o;
    }

    public /* synthetic */ C2966o0oOOooO(InterfaceC4245oo0OOO00 r7, InterfaceC4066oo000oO r8, InterfaceC3333oO0OoO r9, int r10, EnumC2803o0Oo0oOo r11, int r12, C3469oOO000oo r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = C3750oOOooOo.OooOOoo;
    L5:
        InterfaceC3333oO0OoO r3 = r9;
        if ((r12 & 8) == 0) goto L8;
        int r4 = -2;
    L10:
        if ((r12 & 16) == 0) goto L12;
        r11 = EnumC2803o0Oo0oOo.OooOOoo;
    L12:
        this(r7, r8, r3, r4, r11);
        return;
    L8:
        r4 = r10;
        goto L10
    }
}
