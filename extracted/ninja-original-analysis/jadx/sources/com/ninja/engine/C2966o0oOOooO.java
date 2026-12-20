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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0093OooO00o(C2966o0oOOooO<T, R> c2966o0oOOooO, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, T t, InterfaceC3787oOo00OOO<? super C0093OooO00o> interfaceC3787oOo00OOO) {
                    super(2, interfaceC3787oOo00OOO);
                    this.OooOo = c2966o0oOOooO;
                    this.OooOoO0 = interfaceC4070oo000oo0;
                    this.OooOoO = t;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                    return new C0093OooO00o(this.OooOo, this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                @InterfaceC0687Ja
                /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
                public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    return ((C0093OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    Object objOooOO0o = C4721oooO00O0.OooOO0o();
                    int i = this.OooOo0o;
                    if (i == 0) {
                        C1301an.OooOOO(obj);
                        InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00 = this.OooOo.OooOo0o;
                        InterfaceC4070oo000oo0<R> interfaceC4070oo000oo0 = this.OooOoO0;
                        T t = this.OooOoO;
                        this.OooOo0o = 1;
                        if (interfaceC4245oo0OOO00.OooOo0o(interfaceC4070oo000oo0, t, this) == objOooOO0o) {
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

            /* JADX INFO: renamed from: com.ninja.engine.o0oOOooO$OooO00o$OooO00o$OooO0O0 */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", i = {0, 0}, l = {30}, m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
            public static final class OooO0O0 extends AbstractC3293oO0O0ooO {
                public Object OooOo;
                public Object OooOo0O;
                public Object OooOo0o;
                public final /* synthetic */ C0092OooO00o<T> OooOoO;
                public /* synthetic */ Object OooOoO0;
                public int OooOoOO;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public OooO0O0(C0092OooO00o<? super T> c0092OooO00o, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                    this.OooOoO = c0092OooO00o;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOoO0 = obj;
                    this.OooOoOO |= Integer.MIN_VALUE;
                    return this.OooOoO.OooO0Oo(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0092OooO00o(C1702gl.C1706OooO0oo<InterfaceC4709oooO> c1706OooO0oo, InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, C2966o0oOOooO<T, R> c2966o0oOOooO, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0) {
                this.OooOOoo = c1706OooO0oo;
                this.OooOo00 = interfaceC3366oO0o0O0;
                this.OooOo0 = c2966o0oOOooO;
                this.OooOo0O = interfaceC4070oo000oo0;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO0O0 oooO0O0;
                C0092OooO00o<T> c0092OooO00o;
                if (interfaceC3787oOo00OOO instanceof OooO0O0) {
                    oooO0O0 = (OooO0O0) interfaceC3787oOo00OOO;
                    int i = oooO0O0.OooOoOO;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        oooO0O0.OooOoOO = i - Integer.MIN_VALUE;
                    } else {
                        oooO0O0 = new OooO0O0(this, interfaceC3787oOo00OOO);
                    }
                } else {
                    oooO0O0 = new OooO0O0(this, interfaceC3787oOo00OOO);
                }
                Object obj = oooO0O0.OooOoO0;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = oooO0O0.OooOoOO;
                if (i2 == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4709oooO interfaceC4709oooO = this.OooOOoo.OooOOoo;
                    if (interfaceC4709oooO != null) {
                        interfaceC4709oooO.OooO0Oo(new C3029o0oo000O());
                        oooO0O0.OooOo0O = this;
                        oooO0O0.OooOo0o = t;
                        oooO0O0.OooOo = interfaceC4709oooO;
                        oooO0O0.OooOoOO = 1;
                        if (interfaceC4709oooO.Oooooo(oooO0O0) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    }
                    c0092OooO00o = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t = (T) oooO0O0.OooOo0o;
                    c0092OooO00o = (C0092OooO00o) oooO0O0.OooOo0O;
                    C1301an.OooOOO(obj);
                }
                c0092OooO00o.OooOOoo.OooOOoo = (T) C2819o0OoO0oO.OooO0o(c0092OooO00o.OooOo00, null, EnumC3371oO0o0OO0.UNDISPATCHED, new C0093OooO00o(c0092OooO00o.OooOo0, c0092OooO00o.OooOo0O, t, null), 1, null);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(C2966o0oOOooO<T, R> c2966o0oOOooO, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = c2966o0oOOooO;
            this.OooOoO = interfaceC4070oo000oo0;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            oooO00o.OooOo = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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
            /*
                r7 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r7.OooOo0o
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                com.ninja.engine.C1301an.OooOOO(r8)
                goto L37
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                com.ninja.engine.C1301an.OooOOO(r8)
                java.lang.Object r8 = r7.OooOo
                com.ninja.engine.oO0o0O0 r8 = (com.ninja.engine.InterfaceC3366oO0o0O0) r8
                com.ninja.engine.gl$OooO0oo r1 = new com.ninja.engine.gl$OooO0oo
                r1.<init>()
                com.ninja.engine.o0oOOooO<T, R> r3 = r7.OooOoO0
                com.ninja.engine.oo000oO<S> r4 = r3.OooOo0O
                com.ninja.engine.o0oOOooO$OooO00o$OooO00o r5 = new com.ninja.engine.o0oOOooO$OooO00o$OooO00o
                com.ninja.engine.oo000oo0<R> r6 = r7.OooOoO
                r5.<init>(r1, r8, r3, r6)
                r7.OooOo0o = r2
                java.lang.Object r8 = r4.OooO00o(r5, r7)
                if (r8 != r0) goto L37
                return r0
            L37:
                com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2966o0oOOooO.OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2966o0oOOooO(@InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        super(interfaceC4066oo000oO, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
        this.OooOo0o = interfaceC4245oo0OOO00;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public AbstractC2948o0o0Ooo0<R> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return new C2966o0oOOooO(this.OooOo0o, this.OooOo0O, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.AbstractC2965o0oOOoo0
    @InterfaceC0687Ja
    public Object OooOo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO0oO = C3368oO0o0O0O.OooO0oO(new OooO00o(this, interfaceC4070oo000oo0, null), interfaceC3787oOo00OOO);
        return objOooO0oO == C4721oooO00O0.OooOO0o() ? objOooO0oO : C1736hE.OooO00o;
    }

    public /* synthetic */ C2966o0oOOooO(InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00, InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i2, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC4245oo0OOO00, interfaceC4066oo000oO, (i2 & 4) != 0 ? C3750oOOooOo.OooOOoo : interfaceC3333oO0OoO, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? EnumC2803o0Oo0oOo.SUSPEND : enumC2803o0Oo0oOo);
    }
}
