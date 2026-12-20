package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4084oo00O0OO {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO00o */
    public static final class OooO00o<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, Long> {
        public final /* synthetic */ long OooOo00;

        public OooO00o(long r1) {
            this.OooOo00 = r1;
            super(1);
        }

        @InterfaceC1993ka
        public final Long OooO0OO(T r3) {
            return Long.valueOf(this.OooOo00);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Long OooOoO(Object r1) {
            return OooO0OO(r1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0O0 */
    public static final class OooO0O0<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, Long> {
        public final /* synthetic */ InterfaceC4234oo0OO00<T, C3664oOOo00o0> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4234oo0OO00<? super T, C3664oOOo00o0> r1) {
            this.OooOo00 = r1;
            super(1);
        }

        @InterfaceC1993ka
        public final Long OooO0OO(T r3) {
            return Long.valueOf(C3492oOO0O00o.OooO0o0(this.OooOo00.OooOoO(r3).o0OO00O()));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Long OooOoO(Object r1) {
            return OooO0OO(r1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {222, 355}, m = "invokeSuspend", n = {"downstream", C0269OooOOo.OooO0oO, "lastValue", "timeoutMillis", "downstream", C0269OooOOo.OooO0oO, "lastValue", "timeoutMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    public static final class OooO0OO<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC3366oO0o0O0, InterfaceC4070oo000oo0<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public int OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoo;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, Long> OooOoo0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0OO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4234oo0OO00<InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOo;
            public int OooOo0o;
            public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOoO0;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC4070oo000oo0<? super T> r1, C1702gl.C1706OooO0oo<Object> r2, InterfaceC3787oOo00OOO<? super OooO00o> r3) {
                this.OooOo = r1;
                this.OooOoO0 = r2;
                super(1, r3);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ Object OooOoO(InterfaceC3787oOo00OOO<? super C1736hE> r1) {
                return Oooo(r1);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOoOO(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                return new OooO00o(this.OooOo, this.OooOoO0, r4);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((OooO00o) OooOoOO(r2)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r6) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r6);
            L14:
                this.OooOoO0.OooOOoo = null;
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r6);
                InterfaceC4070oo000oo0<T> r7 = this.OooOo;
                C1514dx r2 = C0650Ia.OooO00o;
                T r4 = this.OooOoO0.OooOOoo;
                if (r4 != r2) goto L11;
                r4 = null;
            L11:
                this.OooOo0o = 1;
                if (r7.OooO0Oo(r4, this) != r0) goto L14;
                return r0;
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0OO$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", i = {0}, l = {243}, m = "invokeSuspend", n = {"$this$onFailure_u2dWpGqRn0$iv"}, s = {"L$0"})
        public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<C2969o0oOo0<? extends Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public int OooOo;
            public Object OooOo0o;
            public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOoO;
            public /* synthetic */ Object OooOoO0;
            public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOoOO;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(C1702gl.C1706OooO0oo<Object> r1, InterfaceC4070oo000oo0<? super T> r2, InterfaceC3787oOo00OOO<? super OooO0O0> r3) {
                this.OooOoO = r1;
                this.OooOoOO = r2;
                super(2, r3);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
                OooO0O0 r0 = new OooO0O0(this.OooOoO, this.OooOoOO, r5);
                r0.OooOoO0 = r4;
                return r0;
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka Object r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((OooO0O0) OooOooo(C2969o0oOo0.OooO0O0(r1), r2)).Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference failed for: r7v6, types: [T, com.ninja.engine.dx] */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.oo00O0OO$OooO0OO$OooO0O0 for r6v1 'this'  com.ninja.engine.oOo00OOO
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
                int r1 = r6.OooOo;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L6;
                java.lang.Object r0 = r6.OooOo0o;
                com.ninja.engine.C1702gl.C1706OooO0oo<java.lang.Object> r0 = (com.ninja.engine.C1702gl.C1706OooO0oo) r0;
                com.ninja.engine.C1301an.OooOOO(r7);
            L24:
                com.ninja.engine.C1702gl.C1706OooO0oo<java.lang.Object> r1 = r0;
            L25:
                ?? r7 = com.ninja.engine.C0650Ia.OooO0OO;
                r1.OooOOoo = r7;
            L27:
                com.ninja.engine.C1736hE r7 = com.ninja.engine.C1736hE.OooO00o;
                return r7;
            L6:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw r7;
            L8:
                com.ninja.engine.C1301an.OooOOO(r7);
                java.lang.Object r7 = r6.OooOoO0;
                com.ninja.engine.C2969o0oOo0 r7 = (com.ninja.engine.C2969o0oOo0) r7;
                java.lang.Object r7 = r7.OooOOOO();
                T r7 = (T) r7;
                r1 = r6.OooOoO;
                boolean r3 = r7 instanceof com.ninja.engine.C2969o0oOo0.OooO0OO;
                if (r3 == true) goto L11;
                r1.OooOOoo = r7;
            L11:
                com.ninja.engine.InterfaceC4070oo000oo0<T> r4 = r6.OooOoOO;
                if (r3 == false) goto L27;
                java.lang.Throwable r3 = com.ninja.engine.C2969o0oOo0.OooO0o(r7);
                if (r3 != null) goto L26;
                java.lang.Object r3 = r1.OooOOoo;
                if (r3 == null) goto L25;
                com.ninja.engine.C1514dx r5 = com.ninja.engine.C0650Ia.OooO00o;
                if (r3 != r5) goto L20;
                r3 = null;
            L20:
                r6.OooOoO0 = r7;
                r6.OooOo0o = r1;
                r6.OooOo = 1;
                T r3 = (T) r3;
                com.ninja.engine.InterfaceC3787oOo00OOO r6 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r6;
                java.lang.Object r7 = r4.OooO0Oo(r3, r6);
                if (r7 != r0) goto L23;
                return r0;
            L23:
                r0 = r1;
                goto L24
            L26:
                throw r3;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(C2969o0oOo0<? extends Object> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1.OooOOOO(), r2);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0OO$OooO0OO, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0116OooO0OO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoO0;

            /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0OO$OooO0OO$OooO00o */
            public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
                public final /* synthetic */ InterfaceC0950Ph<Object> OooOOoo;

                /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0OO$OooO0OO$OooO00o$OooO00o, reason: collision with other inner class name */
                @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", i = {}, l = {211}, m = "emit", n = {}, s = {})
                public static final class C0117OooO00o extends AbstractC3293oO0O0ooO {
                    public int OooOo;
                    public /* synthetic */ Object OooOo0O;
                    public final /* synthetic */ OooO00o<T> OooOo0o;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C0117OooO00o(OooO00o<? super T> r1, InterfaceC3787oOo00OOO<? super C0117OooO00o> r2) {
                        this.OooOo0o = r1;
                        super(r2);
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC0687Ja
                    public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                        this.OooOo0O = r2;
                        this.OooOo |= Integer.MIN_VALUE;
                        return this.OooOo0o.OooO0Oo(null, this);
                    }
                }

                public OooO00o(InterfaceC0950Ph<Object> r1) {
                    this.OooOOoo = r1;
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
                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
                    if ((r6 instanceof C0117OooO00o) == false) goto L7;
                    C0117OooO00o r0 = (C0117OooO00o) r6;
                    int r1 = r0.OooOo;
                    if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                    r0.OooOo = r1 - Integer.MIN_VALUE;
                L8:
                    Object r7 = r0.OooOo0O;
                    Object r2 = C4886ooooOo.OooOO0o();
                    int r3 = r0.OooOo;
                    if (r3 == 0) goto L14;
                    if (r3 != 1) goto L13;
                    C1301an.OooOOO(r7);
                L21:
                    return C1736hE.OooO00o;
                L13:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L14:
                    C1301an.OooOOO(r7);
                    InterfaceC0950Ph<Object> r8 = this.OooOOoo;
                    if (r5 != null) goto L17;
                    r5 = (T) C0650Ia.OooO00o;
                L17:
                    r0.OooOo = 1;
                    if (r8.OoooOOo(r5, r0) != r2) goto L21;
                    return r2;
                L7:
                    r0 = new C0117OooO00o(this, r6);
                    goto L8
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0116OooO0OO(InterfaceC4066oo000oO<? extends T> r1, InterfaceC3787oOo00OOO<? super C0116OooO0OO> r2) {
                this.OooOoO0 = r1;
                super(2, r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                C0116OooO0OO r0 = new C0116OooO0OO(this.OooOoO0, r4);
                r0.OooOo = r3;
                return r0;
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC0950Ph<Object> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((C0116OooO0OO) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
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
                InterfaceC0950Ph r6 = (InterfaceC0950Ph) this.OooOo;
                InterfaceC4066oo000oO<T> r2 = this.OooOoO0;
                OooO00o r3 = new OooO00o(r6);
                this.OooOo0o = 1;
                if (r2.OooO00o(r3, this) != r0) goto L12;
                return r0;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC0950Ph<? super Object> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1, r2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4234oo0OO00<? super T, Long> r1, InterfaceC4066oo000oO<? extends T> r2, InterfaceC3787oOo00OOO<? super OooO0OO> r3) {
            this.OooOoo0 = r1;
            this.OooOoo = r2;
            super(3, r3);
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(InterfaceC3366oO0o0O0 r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            return Oooo(r1, (InterfaceC4070oo000oo0) r2, r3);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC3366oO0o0O0 r4, @InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r5, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r6) {
            OooO0OO r0 = new OooO0OO(this.OooOoo0, this.OooOoo, r6);
            r0.OooOoO = r4;
            r0.OooOoOO = r5;
            return r0.Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r15) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOoO0;
            if (r1 == 0) goto L11;
            if (r1 == 1) goto L10;
            if (r1 != 2) goto L9;
            C1702gl.C1705OooO0oO r2 = (C1702gl.C1705OooO0oO) this.OooOo;
            C1702gl.C1706OooO0oo r3 = (C1702gl.C1706OooO0oo) this.OooOo0o;
            InterfaceC1132Vk r5 = (InterfaceC1132Vk) this.OooOoOO;
            InterfaceC4070oo000oo0 r6 = (InterfaceC4070oo000oo0) this.OooOoO;
            C1301an.OooOOO(r15);
        L7:
            InterfaceC4070oo000oo0 r7 = r6;
            InterfaceC1132Vk r8 = r5;
            C1702gl.C1706OooO0oo r9 = r3;
        L13:
            if (r9.OooOOoo == C0650Ia.OooO0OO) goto L48;
            C1702gl.C1705OooO0oO r4 = new C1702gl.C1705OooO0oO();
            T r16 = r9.OooOOoo;
            if (r16 == null) goto L30;
            InterfaceC4234oo0OO00<T, Long> r10 = this.OooOoo0;
            C1514dx r11 = C0650Ia.OooO00o;
            if (r16 != r11) goto L19;
            r16 = null;
        L19:
            long r12 = r10.OooOoO(r16).longValue();
            r4.OooOOoo = r12;
            if (r12 < 0) goto L32;
            if (r12 != 0) goto L30;
            T r17 = r9.OooOOoo;
            if (r17 != r11) goto L26;
            r17 = null;
        L26:
            this.OooOoO = r7;
            this.OooOoOO = r8;
            this.OooOo0o = r9;
            this.OooOo = r4;
            this.OooOoO0 = 1;
            if (r7.OooO0Oo(r17, this) != r0) goto L29;
            return r0;
        L29:
            r9.OooOOoo = null;
            goto L30
        L32:
            throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
        L30:
            C1702gl.C1705OooO0oO r18 = r4;
            r3 = r9;
            r5 = r8;
            r6 = r7;
            this.OooOoO = r6;
            this.OooOoOO = r5;
            this.OooOo0o = r3;
            this.OooOo = r18;
            this.OooOoO0 = 2;
            C0665Ip r13 = new C0665Ip(this);
            if (r3.OooOOoo == null) goto L39;
            r13.OooooOo(r18.OooOOoo, new OooO00o(r6, r3, null));     // Catch: Throwable -> L37
        L39:
            r13.OooO0oo(r5.OooOo0(), new OooO0O0(r3, r6, null));     // Catch: Throwable -> L37
        L42:
            Object r19 = r13.o0000o0();
            if (r19 != C4886ooooOo.OooOO0o()) goto L45;
            C3773oOo000OO.OooO0OO(this);
        L45:
            if (r19 != r0) goto L7;
            return r0;
        L51:
            if (r19 != r0) goto L7;
        L37:
            th = move-exception;
            r13.o0000o0O(th);
            goto L42
        L48:
            return C1736hE.OooO00o;
        L9:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            r4 = (C1702gl.C1705OooO0oO) this.OooOo;
            r9 = (C1702gl.C1706OooO0oo) this.OooOo0o;
            r8 = (InterfaceC1132Vk) this.OooOoOO;
            r7 = (InterfaceC4070oo000oo0) this.OooOoO;
            C1301an.OooOOO(r15);
            goto L29
        L11:
            C1301an.OooOOO(r15);
            InterfaceC3366oO0o0O0 r14 = (InterfaceC3366oO0o0O0) this.OooOoO;
            InterfaceC4070oo000oo0 r110 = (InterfaceC4070oo000oo0) this.OooOoOO;
            InterfaceC1132Vk r20 = C0805Nh.OooO0oo(r14, null, 0, new C0116OooO0OO(this.OooOoo, null), 3, null);
            r9 = new C1702gl.C1706OooO0oo();
            r7 = r110;
            r8 = r20;
            goto L13
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$3", f = "Delay.kt", i = {0, 1, 2}, l = {314, InterfaceC1967kC.OooO00o.OooOOo0, InterfaceC1967kC.OooO00o.OooOOo}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
    public static final class C4085OooO0Oo extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super C1736hE>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ long OooOoO;
        public final /* synthetic */ long OooOoO0;

        public C4085OooO0Oo(long r1, long r3, InterfaceC3787oOo00OOO<? super C4085OooO0Oo> r5) {
            this.OooOoO0 = r1;
            this.OooOoO = r3;
            super(2, r5);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r9) {
            C4085OooO0Oo r6 = new C4085OooO0Oo(this.OooOoO0, this.OooOoO, r9);
            r6.OooOo = r8;
            return r6;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC0950Ph<? super C1736hE> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C4085OooO0Oo) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:15:0x003f). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L12;
            if (r1 == 1) goto L11;
            if (r1 == 2) goto L10;
            if (r1 == 3) goto L11;
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            InterfaceC0950Ph r2 = (InterfaceC0950Ph) this.OooOo;
            C1301an.OooOOO(r8);
        L18:
            long r4 = this.OooOoO;
            this.OooOo = r2;
            this.OooOo0o = 3;
            if (C3492oOO0O00o.OooO0O0(r4, this) == r0) goto L20;
        L15:
            InterfaceC1157Wp r9 = r2.OooO0oo();
            C1736hE r5 = C1736hE.OooO00o;
            this.OooOo = r2;
            this.OooOo0o = 2;
            if (r9.OoooOOo(r5, this) != r0) goto L18;
            return r0;
        L20:
            return r0;
        L11:
            r2 = (InterfaceC0950Ph) this.OooOo;
            C1301an.OooOOO(r8);
            goto L15
        L12:
            C1301an.OooOOO(r8);
            r2 = (InterfaceC0950Ph) this.OooOo;
            long r6 = this.OooOoO0;
            this.OooOo = r2;
            this.OooOo0o = 1;
            if (C3492oOO0O00o.OooO0O0(r6, this) != r0) goto L15;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC0950Ph<? super C1736hE> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo(r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", i = {0, 0, 0, 0}, l = {352}, m = "invokeSuspend", n = {"downstream", C0269OooOOo.OooO0oO, "lastValue", "ticker"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class C4086OooO0o0<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC3366oO0o0O0, InterfaceC4070oo000oo0<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public int OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoo;
        public final /* synthetic */ long OooOoo0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0o0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<C2969o0oOo0<? extends Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC1132Vk<C1736hE> OooOoO;
            public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOoO0;

            public OooO00o(C1702gl.C1706OooO0oo<Object> r1, InterfaceC1132Vk<C1736hE> r2, InterfaceC3787oOo00OOO<? super OooO00o> r3) {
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
            public final Object Oooo(@InterfaceC1993ka Object r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((OooO00o) OooOooo(C2969o0oOo0.OooO0O0(r1), r2)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r4) {
                C4886ooooOo.OooOO0o();
                if (this.OooOo0o != 0) goto L16;
                C1301an.OooOOO(r4);
                T r5 = (T) ((C2969o0oOo0) this.OooOo).OooOOOO();
                C1702gl.C1706OooO0oo<Object> r0 = this.OooOoO0;
                boolean r1 = r5 instanceof C2969o0oOo0.OooO0OO;
                if (r1 == true) goto L7;
                r0.OooOOoo = r5;
            L7:
                InterfaceC1132Vk<C1736hE> r2 = this.OooOoO;
                if (r1 == false) goto L14;
                Throwable r6 = C2969o0oOo0.OooO0o(r5);
                if (r6 != null) goto L12;
                r2.OooO0Oo(new C3029o0oo000O());
                r0.OooOOoo = (T) C0650Ia.OooO0OO;
                goto L14
            L12:
                throw r6;
            L14:
                return C1736hE.OooO00o;
            L16:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(C2969o0oOo0<? extends Object> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1.OooOOOO(), r2);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0o0$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", i = {}, l = {300}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<C1736hE, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOoO0;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(C1702gl.C1706OooO0oo<Object> r1, InterfaceC4070oo000oo0<? super T> r2, InterfaceC3787oOo00OOO<? super OooO0O0> r3) {
                this.OooOo = r1;
                this.OooOoO0 = r2;
                super(2, r3);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                return new OooO0O0(this.OooOo, this.OooOoO0, r4);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka C1736hE r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((OooO0O0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.oo00O0OO$OooO0o0$OooO0O0 for r5v1 'this'  com.ninja.engine.oOo00OOO
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @com.ninja.engine.InterfaceC0687Ja
            public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r6) {
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
                int r1 = r5.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L6;
                com.ninja.engine.C1301an.OooOOO(r6);
            L18:
                com.ninja.engine.C1736hE r6 = com.ninja.engine.C1736hE.OooO00o;
                return r6;
            L6:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw r6;
            L8:
                com.ninja.engine.C1301an.OooOOO(r6);
                com.ninja.engine.C1702gl.C1706OooO0oo<java.lang.Object> r6 = r5.OooOo;
                java.lang.Object r1 = r6.OooOOoo;
                if (r1 != null) goto L12;
                com.ninja.engine.C1736hE r6 = com.ninja.engine.C1736hE.OooO00o;
                return r6;
            L12:
                r6.OooOOoo = null;
                com.ninja.engine.InterfaceC4070oo000oo0<T> r6 = r5.OooOoO0;
                com.ninja.engine.C1514dx r4 = com.ninja.engine.C0650Ia.OooO00o;
                if (r1 != r4) goto L15;
                r1 = null;
            L15:
                r5.OooOo0o = 1;
                T r1 = (T) r1;
                com.ninja.engine.InterfaceC3787oOo00OOO r5 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r5;
                java.lang.Object r6 = r6.OooO0Oo(r1, r5);
                if (r6 != r0) goto L18;
                return r0;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(C1736hE r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1, r2);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0o0$OooO0OO */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1", f = "Delay.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO0OO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoO0;

            /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0o0$OooO0OO$OooO00o */
            public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
                public final /* synthetic */ InterfaceC0950Ph<Object> OooOOoo;

                /* JADX INFO: renamed from: com.ninja.engine.oo00O0OO$OooO0o0$OooO0OO$OooO00o$OooO00o, reason: collision with other inner class name */
                @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", f = "Delay.kt", i = {}, l = {280}, m = "emit", n = {}, s = {})
                public static final class C0118OooO00o extends AbstractC3293oO0O0ooO {
                    public int OooOo;
                    public /* synthetic */ Object OooOo0O;
                    public final /* synthetic */ OooO00o<T> OooOo0o;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C0118OooO00o(OooO00o<? super T> r1, InterfaceC3787oOo00OOO<? super C0118OooO00o> r2) {
                        this.OooOo0o = r1;
                        super(r2);
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC0687Ja
                    public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                        this.OooOo0O = r2;
                        this.OooOo |= Integer.MIN_VALUE;
                        return this.OooOo0o.OooO0Oo(null, this);
                    }
                }

                public OooO00o(InterfaceC0950Ph<Object> r1) {
                    this.OooOOoo = r1;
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
                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
                    if ((r6 instanceof C0118OooO00o) == false) goto L7;
                    C0118OooO00o r0 = (C0118OooO00o) r6;
                    int r1 = r0.OooOo;
                    if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                    r0.OooOo = r1 - Integer.MIN_VALUE;
                L8:
                    Object r7 = r0.OooOo0O;
                    Object r2 = C4886ooooOo.OooOO0o();
                    int r3 = r0.OooOo;
                    if (r3 == 0) goto L14;
                    if (r3 != 1) goto L13;
                    C1301an.OooOOO(r7);
                L21:
                    return C1736hE.OooO00o;
                L13:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L14:
                    C1301an.OooOOO(r7);
                    InterfaceC0950Ph<Object> r8 = this.OooOOoo;
                    if (r5 != null) goto L17;
                    r5 = (T) C0650Ia.OooO00o;
                L17:
                    r0.OooOo = 1;
                    if (r8.OoooOOo(r5, r0) != r2) goto L21;
                    return r2;
                L7:
                    r0 = new C0118OooO00o(this, r6);
                    goto L8
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OooO0OO(InterfaceC4066oo000oO<? extends T> r1, InterfaceC3787oOo00OOO<? super OooO0OO> r2) {
                this.OooOoO0 = r1;
                super(2, r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                OooO0OO r0 = new OooO0OO(this.OooOoO0, r4);
                r0.OooOo = r3;
                return r0;
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC0950Ph<Object> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((OooO0OO) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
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
                InterfaceC0950Ph r6 = (InterfaceC0950Ph) this.OooOo;
                InterfaceC4066oo000oO<T> r2 = this.OooOoO0;
                OooO00o r3 = new OooO00o(r6);
                this.OooOo0o = 1;
                if (r2.OooO00o(r3, this) != r0) goto L12;
                return r0;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC0950Ph<? super Object> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1, r2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C4086OooO0o0(long r1, InterfaceC4066oo000oO<? extends T> r3, InterfaceC3787oOo00OOO<? super C4086OooO0o0> r4) {
            this.OooOoo0 = r1;
            this.OooOoo = r3;
            super(3, r4);
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(InterfaceC3366oO0o0O0 r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            return Oooo(r1, (InterfaceC4070oo000oo0) r2, r3);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC3366oO0o0O0 r5, @InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r6, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            C4086OooO0o0 r0 = new C4086OooO0o0(this.OooOoo0, this.OooOoo, r7);
            r0.OooOoO = r5;
            r0.OooOoOO = r6;
            return r0.Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r14) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOoO0;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            InterfaceC1132Vk r2 = (InterfaceC1132Vk) this.OooOo;
            C1702gl.C1706OooO0oo r4 = (C1702gl.C1706OooO0oo) this.OooOo0o;
            InterfaceC1132Vk r5 = (InterfaceC1132Vk) this.OooOoOO;
            InterfaceC4070oo000oo0 r6 = (InterfaceC4070oo000oo0) this.OooOoO;
            C1301an.OooOOO(r14);
        L10:
            if (r4.OooOOoo == C0650Ia.OooO0OO) goto L22;
            this.OooOoO = r6;
            this.OooOoOO = r5;
            this.OooOo0o = r4;
            this.OooOo = r2;
            this.OooOoO0 = 1;
            C0665Ip r15 = new C0665Ip(this);
            r15.OooO0oo(r5.OooOo0(), new OooO00o(r4, r2, null));     // Catch: Throwable -> L14
            r15.OooO0oo(r2.OooOOo0(), new OooO0O0(r4, r6, null));     // Catch: Throwable -> L14
        L16:
            Object r16 = r15.o0000o0();
            if (r16 != C4886ooooOo.OooOO0o()) goto L19;
            C3773oOo000OO.OooO0OO(this);
        L19:
            if (r16 != r0) goto L10;
            return r0;
        L14:
            th = move-exception;
            r15.o0000o0O(th);
            goto L16
        L22:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r14);
            InterfaceC3366oO0o0O0 r17 = (InterfaceC3366oO0o0O0) this.OooOoO;
            InterfaceC4070oo000oo0 r3 = (InterfaceC4070oo000oo0) this.OooOoOO;
            InterfaceC1132Vk r11 = C0805Nh.OooO0oo(r17, null, -1, new OooO0OO(this.OooOoo, null), 1, null);
            C1702gl.C1706OooO0oo r12 = new C1702gl.C1706OooO0oo();
            InterfaceC1132Vk r18 = C4081oo00O00o.o0Oo0oo(r17, this.OooOoo0, 0, 2, null);
            r6 = r3;
            r5 = r11;
            r4 = r12;
            r2 = r18;
            goto L10
        }
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r0, long r1) {
        return C4081oo00O00o.o000O0o0(r0, C3492oOO0O00o.OooO0o0(r1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r3, long r4) {
        if (r4 < 0) goto L9;
        if (r4 != 0) goto L7;
        return r3;
    L7:
        return OooO0o0(r3, new OooO00o(r4));
    L9:
        throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
    }

    @InterfaceC0568Fc
    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r0, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Long> r1) {
        return OooO0o0(r0, r1);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r0, long r1) {
        return C4081oo00O00o.OoooOoo(r0, C3492oOO0O00o.OooO0o0(r1));
    }

    @InterfaceC4821oooOooO0(name = "debounceDuration")
    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    @InterfaceC0568Fc
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C3664oOOo00o0> r2) {
        return OooO0o0(r1, new OooO0O0(r2));
    }

    @InterfaceC1993ka
    public static final InterfaceC1132Vk<C1736hE> OooO0o(@InterfaceC1993ka InterfaceC3366oO0o0O0 r10, long r11, long r13) {
        if (r11 < 0) goto L11;
        if (r13 < 0) goto L9;
        return C0805Nh.OooO0oo(r10, null, 0, new C4085OooO0Oo(r13, r11, null), 1, null);
    L9:
        throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + r13 + " ms").toString());
    L11:
        throw new IllegalArgumentException(("Expected non-negative delay, but has " + r11 + " ms").toString());
    }

    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(InterfaceC4066oo000oO<? extends T> r2, InterfaceC4234oo0OO00<? super T, Long> r3) {
        return C4071oo000ooO.OooO0O0(new OooO0OO(r3, r2, null));
    }

    public static /* synthetic */ InterfaceC1132Vk OooO0oO(InterfaceC3366oO0o0O0 r0, long r1, long r3, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = r1;
    L6:
        return C4081oo00O00o.o0OOO0o(r0, r1, r3);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r3, long r4) {
        if (r4 <= 0) goto L7;
        return C4071oo000ooO.OooO0O0(new C4086OooO0o0(r4, r3, null));
    L7:
        throw new IllegalArgumentException("Sample period should be positive".toString());
    }
}
