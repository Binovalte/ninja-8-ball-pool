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

            public C0126OooO00o(InterfaceC3787oOo00OOO<? super C0126OooO00o> r2) {
                super(2, r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r2, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r3) {
                C0126OooO00o r0 = new C0126OooO00o(r3);
                r0.OooOo = ((Number) r2).intValue();
                return r0;
            }

            @InterfaceC0687Ja
            public final Object Oooo(int r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> r2) {
                return ((C0126OooO00o) OooOooo(Integer.valueOf(r1), r2)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                C4886ooooOo.OooOO0o();
                if (this.OooOo0o != 0) goto L11;
                C1301an.OooOOO(r2);
                if (this.OooOo <= 0) goto L7;
                boolean r3 = true;
            L9:
                return C2971o0oOo000.OooO00o(r3);
            L7:
                r3 = false;
                goto L9
            L11:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(Integer r1, InterfaceC3787oOo00OOO<? super Boolean> r2) {
                return Oooo(r1.intValue(), r2);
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
                public static final /* synthetic */ int[] OooO00o = null;

                static {
                    int[] r0 = new int[EnumC5046qr.values().length];
                    r0[EnumC5046qr.OooOOoo.ordinal()] = 1;
                    r0[EnumC5046qr.OooOo00.ordinal()] = 2;
                    r0[EnumC5046qr.OooOo0.ordinal()] = 3;
                    OooO00o = r0;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4066oo000oO<? extends T> r1, B8<T> r2, T r3, InterfaceC3787oOo00OOO<? super OooO0O0> r4) {
                this.OooOoO0 = r1;
                this.OooOoO = r2;
                this.OooOoOO = r3;
                super(2, r4);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r6) {
                OooO0O0 r0 = new OooO0O0(this.OooOoO0, this.OooOoO, this.OooOoOO, r6);
                r0.OooOo = r5;
                return r0;
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka EnumC5046qr r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((OooO0O0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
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
            public final Object Oooo00O(@InterfaceC1993ka Object r4) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r4);
            L21:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r4);
                EnumC5046qr r5 = (EnumC5046qr) this.OooOo;
                int r6 = C0127OooO00o.OooO00o[r5.ordinal()];
                if (r6 != 1) goto L11;
                InterfaceC4066oo000oO<T> r7 = this.OooOoO0;
                InterfaceC4066oo000oO r2 = this.OooOoO;
                this.OooOo0o = 1;
                if (r7.OooO00o(r2, this) != r0) goto L21;
                return r0;
            L11:
                if (r6 != 3) goto L21;
                T r8 = this.OooOoOO;
                if (r8 != C2147mr.OooO00o) goto L16;
                this.OooOoO.OooO0oo();
                goto L21
            L16:
                this.OooOoO.OooOO0o(r8);
                goto L21
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(EnumC5046qr r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1, r2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC5188sr r1, InterfaceC4066oo000oO<? extends T> r2, B8<T> r3, T r4, InterfaceC3787oOo00OOO<? super OooO00o> r5) {
            this.OooOo = r1;
            this.OooOoO0 = r2;
            this.OooOoO = r3;
            this.OooOoOO = r4;
            super(2, r5);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r8) {
            return new OooO00o(this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO, r8);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC3366oO0o0O0 r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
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
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L13;
            if (r1 == 1) goto L12;
            if (r1 == 2) goto L11;
            if (r1 == 3) goto L12;
            if (r1 == 4) goto L12;
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L11:
            C1301an.OooOOO(r8);
        L23:
            InterfaceC4066oo000oO<T> r9 = this.OooOoO0;
            InterfaceC4066oo000oO r2 = this.OooOoO;
            this.OooOo0o = 3;
            if (r9.OooO00o(r2, this) != r0) goto L30;
            return r0;
        L30:
            return C1736hE.OooO00o;
        L12:
            C1301an.OooOOO(r8);
            goto L30
        L13:
            C1301an.OooOOO(r8);
            InterfaceC5188sr r10 = this.OooOo;
            InterfaceC5188sr.OooO00o r3 = InterfaceC5188sr.OooO00o;
            if (r10 != r3.OooO0OO()) goto L19;
            InterfaceC4066oo000oO<T> r11 = this.OooOoO0;
            InterfaceC4066oo000oO r4 = this.OooOoO;
            this.OooOo0o = 1;
            if (r11.OooO00o(r4, this) != r0) goto L30;
            return r0;
        L19:
            if (this.OooOo != r3.OooO0Oo()) goto L26;
            InterfaceC1644fv<Integer> r12 = this.OooOoO.OooOo();
            C0126OooO00o r5 = new C0126OooO00o(null);
            this.OooOo0o = 2;
            if (C4081oo00O00o.o0ooOO0(r12, r5, this) != r0) goto L23;
            return r0;
        L26:
            InterfaceC4066oo000oO r13 = C4081oo00O00o.Oooooo0(this.OooOo.OooO00o(this.OooOoO.OooOo()));
            OooO0O0 r6 = new OooO0O0(this.OooOoO0, this.OooOoO, this.OooOoOO, null);
            this.OooOo0o = 4;
            if (C4081oo00O00o.OooOoOO(r13, r6, this) != r0) goto L30;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC3366oO0o0O0 r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo(r1, r2);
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

            public OooO00o(C1702gl.C1706OooO0oo<C8<T>> r1, InterfaceC3366oO0o0O0 r2, InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> r3) {
                this.OooOOoo = r1;
                this.OooOo00 = r2;
                this.OooOo0 = r3;
            }

            /* JADX WARN: Type inference failed for: r4v2, types: [T, com.ninja.engine.C8, com.ninja.engine.fv] */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                C8<T> r6 = this.OooOOoo.OooOOoo;
                if (r6 == null) goto L5;
                r6.setValue(r4);
                C1736hE r7 = C1736hE.OooO00o;
            L6:
                if (r7 != null) goto L9;
                InterfaceC3366oO0o0O0 r8 = this.OooOo00;
                C1702gl.C1706OooO0oo<C8<T>> r0 = this.OooOOoo;
                InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> r1 = this.OooOo0;
                ?? r9 = (T) C1784hv.OooO00o(r4);
                r1.o0OO00O(new C1007Rk(r9, C4775oooOO0oo.OooOoo0(r8.o000oOoO())));
                r0.OooOOoo = r9;
            L9:
                return C1736hE.OooO00o;
            L5:
                r7 = null;
                goto L6
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4066oo000oO<? extends T> r1, InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> r2, InterfaceC3787oOo00OOO<? super OooO0O0> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            OooO0O0 r0 = new OooO0O0(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC3366oO0o0O0 r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO0O0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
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
            java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
            int r1 = r6.OooOo0o;
            if (r1 == 0) goto L11;
            if (r1 != 1) goto L9;
            com.ninja.engine.C1301an.OooOOO(r7);     // Catch: java.lang.Throwable -> L7
        L15:
            com.ninja.engine.C1736hE r7 = com.ninja.engine.C1736hE.OooO00o;
            return r7;
        L9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw r7;
        L11:
            com.ninja.engine.C1301an.OooOOO(r7);
            java.lang.Object r7 = r6.OooOo;
            com.ninja.engine.InterfaceC3366oO0o0O0 r7 = (com.ninja.engine.InterfaceC3366oO0o0O0) r7;
            com.ninja.engine.C1702gl.C1706OooO0oo r1 = new com.ninja.engine.C1702gl.C1706OooO0oo();     // Catch: java.lang.Throwable -> L7
            com.ninja.engine.InterfaceC4066oo000oO<T> r3 = r6.OooOoO0;     // Catch: java.lang.Throwable -> L7
            com.ninja.engine.InterfaceC4587ooOOoOoO<com.ninja.engine.InterfaceC1644fv<T>> r5 = r6.OooOoO;     // Catch: java.lang.Throwable -> L7
            com.ninja.engine.C4130oo00OO0O.OooO0O0.OooO00o r4 = new com.ninja.engine.C4130oo00OO0O.OooO0O0.OooO00o(r1, r7, r5);     // Catch: java.lang.Throwable -> L7
            r6.OooOo0o = 1;     // Catch: java.lang.Throwable -> L7
            com.ninja.engine.C4130oo00OO0O.OooO0O0.OooO00o r4 = r4;
            com.ninja.engine.InterfaceC3787oOo00OOO r6 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r6;
            java.lang.Object r7 = r3.OooO00o(r4, r6);     // Catch: java.lang.Throwable -> L7
            if (r7 != r0) goto L15;
            return r0;
        L7:
            r7 = move-exception;
            com.ninja.engine.InterfaceC4587ooOOoOoO<com.ninja.engine.InterfaceC1644fv<T>> r0 = r6.OooOoO;
            r0.OooOO0O(r7);
            throw r7;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC3366oO0o0O0 r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo(r1, r2);
        }
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1644fv<T> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r7, @InterfaceC1993ka InterfaceC3366oO0o0O0 r8, @InterfaceC1993ka InterfaceC5188sr r9, T r10) {
        C5129rr r11 = OooO0OO(r7, 1);
        C8 r6 = C1784hv.OooO00o(r10);
        return new C1007Rk(r6, OooO0Oo(r8, r11.OooO0Oo, r11.OooO00o, r6, r9, r10));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC2012kr<T> OooO00o(@InterfaceC1993ka B8<T> r2) {
        return new C0981Qk(r2, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1644fv<T> OooO0O0(@InterfaceC1993ka C8<T> r2) {
        return new C1007Rk(r2, null);
    }

    public static final <T> C5129rr<T> OooO0OO(InterfaceC4066oo000oO<? extends T> r7, int r8) {
        int r0 = C0501Ck.OooOo0(r8, InterfaceC2944o0o0OoO.OooO0O0.OooO00o()) - r8;
        if ((r7 instanceof AbstractC2948o0o0Ooo0) == false) goto L21;
        AbstractC2948o0o0Ooo0 r1 = (AbstractC2948o0o0Ooo0) r7;
        InterfaceC4066oo000oO<T> r2 = r1.OooOO0O();
        if (r2 == null) goto L21;
        int r3 = r1.OooOo00;
        if (r3 == (-3)) goto L13;
        if (r3 == (-2)) goto L13;
        if (r3 == 0) goto L13;
        r0 = r3;
    L19:
        return new C5129rr(r2, r0, r1.OooOo0, r1.OooOOoo);
    L13:
        if (r1.OooOo0 != EnumC2803o0Oo0oOo.OooOOoo) goto L16;
        if (r3 != 0) goto L19;
    L15:
        r0 = 0;
        goto L19
    L16:
        if (r8 != 0) goto L15;
        r0 = 1;
    L21:
        return new C5129rr(r7, r0, EnumC2803o0Oo0oOo.OooOOoo, C3750oOOooOo.OooOOoo);
    }

    public static final <T> InterfaceC4709oooO OooO0Oo(InterfaceC3366oO0o0O0 r8, InterfaceC3333oO0OoO r9, InterfaceC4066oo000oO<? extends T> r10, B8<T> r11, InterfaceC5188sr r12, T r13) {
        if (C4897ooooo0.OooO0oO(r12, InterfaceC5188sr.OooO00o.OooO0OO()) == false) goto L5;
        EnumC3371oO0o0OO0 r0 = EnumC3371oO0o0OO0.OooOOoo;
    L7:
        return C2816o0OoO0Oo.OooO0Oo(r8, r9, r0, new OooO00o(r12, r10, r11, r13, null));
    L5:
        r0 = EnumC3371oO0o0OO0.OooOo0O;
        goto L7
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC2012kr<T> OooO0o(@InterfaceC1993ka InterfaceC2012kr<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2) {
        return new Dw(r1, r2);
    }

    public static final <T> void OooO0o0(InterfaceC3366oO0o0O0 r6, InterfaceC3333oO0OoO r7, InterfaceC4066oo000oO<? extends T> r8, InterfaceC4587ooOOoOoO<InterfaceC1644fv<T>> r9) {
        C2816o0OoO0Oo.OooO0o0(r6, r7, null, new OooO0O0(r8, r9, null), 2, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC2012kr<T> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r8, @InterfaceC1993ka InterfaceC3366oO0o0O0 r9, @InterfaceC1993ka InterfaceC5188sr r10, int r11) {
        C5129rr r12 = OooO0OO(r8, r11);
        B8 r13 = C2147mr.OooO00o(r11, r12.OooO0O0, r12.OooO0OO);
        return new C0981Qk(r13, OooO0Oo(r9, r12.OooO0Oo, r12.OooO00o, r13, r10, C2147mr.OooO00o));
    }

    public static /* synthetic */ InterfaceC2012kr OooO0oo(InterfaceC4066oo000oO r0, InterfaceC3366oO0o0O0 r1, InterfaceC5188sr r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = 0;
    L6:
        return C4081oo00O00o.o0OoO0o(r0, r1, r2, r3);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r2, @InterfaceC1993ka InterfaceC3366oO0o0O0 r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super InterfaceC1644fv<? extends T>> r4) {
        C5129rr r5 = OooO0OO(r2, 1);
        InterfaceC4587ooOOoOoO r0 = oO00OO0O.OooO0OO(null, 1, null);
        OooO0o0(r3, r5.OooO0Oo, r5.OooO00o, r0);
        return r0.o00ooo(r4);
    }
}
