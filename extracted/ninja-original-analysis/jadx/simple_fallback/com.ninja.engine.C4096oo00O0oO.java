package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4096oo00O0oO {

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO */
    public static final class OooO<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.OooO0o OooOOoo;
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOo0;
        public final /* synthetic */ int OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", f = "Limit.kt", i = {}, l = {61, 63}, m = "emit", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;
            public final /* synthetic */ OooO<T> OooOo0o;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooO<? super T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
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

        /* JADX WARN: Multi-variable type inference failed */
        public OooO(C1702gl.OooO0o r1, int r2, InterfaceC4070oo000oo0<? super T> r3) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
            this.OooOo0 = r3;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r7;
            int r1 = r0.OooOo;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo = r1 - Integer.MIN_VALUE;
        L8:
            Object r8 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo;
            if (r3 == 0) goto L16;
            if (r3 == 1) goto L15;
            if (r3 != 2) goto L14;
            C1301an.OooOOO(r8);
        L27:
            return C1736hE.OooO00o;
        L14:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L15:
            C1301an.OooOOO(r8);
        L22:
            return C1736hE.OooO00o;
        L16:
            C1301an.OooOOO(r8);
            C1702gl.OooO0o r9 = this.OooOOoo;
            int r4 = r9.OooOOoo + 1;
            r9.OooOOoo = r4;
            if (r4 >= this.OooOo00) goto L23;
            InterfaceC4070oo000oo0<T> r10 = this.OooOo0;
            r0.OooOo = 1;
            if (r10.OooO0Oo(r6, r0) != r2) goto L22;
            return r2;
        L23:
            InterfaceC4070oo000oo0<T> r11 = this.OooOo0;
            r0.OooOo = 2;
            if (C4096oo00O0oO.OooO00o(r11, r6, r0) != r2) goto L27;
            return r2;
        L7:
            r0 = new OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", i = {0}, l = {136}, m = "collectWhile", n = {"collector"}, s = {"L$0"})
    public static final class OooO00o<T> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOo0o = r2;
            this.OooOo |= Integer.MIN_VALUE;
            return C4096oo00O0oO.OooO0O0(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0O0 */
    public static final class OooO0O0<T> implements InterfaceC4070oo000oo0<T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0O0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1", f = "Limit.kt", i = {0}, l = {130}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0O0 OooOo;
            public Object OooOo0O;
            public /* synthetic */ Object OooOo0o;
            public int OooOoO0;

            public OooO00o(OooO0O0 r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
                this.OooOo = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0o = r2;
                this.OooOoO0 |= Integer.MIN_VALUE;
                return this.OooOo.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r1) {
            this.OooOOoo = r1;
        }

        @InterfaceC0687Ja
        public Object OooO00o(T r2, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(this, r3);
            C4631ooOoO000.OooO0o0(5);
            if (((Boolean) this.OooOOoo.Ooooo00(r2, r3)).booleanValue() == false) goto L7;
            return C1736hE.OooO00o;
        L7:
            throw new C0873OooOOOo(this);
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
            if ((r6 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r6;
            int r1 = r0.OooOoO0;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOoO0 = r1 - Integer.MIN_VALUE;
        L8:
            Object r7 = r0.OooOo0o;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOoO0;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            OooO0O0<T> r8 = (OooO0O0) r0.OooOo0O;
            C1301an.OooOOO(r7);
        L19:
            if (((Boolean) r7).booleanValue() == false) goto L23;
            return C1736hE.OooO00o;
        L23:
            throw new C0873OooOOOo(r8);
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r7);
            InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super Boolean>, Object> r9 = this.OooOOoo;
            r0.OooOo0O = this;
            r0.OooOoO0 = 1;
            r7 = r9.Ooooo00(r5, r0);
            if (r7 != r2) goto L17;
            return r2;
        L17:
            r8 = this;
        L7:
            r0 = new OooO00o(this, r6);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0OO */
    public static final class OooO0OO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ int OooOo00;

        public OooO0OO(InterfaceC4066oo000oO r1, int r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
            C1702gl.OooO0o r0 = new C1702gl.OooO0o();
            Object r7 = this.OooOOoo.OooO00o(new C4097OooO0Oo(r0, this.OooOo00, r5), r6);
            if (r7 != C4886ooooOo.OooOO0o()) goto L6;
            return r7;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4097OooO0Oo<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.OooO0o OooOOoo;
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOo0;
        public final /* synthetic */ int OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0Oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", i = {}, l = {25}, m = "emit", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;
            public final /* synthetic */ C4097OooO0Oo<T> OooOo0o;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4097OooO0Oo<? super T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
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

        /* JADX WARN: Multi-variable type inference failed */
        public C4097OooO0Oo(C1702gl.OooO0o r1, int r2, InterfaceC4070oo000oo0<? super T> r3) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
            this.OooOo0 = r3;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r7;
            int r1 = r0.OooOo;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo = r1 - Integer.MIN_VALUE;
        L8:
            Object r8 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            C1301an.OooOOO(r8);
        L20:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r8);
            C1702gl.OooO0o r9 = this.OooOOoo;
            int r4 = r9.OooOOoo;
            if (r4 < this.OooOo00) goto L21;
            InterfaceC4070oo000oo0<T> r10 = this.OooOo0;
            r0.OooOo = 1;
            if (r10.OooO0Oo(r6, r0) != r2) goto L20;
            return r2;
        L21:
            r9.OooOOoo = r4 + 1;
            return C1736hE.OooO00o;
        L7:
            r0 = new OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0o */
    public static final class OooO0o<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.OooO00o OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOo0;
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0o$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", i = {1, 1}, l = {37, 38, 40}, m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo;
            public Object OooOo0O;
            public Object OooOo0o;
            public int OooOoO;
            public final /* synthetic */ OooO0o<T> OooOoO0;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooO0o<? super T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
                this.OooOoO0 = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo = r2;
                this.OooOoO |= Integer.MIN_VALUE;
                return this.OooOoO0.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(C1702gl.OooO00o r1, InterfaceC4070oo000oo0<? super T> r2, InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r3) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
            this.OooOo0 = r3;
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
        public final Object OooO0Oo(T r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r8) {
            if ((r8 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r8;
            int r1 = r0.OooOoO;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOoO = r1 - Integer.MIN_VALUE;
        L8:
            Object r9 = r0.OooOo;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOoO;
            if (r3 == 0) goto L18;
            if (r3 == 1) goto L17;
            if (r3 == 2) goto L16;
            if (r3 != 3) goto L15;
            C1301an.OooOOO(r9);
        L35:
            return C1736hE.OooO00o;
        L15:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L16:
            r7 = (T) r0.OooOo0o;
            OooO0o<T> r4 = (OooO0o) r0.OooOo0O;
            C1301an.OooOOO(r9);
        L30:
            if (((Boolean) r9).booleanValue() == true) goto L37;
            r4.OooOOoo.OooOOoo = true;
            InterfaceC4070oo000oo0<T> r10 = r4.OooOo00;
            r0.OooOo0O = null;
            r0.OooOo0o = null;
            r0.OooOoO = 3;
            if (r10.OooO0Oo(r7, r0) != r2) goto L35;
            return r2;
        L37:
            return C1736hE.OooO00o;
        L17:
            C1301an.OooOOO(r9);
        L24:
            return C1736hE.OooO00o;
        L18:
            C1301an.OooOOO(r9);
            if (this.OooOOoo.OooOOoo == false) goto L25;
            InterfaceC4070oo000oo0<T> r11 = this.OooOo00;
            r0.OooOoO = 1;
            if (r11.OooO0Oo(r7, r0) != r2) goto L24;
            return r2;
        L25:
            InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super Boolean>, Object> r12 = this.OooOo0;
            r0.OooOo0O = this;
            r0.OooOo0o = r7;
            r0.OooOoO = 2;
            r9 = r12.Ooooo00(r7, r0);
            if (r9 != r2) goto L28;
            return r2;
        L28:
            r4 = this;
        L7:
            r0 = new OooO00o(this, r8);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0o0, reason: case insensitive filesystem */
    public static final class C4098OooO0o0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        public C4098OooO0o0(InterfaceC4066oo000oO r1, InterfaceC4244oo0OO0oo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
            C1702gl.OooO00o r0 = new C1702gl.OooO00o();
            Object r7 = this.OooOOoo.OooO00o(new OooO0o(r0, r5, this.OooOo00), r6);
            if (r7 != C4886ooooOo.OooOO0o()) goto L6;
            return r7;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", i = {0}, l = {73}, m = "emitAbort$FlowKt__LimitKt", n = {"$this$emitAbort"}, s = {"L$0"})
    public static final class C4099OooO0oO<T> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public C4099OooO0oO(InterfaceC3787oOo00OOO<? super C4099OooO0oO> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOo0o = r2;
            this.OooOo |= Integer.MIN_VALUE;
            return C4096oo00O0oO.OooO00o(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0oo, reason: case insensitive filesystem */
    public static final class C4100OooO0oo<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ int OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", i = {0}, l = {115}, m = "collect", n = {"$this$take_u24lambda_u2d4"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4100OooO0oo OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO0;

            public OooO00o(C4100OooO0oo r1, InterfaceC3787oOo00OOO r2) {
                this.OooOo = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0O = r2;
                this.OooOo0o |= Integer.MIN_VALUE;
                return this.OooOo.OooO00o(null, this);
            }
        }

        public C4100OooO0oo(InterfaceC4066oo000oO r1, int r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.ninja.engine.oo000oo0, com.ninja.engine.oo000oo0<? super T>, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v1, types: [com.ninja.engine.oo000oo0] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v9 */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r8) {
            if ((r8 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r8;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r9 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L18;
            if (r3 != 1) goto L17;
            boolean r10 = (InterfaceC4070oo000oo0<? super T>) ((InterfaceC4070oo000oo0) r0.OooOoO0);
            C1301an.OooOOO(r9);     // Catch: C0873OooOOOo -> L14
            r7 = r10;
        L25:
        L24:
            return C1736hE.OooO00o;
        L17:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L18:
            C1301an.OooOOO(r9);
            C1702gl.OooO0o r11 = new C1702gl.OooO0o();
            InterfaceC4066oo000oO r4 = this.OooOOoo;     // Catch: C0873OooOOOo -> L14
            OooO r5 = new OooO(r11, this.OooOo00, r7);     // Catch: C0873OooOOOo -> L14
            r0.OooOoO0 = r7;     // Catch: C0873OooOOOo -> L14
            r0.OooOo0o = 1;     // Catch: C0873OooOOOo -> L14
            Object r12 = r4.OooO00o(r5, r0);     // Catch: C0873OooOOOo -> L14
            r7 = r12;
            if (r12 != r2) goto L25;
            return r2;
        L14:
            e = move-exception;
            C4036oo00.OooO0O0(e, r7);
        L7:
            r0 = new OooO00o(this, r8);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooOO0 */
    public static final class OooOO0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooOO0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", i = {0}, l = {124}, m = "collect", n = {"collector$iv"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooOO0 OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO0;

            public OooO00o(OooOO0 r1, InterfaceC3787oOo00OOO r2) {
                this.OooOo = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0O = r2;
                this.OooOo0o |= Integer.MIN_VALUE;
                return this.OooOo.OooO00o(null, this);
            }
        }

        public OooOO0(InterfaceC4066oo000oO r1, InterfaceC4244oo0OO0oo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r7;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r8 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L18;
            if (r3 != 1) goto L17;
            OooOO0O r9 = (OooOO0O) r0.OooOoO0;
            C1301an.OooOOO(r8);     // Catch: C0873OooOOOo -> L14
        L26:
            return C1736hE.OooO00o;
        L14:
            e = e;
        L24:
            C4036oo00.OooO0O0(e, r9);
            goto L26
        L17:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L18:
            C1301an.OooOOO(r8);
            InterfaceC4066oo000oO r10 = this.OooOOoo;
            OooOO0O r4 = new OooOO0O(this.OooOo00, r6);
            r0.OooOoO0 = r4;     // Catch: C0873OooOOOo -> L22
            r0.OooOo0o = 1;     // Catch: C0873OooOOOo -> L22
            if (r10.OooO00o(r4, r0) != r2) goto L26;
            return r2;
        L22:
            e = e;
            r9 = r4;
        L7:
            r0 = new OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooOO0O */
    public static final class OooOO0O<T> implements InterfaceC4070oo000oo0<T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOOoo;
        public final /* synthetic */ InterfaceC4070oo000oo0 OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooOO0O$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda-6$$inlined$collectWhile$1", f = "Limit.kt", i = {0, 0, 1}, l = {142, 143}, m = "emit", n = {"this", "value", "this"}, s = {"L$0", "L$1", "L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public Object OooOo0O;
            public /* synthetic */ Object OooOo0o;
            public Object OooOoO;
            public final /* synthetic */ OooOO0O OooOoO0;

            public OooO00o(OooOO0O r1, InterfaceC3787oOo00OOO r2) {
                this.OooOoO0 = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0o = r2;
                this.OooOo |= Integer.MIN_VALUE;
                return this.OooOoO0.OooO0Oo(null, this);
            }
        }

        public OooOO0O(InterfaceC4244oo0OO0oo r1, InterfaceC4070oo000oo0 r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r9) {
            if ((r9 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r9;
            int r1 = r0.OooOo;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo = r1 - Integer.MIN_VALUE;
        L8:
            Object r10 = r0.OooOo0o;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo;
            boolean r4 = true;
            if (r3 == 0) goto L16;
            if (r3 == 1) goto L15;
            if (r3 != 2) goto L14;
            OooOO0O<T> r11 = (OooOO0O) r0.OooOo0O;
            C1301an.OooOOO(r10);
        L26:
            if (r4 == false) goto L30;
            return C1736hE.OooO00o;
        L30:
            throw new C0873OooOOOo(r11);
        L14:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L15:
            Object r12 = r0.OooOoO;
            OooOO0O<T> r5 = (OooOO0O) r0.OooOo0O;
            C1301an.OooOOO(r10);
            Object r13 = r12;
            r11 = r5;
            Object r6 = r10;
        L21:
            if (((Boolean) r6).booleanValue() == false) goto L25;
            InterfaceC4070oo000oo0 r7 = r11.OooOo00;
            r0.OooOo0O = r11;
            r0.OooOoO = null;
            r0.OooOo = 2;
            if (r7.OooO0Oo(r13, r0) != r2) goto L26;
            return r2;
        L25:
            r4 = false;
            goto L26
        L16:
            C1301an.OooOOO(r10);
            InterfaceC4244oo0OO0oo r14 = this.OooOOoo;
            r0.OooOo0O = this;
            r0.OooOoO = r8;
            r0.OooOo = 1;
            C4631ooOoO000.OooO0o0(6);
            Object r15 = r14.Ooooo00(r8, r0);
            C4631ooOoO000.OooO0o0(7);
            if (r15 != r2) goto L19;
            return r2;
        L19:
            r6 = r15;
            r13 = r8;
            r11 = this;
        L7:
            r0 = new OooO00o(this, r9);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", i = {0}, l = {152}, m = "invokeSuspend", n = {"collector$iv"}, s = {"L$0"})
    public static final class C4101OooOO0o<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoO0;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooOO0o$OooO00o */
        public static final class OooO00o<T> implements InterfaceC4070oo000oo0<T> {
            public final /* synthetic */ InterfaceC4245oo0OOO00 OooOOoo;
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooOO0o$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", f = "Limit.kt", i = {0}, l = {142}, m = "emit", n = {"this"}, s = {"L$0"})
            public static final class C0121OooO00o extends AbstractC3293oO0O0ooO {
                public int OooOo;
                public Object OooOo0O;
                public /* synthetic */ Object OooOo0o;
                public final /* synthetic */ OooO00o OooOoO0;

                public C0121OooO00o(OooO00o r1, InterfaceC3787oOo00OOO r2) {
                    this.OooOoO0 = r1;
                    super(r2);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                    this.OooOo0o = r2;
                    this.OooOo |= Integer.MIN_VALUE;
                    return this.OooOoO0.OooO0Oo(null, this);
                }
            }

            public OooO00o(InterfaceC4245oo0OOO00 r1, InterfaceC4070oo000oo0 r2) {
                this.OooOOoo = r1;
                this.OooOo00 = r2;
            }

            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public Object OooO0Oo(T r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
                if ((r6 instanceof C0121OooO00o) == false) goto L7;
                C0121OooO00o r0 = (C0121OooO00o) r6;
                int r1 = r0.OooOo;
                if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                r0.OooOo = r1 - Integer.MIN_VALUE;
            L8:
                Object r7 = r0.OooOo0o;
                Object r2 = C4886ooooOo.OooOO0o();
                int r3 = r0.OooOo;
                if (r3 == 0) goto L14;
                if (r3 != 1) goto L13;
                OooO00o<T> r8 = (OooO00o) r0.OooOo0O;
                C1301an.OooOOO(r7);
            L19:
                if (((Boolean) r7).booleanValue() == false) goto L23;
                return C1736hE.OooO00o;
            L23:
                throw new C0873OooOOOo(r8);
            L13:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L14:
                C1301an.OooOOO(r7);
                InterfaceC4245oo0OOO00 r9 = this.OooOOoo;
                InterfaceC4070oo000oo0 r4 = this.OooOo00;
                r0.OooOo0O = this;
                r0.OooOo = 1;
                C4631ooOoO000.OooO0o0(6);
                r7 = r9.OooOo0o(r4, r5, r0);
                C4631ooOoO000.OooO0o0(7);
                if (r7 != r2) goto L17;
                return r2;
            L17:
                r8 = this;
            L7:
                r0 = new C0121OooO00o(this, r6);
                goto L8
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C4101OooOO0o(InterfaceC4066oo000oO<? extends T> r1, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r2, InterfaceC3787oOo00OOO<? super C4101OooOO0o> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C4101OooOO0o r0 = new C4101OooOO0o(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C4101OooOO0o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.oo00O0oO$OooOO0o<R> for r5v1 'this'  com.ninja.engine.oOo00OOO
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
            if (r1 == 0) goto L12;
            if (r1 != 1) goto L10;
            java.lang.Object r0 = r5.OooOo;
            com.ninja.engine.C4096oo00O0oO.C4101OooOO0o.OooO00o r0 = (com.ninja.engine.C4096oo00O0oO.C4101OooOO0o.OooO00o) r0;
            com.ninja.engine.C1301an.OooOOO(r6);     // Catch: com.ninja.engine.C0873OooOOOo -> L8
        L19:
            com.ninja.engine.C1736hE r6 = com.ninja.engine.C1736hE.OooO00o;
            return r6;
        L8:
            r6 = e;
        L18:
            com.ninja.engine.C4036oo00.OooO0O0(r6, r0);
            goto L19
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw r6;
        L12:
            com.ninja.engine.C1301an.OooOOO(r6);
            java.lang.Object r6 = r5.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0 r6 = (com.ninja.engine.InterfaceC4070oo000oo0) r6;
            com.ninja.engine.InterfaceC4066oo000oO<T> r1 = r5.OooOoO0;
            com.ninja.engine.InterfaceC4245oo0OOO00<com.ninja.engine.InterfaceC4070oo000oo0<? super R>, T, com.ninja.engine.InterfaceC3787oOo00OOO<? super java.lang.Boolean>, java.lang.Object> r3 = r5.OooOoO;
            com.ninja.engine.C4096oo00O0oO.C4101OooOO0o.OooO00o r4 = new com.ninja.engine.C4096oo00O0oO.C4101OooOO0o.OooO00o(r3, r6);
            r5.OooOo = r4;     // Catch: com.ninja.engine.C0873OooOOOo -> L16
            r5.OooOo0o = 1;     // Catch: com.ninja.engine.C0873OooOOOo -> L16
            com.ninja.engine.C4096oo00O0oO.C4101OooOO0o.OooO00o r4 = r4;
            com.ninja.engine.InterfaceC3787oOo00OOO r5 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r5;
            java.lang.Object r6 = r1.OooO00o(r4, r5);     // Catch: com.ninja.engine.C0873OooOOOo -> L16
            if (r6 != r0) goto L19;
            return r0;
        L16:
            r6 = move-exception;
            r0 = r4;
            goto L18
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r2, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r3) {
        return C4081oo00O00o.o00000O(new C4101OooOO0o(r2, r3, null));
    }

    public static final /* synthetic */ Object OooO00o(InterfaceC4070oo000oo0 r0, Object r1, InterfaceC3787oOo00OOO r2) {
        return OooO0o(r0, r1, r2);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r4, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
        if ((r6 instanceof OooO00o) == false) goto L7;
        OooO00o r0 = (OooO00o) r6;
        int r1 = r0.OooOo;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOo = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.OooOo0o;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOo;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        InterfaceC4070oo000oo0<? super Object> r8 = (OooO0O0) r0.OooOo0O;
        C1301an.OooOOO(r7);     // Catch: C0873OooOOOo -> L14
    L26:
        return C1736hE.OooO00o;
    L14:
        e = e;
    L24:
        C4036oo00.OooO0O0(e, r8);
        goto L26
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        C1301an.OooOOO(r7);
        InterfaceC4070oo000oo0<? super Object> r9 = new OooO0O0(r5);
        r0.OooOo0O = r9;     // Catch: C0873OooOOOo -> L22
        r0.OooOo = 1;     // Catch: C0873OooOOOo -> L22
        if (r4.OooO00o(r9, r0) != r2) goto L26;
        return r2;
    L22:
        e = e;
        r8 = r9;
    L7:
        r0 = new OooO00o(r6);
        goto L8
    }

    public static final <T> Object OooO0OO(InterfaceC4066oo000oO<? extends T> r1, InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
        OooO0O0 r0 = new OooO0O0(r2);
        C4631ooOoO000.OooO0o0(0);     // Catch: C0873OooOOOo -> L5
        r1.OooO00o(r0, r3);     // Catch: C0873OooOOOo -> L5
        C4631ooOoO000.OooO0o0(1);     // Catch: C0873OooOOOo -> L5
    L8:
        return C1736hE.OooO00o;
    L5:
        e = move-exception;
        C4036oo00.OooO0O0(e, r0);
        goto L8
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, int r2) {
        if (r2 < 0) goto L6;
        return new OooO0OO(r1, r2);
    L6:
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + r2).toString());
    }

    public static final <T> Object OooO0o(InterfaceC4070oo000oo0<? super T> r4, T r5, InterfaceC3787oOo00OOO<? super C1736hE> r6) {
        if ((r6 instanceof C4099OooO0oO) == false) goto L7;
        C4099OooO0oO r0 = (C4099OooO0oO) r6;
        int r1 = r0.OooOo;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOo = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.OooOo0o;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOo;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L12;
        r4 = (InterfaceC4070oo000oo0) r0.OooOo0O;
        C1301an.OooOOO(r7);
    L18:
        throw new C0873OooOOOo(r4);
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        C1301an.OooOOO(r7);
        r0.OooOo0O = r4;
        r0.OooOo = 1;
        if (r4.OooO0Oo(r5, r0) != r2) goto L18;
        return r2;
    L7:
        r0 = new C4099OooO0oO(r6);
        goto L8
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r2) {
        return new C4098OooO0o0(r1, r2);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, int r2) {
        if (r2 <= 0) goto L6;
        return new C4100OooO0oo(r1, r2);
    L6:
        throw new IllegalArgumentException(("Requested element count " + r2 + " should be positive").toString());
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r2) {
        return new OooOO0(r1, r2);
    }
}
