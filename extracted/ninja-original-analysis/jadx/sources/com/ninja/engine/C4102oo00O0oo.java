package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4102oo00O0oo {
    public static final int OooO00o = C2222nx.OooO0O0(C4081oo00O00o.OooO00o, 16, 1, Integer.MAX_VALUE);

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO00o */
    public static final class OooO00o<R> implements InterfaceC4066oo000oO<InterfaceC4066oo000oO<? extends R>> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0122OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;
            public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2", f = "Merge.kt", i = {}, l = {223, 223}, m = "emit", n = {}, s = {})
            public static final class C0123OooO00o extends AbstractC3293oO0O0ooO {
                public Object OooOo;
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;

                public C0123OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return C0122OooO00o.this.OooO0Oo(null, this);
                }
            }

            public C0122OooO00o(InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
                this.OooOOoo = interfaceC4070oo000oo0;
                this.OooOo00 = interfaceC4244oo0OO0oo;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                C0123OooO00o c0123OooO00o;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
                if (interfaceC3787oOo00OOO instanceof C0123OooO00o) {
                    c0123OooO00o = (C0123OooO00o) interfaceC3787oOo00OOO;
                    int i = c0123OooO00o.OooOo0o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0123OooO00o.OooOo0o = i - Integer.MIN_VALUE;
                    } else {
                        c0123OooO00o = new C0123OooO00o(interfaceC3787oOo00OOO);
                    }
                } else {
                    c0123OooO00o = new C0123OooO00o(interfaceC3787oOo00OOO);
                }
                Object obj2 = c0123OooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = c0123OooO00o.OooOo0o;
                if (i2 != 0) {
                    if (i2 == 1) {
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) c0123OooO00o.OooOo;
                        C1301an.OooOOO(obj2);
                        interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj2);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj2);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = this.OooOOoo;
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOo00;
                c0123OooO00o.OooOo = interfaceC4070oo000oo2;
                c0123OooO00o.OooOo0o = 1;
                Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(obj, c0123OooO00o);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                obj2 = objOoooo00;
                interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
                c0123OooO00o.OooOo = null;
                c0123OooO00o.OooOo0o = 2;
                if (interfaceC4070oo000oo0.OooO0Oo(obj2, c0123OooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO00o(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new C0122OooO00o(interfaceC4070oo000oo0, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", f = "Merge.kt", i = {}, l = {190, 190}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, T t, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO, interfaceC3787oOo00OOO);
            oooO0O0.OooOo = interfaceC4070oo000oo0;
            oooO0O0.OooOoO0 = t;
            return oooO0O0.Oooo00O(C1736hE.OooO00o);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.oo00O0oo$OooO0O0<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r5.OooOo0o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                com.ninja.engine.C1301an.OooOOO(r6)
                goto L47
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.OooOo
                com.ninja.engine.oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1
                com.ninja.engine.C1301an.OooOOO(r6)
                goto L39
            L22:
                com.ninja.engine.C1301an.OooOOO(r6)
                java.lang.Object r6 = r5.OooOo
                r1 = r6
                com.ninja.engine.oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1
                java.lang.Object r6 = r5.OooOoO0
                com.ninja.engine.oo0OO0oo<T, com.ninja.engine.oOo00OOO<? super com.ninja.engine.oo000oO<? extends R>>, java.lang.Object> r4 = r5.OooOoO
                r5.OooOo = r1
                r5.OooOo0o = r3
                java.lang.Object r6 = r4.Ooooo00(r6, r5)
                if (r6 != r0) goto L39
                return r0
            L39:
                com.ninja.engine.oo000oO r6 = (com.ninja.engine.InterfaceC4066oo000oO) r6
                r3 = 0
                r5.OooOo = r3
                r5.OooOo0o = r2
                java.lang.Object r6 = com.ninja.engine.C4081oo00O00o.ooOO(r1, r6, r5)
                if (r6 != r0) goto L47
                return r0
            L47:
                com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4102oo00O0oo.OooO0O0.Oooo00O(java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.oo00O0oo$OooO0O0<R, T> for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object OoooOoO(@com.ninja.engine.InterfaceC1993ka java.lang.Object r3) {
            /*
                r2 = this;
                java.lang.Object r3 = r2.OooOo
                com.ninja.engine.oo000oo0 r3 = (com.ninja.engine.InterfaceC4070oo000oo0) r3
                java.lang.Object r0 = r2.OooOoO0
                com.ninja.engine.oo0OO0oo<T, com.ninja.engine.oOo00OOO<? super com.ninja.engine.oo000oO<? extends R>>, java.lang.Object> r1 = r2.OooOoO
                java.lang.Object r0 = r1.Ooooo00(r0, r2)
                com.ninja.engine.oo000oO r0 = (com.ninja.engine.InterfaceC4066oo000oO) r0
                r1 = 0
                com.ninja.engine.C4631ooOoO000.OooO0o0(r1)
                com.ninja.engine.C4081oo00O00o.ooOO(r3, r0, r2)
                r3 = 1
                com.ninja.engine.C4631ooOoO000.OooO0o0(r3)
                com.ninja.engine.hE r3 = com.ninja.engine.C1736hE.OooO00o
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4102oo00O0oo.OooO0O0.OoooOoO(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0OO */
    public static final class OooO0OO<R> implements InterfaceC4066oo000oO<InterfaceC4066oo000oO<? extends R>> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0OO$OooO00o */
        public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;
            public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0OO$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2", f = "Merge.kt", i = {}, l = {223, 223}, m = "emit", n = {}, s = {})
            public static final class C0124OooO00o extends AbstractC3293oO0O0ooO {
                public Object OooOo;
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;

                public C0124OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return OooO00o.this.OooO0Oo(null, this);
                }
            }

            public OooO00o(InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
                this.OooOOoo = interfaceC4070oo000oo0;
                this.OooOo00 = interfaceC4244oo0OO0oo;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                C0124OooO00o c0124OooO00o;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
                if (interfaceC3787oOo00OOO instanceof C0124OooO00o) {
                    c0124OooO00o = (C0124OooO00o) interfaceC3787oOo00OOO;
                    int i = c0124OooO00o.OooOo0o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0124OooO00o.OooOo0o = i - Integer.MIN_VALUE;
                    } else {
                        c0124OooO00o = new C0124OooO00o(interfaceC3787oOo00OOO);
                    }
                } else {
                    c0124OooO00o = new C0124OooO00o(interfaceC3787oOo00OOO);
                }
                Object obj2 = c0124OooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = c0124OooO00o.OooOo0o;
                if (i2 != 0) {
                    if (i2 == 1) {
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) c0124OooO00o.OooOo;
                        C1301an.OooOOO(obj2);
                        interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj2);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj2);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = this.OooOOoo;
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOo00;
                c0124OooO00o.OooOo = interfaceC4070oo000oo2;
                c0124OooO00o.OooOo0o = 1;
                Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(obj, c0124OooO00o);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                obj2 = objOoooo00;
                interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
                c0124OooO00o.OooOo = null;
                c0124OooO00o.OooOo0o = 2;
                if (interfaceC4070oo000oo0.OooO0Oo(obj2, c0124OooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO0OO(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooO00o(interfaceC4070oo000oo0, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4103OooO0Oo<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;

        public C4103OooO0Oo(InterfaceC4066oo000oO interfaceC4066oo000oO) {
            this.OooOOoo = interfaceC4066oo000oO;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new C4104OooO0o0(interfaceC4070oo000oo0), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", i = {}, l = {214, 214}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0o<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO0o> interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, T t, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO0o oooO0o = new OooO0o(this.OooOoO, interfaceC3787oOo00OOO);
            oooO0o.OooOo = interfaceC4070oo000oo0;
            oooO0o.OooOoO0 = t;
            return oooO0o.Oooo00O(C1736hE.OooO00o);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.oo00O0oo$OooO0o<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r5.OooOo0o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                com.ninja.engine.C1301an.OooOOO(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.OooOo
                com.ninja.engine.oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1
                com.ninja.engine.C1301an.OooOOO(r6)
                goto L39
            L22:
                com.ninja.engine.C1301an.OooOOO(r6)
                java.lang.Object r6 = r5.OooOo
                r1 = r6
                com.ninja.engine.oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1
                java.lang.Object r6 = r5.OooOoO0
                com.ninja.engine.oo0OO0oo<T, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r4 = r5.OooOoO
                r5.OooOo = r1
                r5.OooOo0o = r3
                java.lang.Object r6 = r4.Ooooo00(r6, r5)
                if (r6 != r0) goto L39
                return r0
            L39:
                r3 = 0
                r5.OooOo = r3
                r5.OooOo0o = r2
                java.lang.Object r6 = r1.OooO0Oo(r6, r5)
                if (r6 != r0) goto L45
                return r0
            L45:
                com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4102oo00O0oo.OooO0o.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0o0, reason: case insensitive filesystem */
    public static final class C4104OooO0o0<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0o0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$1$1", f = "Merge.kt", i = {}, l = {80}, m = "emit", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;
            public final /* synthetic */ C4104OooO0o0<T> OooOo0o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4104OooO0o0<? super T> c4104OooO0o0, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo0o = c4104OooO0o0;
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
        public C4104OooO0o0(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0) {
            this.OooOOoo = interfaceC4070oo000oo0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public final Object OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0 = this.OooOOoo;
                oooO00o.OooOo = 1;
                if (C4081oo00O00o.ooOO(interfaceC4070oo000oo0, interfaceC4066oo000oO, oooO00o) == objOooOO0o) {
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

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C4081oo00O00o.o000000o(new OooO00o(interfaceC4066oo000oO, interfaceC4244oo0OO0oo));
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C4081oo00O00o.o000o0Oo(interfaceC4066oo000oO, new OooO0O0(interfaceC4244oo0OO0oo, null));
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, int i, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C4081oo00O00o.o00000(new OooO0OO(interfaceC4066oo000oO, interfaceC4244oo0OO0oo), i);
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooO0Oo(InterfaceC4066oo000oO interfaceC4066oo000oO, int i, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = OooO00o;
        }
        return C4081oo00O00o.o000OOo(interfaceC4066oo000oO, i, interfaceC4244oo0OO0oo);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends InterfaceC4066oo000oO<? extends T>> interfaceC4066oo000oO, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(("Expected positive concurrency level, but had " + i).toString());
        }
        if (i == 1) {
            return C4081oo00O00o.o000000o(interfaceC4066oo000oO);
        }
        return new C2963o0oOOoOo(interfaceC4066oo000oO, i, null, 0, null, 28, null);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends InterfaceC4066oo000oO<? extends T>> interfaceC4066oo000oO) {
        return new C4103OooO0Oo(interfaceC4066oo000oO);
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooO0oO(InterfaceC4066oo000oO interfaceC4066oo000oO, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = OooO00o;
        }
        return C4081oo00O00o.o00000(interfaceC4066oo000oO, i);
    }

    public static final int OooO0oo() {
        return OooO00o;
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public static final <T, R> InterfaceC4066oo000oO<R> OooOO0O(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C4081oo00O00o.o000o0Oo(interfaceC4066oo000oO, new OooO0o(interfaceC4244oo0OO0oo, null));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOO0o(@InterfaceC1993ka Iterable<? extends InterfaceC4066oo000oO<? extends T>> iterable) {
        return new C2972o0oOo00O(iterable, null, 0, null, 14, null);
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public static final <T, R> InterfaceC4066oo000oO<R> OooOOO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        return new C2966o0oOOooO(interfaceC4245oo0OOO00, interfaceC4066oo000oO, null, 0, null, 28, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T>... interfaceC4066oo000oOArr) {
        return C4081oo00O00o.o0000OOO(C2585o0O000o.o00oOoOo(interfaceC4066oo000oOArr));
    }

    @InterfaceC4140oo00OOOo
    public static /* synthetic */ void OooO() {
    }

    @InterfaceC4140oo00OOOo
    public static /* synthetic */ void OooOO0() {
    }
}
