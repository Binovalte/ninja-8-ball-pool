package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00OO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4130oo00OO0O {

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0O$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", i = {}, l = {214, C3475oOO00Oo0.OooOO0, 219, 225}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ InterfaceC5188sr OooOo;
        public int OooOo0o;
        public final /* synthetic */ B8<T> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoO0;
        public final /* synthetic */ T OooOoOO;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0O$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0126OooO00o extends Zw implements InterfaceC4244oo0OO0oo<Integer, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
            public /* synthetic */ int OooOo;
            public int OooOo0o;

            public C0126OooO00o(InterfaceC3787oOo00OOO<? super C0126OooO00o> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                C0126OooO00o c0126OooO00o = new C0126OooO00o(interfaceC3787oOo00OOO);
                c0126OooO00o.OooOo = ((Number) obj).intValue();
                return c0126OooO00o;
            }

            @InterfaceC0687Ja
            public final Object Oooo(int i, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
                return ((C0126OooO00o) OooOooo(Integer.valueOf(i), interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                C4721oooO00O0.OooOO0o();
                if (this.OooOo0o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
                return C2971o0oOo000.OooO00o(this.OooOo > 0);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(Integer num, InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
                return Oooo(num.intValue(), interfaceC3787oOo00OOO);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0O$OooO00o$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<EnumC5046qr, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ B8<T> OooOoO;
            public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoO0;
            public final /* synthetic */ T OooOoOO;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OO0O$OooO00o$OooO0O0$OooO00o, reason: collision with other inner class name */
            public /* synthetic */ class C0127OooO00o {
                public static final /* synthetic */ int[] OooO00o;

                static {
                    int[] iArr = new int[EnumC5046qr.values().length];
                    iArr[EnumC5046qr.START.ordinal()] = 1;
                    iArr[EnumC5046qr.STOP.ordinal()] = 2;
                    iArr[EnumC5046qr.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    OooO00o = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, B8<T> b8, T t, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
                this.OooOoO0 = interfaceC4066oo000oO;
                this.OooOoO = b8;
                this.OooOoOO = t;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
                oooO0O0.OooOo = obj;
                return oooO0O0;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka EnumC5046qr enumC5046qr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                return ((OooO0O0) OooOooo(enumC5046qr, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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
                    int i2 = C0127OooO00o.OooO00o[((EnumC5046qr) this.OooOo).ordinal()];
                    if (i2 == 1) {
                        InterfaceC4066oo000oO<T> interfaceC4066oo000oO = this.OooOoO0;
                        InterfaceC4066oo000oO interfaceC4066oo000oO2 = this.OooOoO;
                        this.OooOo0o = 1;
                        if (interfaceC4066oo000oO.OooO00o(interfaceC4066oo000oO2, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    } else if (i2 == 3) {
                        T t = this.OooOoOO;
                        if (t == C2147mr.OooO00o) {
                            this.OooOoO.OooO0oo();
                        } else {
                            this.OooOoO.OooOO0o(t);
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC5188sr interfaceC5188sr, InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, B8<T> b8, T t, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = interfaceC5188sr;
            this.OooOoO0 = interfaceC4066oo000oO;
            this.OooOoO = b8;
            this.OooOoOO = t;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO00o(this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0068 A[RETURN] */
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
            InterfaceC4066oo000oO<T> interfaceC4066oo000oO;
            InterfaceC4066oo000oO interfaceC4066oo000oO2;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        C1301an.OooOOO(obj);
                        interfaceC4066oo000oO = this.OooOoO0;
                        interfaceC4066oo000oO2 = this.OooOoO;
                        this.OooOo0o = 3;
                        if (interfaceC4066oo000oO.OooO00o(interfaceC4066oo000oO2, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    } else if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                C1301an.OooOOO(obj);
            } else {
                C1301an.OooOOO(obj);
                InterfaceC5188sr interfaceC5188sr = this.OooOo;
                InterfaceC5188sr.OooO00o oooO00o = InterfaceC5188sr.OooO00o;
                if (interfaceC5188sr == oooO00o.OooO0OO()) {
                    InterfaceC4066oo000oO<T> interfaceC4066oo000oO3 = this.OooOoO0;
                    InterfaceC4066oo000oO interfaceC4066oo000oO4 = this.OooOoO;
                    this.OooOo0o = 1;
                    if (interfaceC4066oo000oO3.OooO00o(interfaceC4066oo000oO4, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else if (this.OooOo == oooO00o.OooO0Oo()) {
                    InterfaceC1644fv<Integer> interfaceC1644fvOooOo = this.OooOoO.OooOo();
                    C0126OooO00o c0126OooO00o = new C0126OooO00o(null);
                    this.OooOo0o = 2;
                    if (C4081oo00O00o.o0ooOO0(interfaceC1644fvOooOo, c0126OooO00o, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    interfaceC4066oo000oO = this.OooOoO0;
                    interfaceC4066oo000oO2 = this.OooOoO;
                    this.OooOo0o = 3;
                    if (interfaceC4066oo000oO.OooO00o(interfaceC4066oo000oO2, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    InterfaceC4066oo000oO interfaceC4066oo000oOOooooo0 = C4081oo00O00o.Oooooo0(this.OooOo.OooO00o(this.OooOoO.OooOo()));
                    OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO0, this.OooOoO, this.OooOoOO, null);
                    this.OooOo0o = 4;
                    if (C4081oo00O00o.OooOoOO(interfaceC4066oo000oOOooooo0, oooO0O0, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0O$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", f = "Share.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0O$OooO0O0$OooO00o */
        public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ C1702gl.C1706OooO0oo<C8<T>> OooOOoo;
            public final /* synthetic */ InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> OooOo0;
            public final /* synthetic */ InterfaceC3366oO0o0O0 OooOo00;

            public OooO00o(C1702gl.C1706OooO0oo<C8<T>> c1706OooO0oo, InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> interfaceC4587ooOOoOoO) {
                this.OooOOoo = c1706OooO0oo;
                this.OooOo00 = interfaceC3366oO0o0O0;
                this.OooOo0 = interfaceC4587ooOOoOoO;
            }

            /* JADX WARN: Type inference failed for: r4v2, types: [T, com.ninja.engine.C8, com.ninja.engine.fv] */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C1736hE c1736hE;
                C8<T> c8 = this.OooOOoo.OooOOoo;
                if (c8 != null) {
                    c8.setValue(t);
                    c1736hE = C1736hE.OooO00o;
                } else {
                    c1736hE = null;
                }
                if (c1736hE == null) {
                    InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0 = this.OooOo00;
                    C1702gl.C1706OooO0oo<C8<T>> c1706OooO0oo = this.OooOOoo;
                    InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> interfaceC4587ooOOoOoO = this.OooOo0;
                    ?? r4 = (T) C1784hv.OooO00o(t);
                    interfaceC4587ooOOoOoO.o0OO00O(new C1007Rk(r4, C4775oooOO0oo.OooOoo0(interfaceC3366oO0o0O0.getCoroutineContext())));
                    c1706OooO0oo.OooOOoo = r4;
                }
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> interfaceC4587ooOOoOoO, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oO;
            this.OooOoO = interfaceC4587ooOOoOoO;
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

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.oo00OO0O$OooO0O0 for r6v1 'this'  com.ninja.engine.oOo00OOO
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r6.OooOo0o
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                com.ninja.engine.C1301an.OooOOO(r7)     // Catch: java.lang.Throwable -> Lf
                goto L37
            Lf:
                r7 = move-exception
                goto L3a
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L19:
                com.ninja.engine.C1301an.OooOOO(r7)
                java.lang.Object r7 = r6.OooOo
                com.ninja.engine.oO0o0O0 r7 = (com.ninja.engine.InterfaceC3366oO0o0O0) r7
                com.ninja.engine.gl$OooO0oo r1 = new com.ninja.engine.gl$OooO0oo     // Catch: java.lang.Throwable -> Lf
                r1.<init>()     // Catch: java.lang.Throwable -> Lf
                com.ninja.engine.oo000oO<T> r3 = r6.OooOoO0     // Catch: java.lang.Throwable -> Lf
                com.ninja.engine.oo00OO0O$OooO0O0$OooO00o r4 = new com.ninja.engine.oo00OO0O$OooO0O0$OooO00o     // Catch: java.lang.Throwable -> Lf
                com.ninja.engine.ooOOoOoO<com.ninja.engine.fv<T>> r5 = r6.OooOoO     // Catch: java.lang.Throwable -> Lf
                r4.<init>(r1, r7, r5)     // Catch: java.lang.Throwable -> Lf
                r6.OooOo0o = r2     // Catch: java.lang.Throwable -> Lf
                java.lang.Object r7 = r3.OooO00o(r4, r6)     // Catch: java.lang.Throwable -> Lf
                if (r7 != r0) goto L37
                return r0
            L37:
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            L3a:
                com.ninja.engine.ooOOoOoO<com.ninja.engine.fv<T>> r0 = r6.OooOoO
                r0.OooOO0O(r7)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4130oo00OO0O.OooO0O0.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1644fv<T> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC5188sr interfaceC5188sr, T t) {
        C5129rr c5129rrOooO0OO = OooO0OO(interfaceC4066oo000oO, 1);
        C8 c8OooO00o = C1784hv.OooO00o(t);
        return new C1007Rk(c8OooO00o, OooO0Oo(interfaceC3366oO0o0O0, c5129rrOooO0OO.OooO0Oo, c5129rrOooO0OO.OooO00o, c8OooO00o, interfaceC5188sr, t));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC2012kr<T> OooO00o(@InterfaceC1993ka B8<T> b8) {
        return new C0981Qk(b8, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1644fv<T> OooO0O0(@InterfaceC1993ka C8<T> c8) {
        return new C1007Rk(c8, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    public static final <T> C5129rr<T> OooO0OO(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, int i) {
        AbstractC2948o0o0Ooo0 abstractC2948o0o0Ooo0;
        InterfaceC4066oo000oO<T> interfaceC4066oo000oOOooOO0O;
        int iOooOo0 = C0555Ek.OooOo0(i, InterfaceC2944o0o0OoO.OooO0O0.OooO00o()) - i;
        if (!(interfaceC4066oo000oO instanceof AbstractC2948o0o0Ooo0) || (interfaceC4066oo000oOOooOO0O = (abstractC2948o0o0Ooo0 = (AbstractC2948o0o0Ooo0) interfaceC4066oo000oO).OooOO0O()) == null) {
            return new C5129rr<>(interfaceC4066oo000oO, iOooOo0, EnumC2803o0Oo0oOo.SUSPEND, C3750oOOooOo.OooOOoo);
        }
        int i2 = abstractC2948o0o0Ooo0.OooOo00;
        if (i2 != -3 && i2 != -2 && i2 != 0) {
            iOooOo0 = i2;
        } else if (abstractC2948o0o0Ooo0.OooOo0 == EnumC2803o0Oo0oOo.SUSPEND) {
            if (i2 == 0) {
                iOooOo0 = 0;
            }
        } else if (i == 0) {
            iOooOo0 = 1;
        } else {
            iOooOo0 = 0;
        }
        return new C5129rr<>(interfaceC4066oo000oOOooOO0O, iOooOo0, abstractC2948o0o0Ooo0.OooOo0, abstractC2948o0o0Ooo0.OooOOoo);
    }

    public static final <T> InterfaceC4709oooO OooO0Oo(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, B8<T> b8, InterfaceC5188sr interfaceC5188sr, T t) {
        return C2816o0OoO0Oo.OooO0Oo(interfaceC3366oO0o0O0, interfaceC3333oO0OoO, C4897ooooo0.OooO0oO(interfaceC5188sr, InterfaceC5188sr.OooO00o.OooO0OO()) ? EnumC3371oO0o0OO0.DEFAULT : EnumC3371oO0o0OO0.UNDISPATCHED, new OooO00o(interfaceC5188sr, interfaceC4066oo000oO, b8, t, null));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC2012kr<T> OooO0o(@InterfaceC1993ka InterfaceC2012kr<? extends T> interfaceC2012kr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new Dw(interfaceC2012kr, interfaceC4244oo0OO0oo);
    }

    public static final <T> void OooO0o0(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> interfaceC4587ooOOoOoO) {
        C2819o0OoO0oO.OooO0o(interfaceC3366oO0o0O0, interfaceC3333oO0OoO, null, new OooO0O0(interfaceC4066oo000oO, interfaceC4587ooOOoOoO, null), 2, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC2012kr<T> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC5188sr interfaceC5188sr, int i) {
        C5129rr c5129rrOooO0OO = OooO0OO(interfaceC4066oo000oO, i);
        B8 b8OooO00o = C2147mr.OooO00o(i, c5129rrOooO0OO.OooO0O0, c5129rrOooO0OO.OooO0OO);
        return new C0981Qk(b8OooO00o, OooO0Oo(interfaceC3366oO0o0O0, c5129rrOooO0OO.OooO0Oo, c5129rrOooO0OO.OooO00o, b8OooO00o, interfaceC5188sr, C2147mr.OooO00o));
    }

    public static /* synthetic */ InterfaceC2012kr OooO0oo(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC5188sr interfaceC5188sr, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return C4081oo00O00o.o0OoO0o(interfaceC4066oo000oO, interfaceC3366oO0o0O0, interfaceC5188sr, i);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super InterfaceC1644fv<? extends T>> interfaceC3787oOo00OOO) {
        C5129rr c5129rrOooO0OO = OooO0OO(interfaceC4066oo000oO, 1);
        InterfaceC4587ooOOoOoO interfaceC4587ooOOoOoOOooO0OO = oO00OO0O.OooO0OO(null, 1, null);
        OooO0o0(interfaceC3366oO0o0O0, c5129rrOooO0OO.OooO0Oo, c5129rrOooO0OO.OooO00o, interfaceC4587ooOOoOoOOooO0OO);
        return interfaceC4587ooOOoOoOOooO0OO.o00ooo(interfaceC3787oOo00OOO);
    }
}
