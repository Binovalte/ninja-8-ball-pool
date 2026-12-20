package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4091oo00O0o0 {

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", i = {0}, l = {216}, m = "invokeSafely$FlowKt__EmittersKt", n = {"cause"}, s = {"L$0"})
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
            return C4091oo00O0o0.OooO00o(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0O0 */
    public static final class OooO0O0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0O0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 1, 2}, l = {114, 121, 128}, m = "collect", n = {"this", "$this$onCompletion_u24lambda_u2d2", "e", "sc"}, s = {"L$0", "L$1", "L$0", "L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0O0 OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(OooO0O0 r1, InterfaceC3787oOo00OOO r2) {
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

        public OooO0O0(InterfaceC4066oo000oO r1, InterfaceC4245oo0OOO00 r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r9, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r10) {
            if ((r10 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r10;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r11 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L26;
            if (r3 == 1) goto L21;
            if (r3 == 2) goto L20;
            if (r3 != 3) goto L19;
            C1155Wn r12 = (C1155Wn) r0.OooOoO0;
            C1301an.OooOOO(r11);     // Catch: Throwable -> L16
        L36:
            r12.Oooo0O0();
            return C1736hE.OooO00o;
        L16:
            Throwable th = th;
        L40:
            r12.Oooo0O0();
            throw th;
        L19:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L20:
            Throwable r13 = (Throwable) r0.OooOoO0;
            C1301an.OooOOO(r11);
            throw r13;
        L21:
            r9 = (InterfaceC4070oo000oo0) r0.OooOoO;
            OooO0O0<T> r4 = (OooO0O0) r0.OooOoO0;
            C1301an.OooOOO(r11);     // Catch: Throwable -> L24
        L31:
            C1155Wn r14 = new C1155Wn(r9, r0.OooO());
            InterfaceC4245oo0OOO00 r15 = r4.OooOo00;     // Catch: Throwable -> L38
            r0.OooOoO0 = r14;     // Catch: Throwable -> L38
            r0.OooOoO = null;     // Catch: Throwable -> L38
            r0.OooOo0o = 3;     // Catch: Throwable -> L38
            C4631ooOoO000.OooO0o0(6);     // Catch: Throwable -> L38
            Object r16 = r15.OooOo0o(r14, null, r0);     // Catch: Throwable -> L38
            C4631ooOoO000.OooO0o0(7);     // Catch: Throwable -> L38
            if (r16 != r2) goto L35;
            return r2;
        L35:
            r12 = r14;
        L38:
            th = move-exception;
            th = th;
            r12 = r14;
        L24:
            th = th;
        L44:
            C2020kz r17 = new C2020kz(th);
            InterfaceC4245oo0OOO00 r5 = r4.OooOo00;
            r0.OooOoO0 = th;
            r0.OooOoO = null;
            r0.OooOo0o = 2;
            if (C4091oo00O0o0.OooO00o(r17, r5, th, r0) != r2) goto L56;
            return r2;
        L56:
            throw th;
        L26:
            C1301an.OooOOO(r11);
            InterfaceC4066oo000oO r18 = this.OooOOoo;     // Catch: Throwable -> L42
            r0.OooOoO0 = this;     // Catch: Throwable -> L42
            r0.OooOoO = r9;     // Catch: Throwable -> L42
            r0.OooOo0o = 1;     // Catch: Throwable -> L42
            if (r18.OooO00o(r9, r0) != r2) goto L30;
            return r2;
        L30:
            r4 = this;
        L42:
            th = th;
            r4 = this;
        L7:
            r0 = new OooO00o(this, r10);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0OO */
    public static final class OooO0OO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0OO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 0, 1}, l = {114, 122}, m = "collect", n = {"this", "$this$onEmpty_u24lambda_u2d3", "isEmpty", "collector"}, s = {"L$0", "L$1", "L$2", "L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0OO OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public Object OooOoOO;

            public OooO00o(OooO0OO r1, InterfaceC3787oOo00OOO r2) {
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

        public OooO0OO(InterfaceC4066oo000oO r1, InterfaceC4244oo0OO0oo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4, types: [com.ninja.engine.oo000oo0] */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.ninja.engine.oo000oo0, com.ninja.engine.oo000oo0<? super T>, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v1, types: [com.ninja.engine.Wn] */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v7, types: [com.ninja.engine.Wn] */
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
            if (r3 == 0) goto L20;
            if (r3 == 1) goto L19;
            if (r3 != 2) goto L18;
            C1155Wn r10 = (C1155Wn) r0.OooOoO0;
            C1301an.OooOOO(r9);     // Catch: Throwable -> L15
            r7 = r10;
        L30:
            ((C1155Wn) r7).Oooo0O0();
        L34:
            return C1736hE.OooO00o;
        L18:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L19:
            C1702gl.OooO00o r11 = (C1702gl.OooO00o) r0.OooOoOO;
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) r0.OooOoO;
            OooO0OO<T> r5 = (OooO0OO) r0.OooOoO0;
            C1301an.OooOOO(r9);
            ?? r6 = r4;
        L25:
            if (r11.OooOOoo == false) goto L34;
            C1155Wn r12 = new C1155Wn(r6, r0.OooO());
            InterfaceC4244oo0OO0oo r13 = r5.OooOo00;     // Catch: Throwable -> L15
            r0.OooOoO0 = r12;     // Catch: Throwable -> L15
            r0.OooOoO = null;     // Catch: Throwable -> L15
            r0.OooOoOO = null;     // Catch: Throwable -> L15
            r0.OooOo0o = 2;     // Catch: Throwable -> L15
            C4631ooOoO000.OooO0o0(6);     // Catch: Throwable -> L15
            Object r14 = r13.Ooooo00(r12, r0);     // Catch: Throwable -> L15
            C4631ooOoO000.OooO0o0(7);     // Catch: Throwable -> L15
            r7 = r12;
            if (r14 != r2) goto L30;
            return r2;
        L20:
            C1301an.OooOOO(r9);
            C1702gl.OooO00o r15 = new C1702gl.OooO00o();
            r15.OooOOoo = true;
            InterfaceC4066oo000oO r16 = this.OooOOoo;
            C4092OooO0Oo r17 = new C4092OooO0Oo(r15, r7);
            r0.OooOoO0 = this;
            r0.OooOoO = r7;
            r0.OooOoOO = r15;
            r0.OooOo0o = 1;
            if (r16.OooO00o(r17, r0) != r2) goto L23;
            return r2;
        L23:
            r5 = this;
            r6 = r7;
            r11 = r15;
        L15:
            th = move-exception;
            r7.Oooo0O0();
            throw th;
        L7:
            r0 = new OooO00o(this, r8);
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4092OooO0Oo<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.OooO00o OooOOoo;
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0Oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", f = "Emitters.kt", i = {}, l = {185}, m = "emit", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;
            public final /* synthetic */ C4092OooO0Oo<T> OooOo0o;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4092OooO0Oo<? super T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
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
        public C4092OooO0Oo(C1702gl.OooO00o r1, InterfaceC4070oo000oo0<? super T> r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
            if ((r6 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r6;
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
        L18:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r7);
            this.OooOOoo.OooOOoo = false;
            InterfaceC4070oo000oo0<T> r8 = this.OooOo00;
            r0.OooOo = 1;
            if (r8.OooO0Oo(r5, r0) != r2) goto L18;
            return r2;
        L7:
            r0 = new OooO00o(this, r6);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1", f = "Emitters.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0o<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0o$OooO00o */
        public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOOoo;
            public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0o$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1", f = "Emitters.kt", i = {}, l = {42}, m = "emit", n = {}, s = {})
            public static final class C0120OooO00o extends AbstractC3293oO0O0ooO {
                public int OooOo;
                public /* synthetic */ Object OooOo0O;
                public final /* synthetic */ OooO00o<T> OooOo0o;

                /* JADX WARN: Multi-variable type inference failed */
                public C0120OooO00o(OooO00o<? super T> r1, InterfaceC3787oOo00OOO<? super C0120OooO00o> r2) {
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
            public OooO00o(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r1, InterfaceC4070oo000oo0<? super R> r2) {
                this.OooOOoo = r1;
                this.OooOo00 = r2;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @InterfaceC0687Ja
            public final Object OooO00o(T r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r4) {
                C4631ooOoO000.OooO0o0(4);
                new C0120OooO00o(this, r4);
                C4631ooOoO000.OooO0o0(5);
                this.OooOOoo.OooOo0o((InterfaceC4070oo000oo0<? super R>) this.OooOo00, r3, r4);
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
                if ((r6 instanceof C0120OooO00o) == false) goto L7;
                C0120OooO00o r0 = (C0120OooO00o) r6;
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
            L18:
                return C1736hE.OooO00o;
            L13:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L14:
                C1301an.OooOOO(r7);
                InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> r8 = this.OooOOoo;
                InterfaceC4070oo000oo0<R> r4 = this.OooOo00;
                r0.OooOo = 1;
                if (r8.OooOo0o((InterfaceC4070oo000oo0<? super R>) r4, r5, r0) != r2) goto L18;
                return r2;
            L7:
                r0 = new C0120OooO00o(this, r6);
                goto L8
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(InterfaceC4066oo000oO<? extends T> r1, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2, InterfaceC3787oOo00OOO<? super OooO0o> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            OooO0o r0 = new OooO0o(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO0o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.oo00O0o0$OooO0o<R> for r5v1 'this'  com.ninja.engine.oOo00OOO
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
        L11:
            com.ninja.engine.C1736hE r6 = com.ninja.engine.C1736hE.OooO00o;
            return r6;
        L6:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw r6;
        L8:
            com.ninja.engine.C1301an.OooOOO(r6);
            java.lang.Object r6 = r5.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0 r6 = (com.ninja.engine.InterfaceC4070oo000oo0) r6;
            com.ninja.engine.InterfaceC4066oo000oO<T> r1 = r5.OooOoO0;
            com.ninja.engine.InterfaceC4245oo0OOO00<com.ninja.engine.InterfaceC4070oo000oo0<? super R>, T, com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>, java.lang.Object> r4 = r5.OooOoO;
            com.ninja.engine.C4091oo00O0o0.OooO0o.OooO00o r3 = new com.ninja.engine.C4091oo00O0o0.OooO0o.OooO00o(r4, r6);
            r5.OooOo0o = 1;
            com.ninja.engine.C4091oo00O0o0.OooO0o.OooO00o r3 = r3;
            com.ninja.engine.InterfaceC3787oOo00OOO r5 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r5;
            java.lang.Object r6 = r1.OooO00o(r3, r5);
            if (r6 != r0) goto L11;
            return r0;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.oo00O0o0$OooO0o<R> for r3v1 'this'  com.ninja.engine.oOo00OOO
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object OoooOoO(@com.ninja.engine.InterfaceC1993ka java.lang.Object r4) {
            java.lang.Object r4 = r3.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0 r4 = (com.ninja.engine.InterfaceC4070oo000oo0) r4;
            com.ninja.engine.InterfaceC4066oo000oO<T> r0 = r3.OooOoO0;
            com.ninja.engine.InterfaceC4245oo0OOO00<com.ninja.engine.InterfaceC4070oo000oo0<? super R>, T, com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>, java.lang.Object> r2 = r3.OooOoO;
            com.ninja.engine.C4091oo00O0o0.OooO0o.OooO00o r1 = new com.ninja.engine.C4091oo00O0o0.OooO0o.OooO00o(r2, r4);
            com.ninja.engine.C4631ooOoO000.OooO0o0(0);
            com.ninja.engine.C4091oo00O0o0.OooO0o.OooO00o r1 = r1;
            com.ninja.engine.InterfaceC3787oOo00OOO r3 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r3;
            r0.OooO00o(r1, r3);
            com.ninja.engine.C4631ooOoO000.OooO0o0(1);
            com.ninja.engine.C1736hE r4 = com.ninja.engine.C1736hE.OooO00o;
            return r4;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0o0, reason: case insensitive filesystem */
    public static final class C4093OooO0o0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOOoo;
        public final /* synthetic */ InterfaceC4066oo000oO OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0o0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 0}, l = {116, 120}, m = "collect", n = {"this", "$this$onStart_u24lambda_u2d1", "safeCollector"}, s = {"L$0", "L$1", "L$2"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4093OooO0o0 OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public Object OooOoOO;

            public OooO00o(C4093OooO0o0 r1, InterfaceC3787oOo00OOO r2) {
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

        public C4093OooO0o0(InterfaceC4244oo0OO0oo r1, InterfaceC4066oo000oO r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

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
            if (r3 == 0) goto L20;
            if (r3 == 1) goto L15;
            if (r3 != 2) goto L14;
            C1301an.OooOOO(r9);
        L29:
            return C1736hE.OooO00o;
        L14:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L15:
            C1155Wn r10 = (C1155Wn) r0.OooOoOO;
            InterfaceC4070oo000oo0<? super T> r4 = (InterfaceC4070oo000oo0) r0.OooOoO;
            C4093OooO0o0<T> r5 = (C4093OooO0o0) r0.OooOoO0;
            C1301an.OooOOO(r9);     // Catch: Throwable -> L18
        L25:
            r10.Oooo0O0();
            InterfaceC4066oo000oO r11 = r5.OooOo00;
            r0.OooOoO0 = null;
            r0.OooOoO = null;
            r0.OooOoOO = null;
            r0.OooOo0o = 2;
            if (r11.OooO00o(r4, r0) != r2) goto L29;
            return r2;
        L18:
            Throwable th = th;
        L32:
            r10.Oooo0O0();
            throw th;
        L20:
            C1301an.OooOOO(r9);
            C1155Wn r12 = new C1155Wn(r7, r0.OooO());
            InterfaceC4244oo0OO0oo r6 = this.OooOOoo;     // Catch: Throwable -> L30
            r0.OooOoO0 = this;     // Catch: Throwable -> L30
            r0.OooOoO = r7;     // Catch: Throwable -> L30
            r0.OooOoOO = r12;     // Catch: Throwable -> L30
            r0.OooOo0o = 1;     // Catch: Throwable -> L30
            C4631ooOoO000.OooO0o0(6);     // Catch: Throwable -> L30
            Object r13 = r6.Ooooo00(r12, r0);     // Catch: Throwable -> L30
            C4631ooOoO000.OooO0o0(7);     // Catch: Throwable -> L30
            if (r13 != r2) goto L24;
            return r2;
        L24:
            r5 = this;
            r4 = r7;
            r10 = r12;
        L30:
            th = move-exception;
            th = th;
            r10 = r12;
        L7:
            r0 = new OooO00o(this, r8);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0oO, reason: case insensitive filesystem */
    public static final class C4094OooO0oO<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0oO$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4094OooO0oO OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO00o(C4094OooO0oO r1, InterfaceC3787oOo00OOO r2) {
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

        public C4094OooO0oO(InterfaceC4066oo000oO r1, InterfaceC4245oo0OOO00 r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r5) {
            Object r6 = this.OooOOoo.OooO00o(new C4095OooO0oo(this.OooOo00, r4), r5);
            if (r6 != C4886ooooOo.OooOO0o()) goto L6;
            return r6;
        L6:
            return C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 r4, @InterfaceC1993ka InterfaceC3787oOo00OOO r5) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(this, r5);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO r0 = this.OooOOoo;
            C4095OooO0oo r1 = new C4095OooO0oo(this.OooOo00, r4);
            C4631ooOoO000.OooO0o0(0);
            r0.OooO00o(r1, r5);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0oo, reason: case insensitive filesystem */
    public static final class C4095OooO0oo<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOOoo;
        public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$1$1", f = "Emitters.kt", i = {}, l = {53}, m = "emit", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;
            public final /* synthetic */ C4095OooO0oo<T> OooOo0o;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4095OooO0oo<? super T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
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
        public C4095OooO0oo(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r1, InterfaceC4070oo000oo0<? super R> r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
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
        @InterfaceC0687Ja
        public final Object OooO00o(T r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r4) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(this, r4);
            C4631ooOoO000.OooO0o0(5);
            this.OooOOoo.OooOo0o(this.OooOo00, r3, r4);
            return C1736hE.OooO00o;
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
            if ((r6 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r6;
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
        L18:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r7);
            InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> r8 = this.OooOOoo;
            Object r4 = this.OooOo00;
            r0.OooOo = 1;
            if (r8.OooOo0o(r4, r5, r0) != r2) goto L18;
            return r2;
        L7:
            r0 = new OooO00o(this, r6);
            goto L8
        }
    }

    public static final /* synthetic */ Object OooO00o(InterfaceC4070oo000oo0 r0, InterfaceC4245oo0OOO00 r1, Throwable r2, InterfaceC3787oOo00OOO r3) {
        return OooO0OO(r0, r1, r2, r3);
    }

    public static final void OooO0O0(@InterfaceC1993ka InterfaceC4070oo000oo0<?> r1) {
        if ((r1 instanceof C2020kz) == true) goto L6;
        return;
    L6:
        throw ((C2020kz) r1).OooOOoo;
    }

    public static final <T> Object OooO0OO(InterfaceC4070oo000oo0<? super T> r4, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r5, Throwable r6, InterfaceC3787oOo00OOO<? super C1736hE> r7) {
        if ((r7 instanceof OooO00o) == false) goto L7;
        OooO00o r0 = (OooO00o) r7;
        int r1 = r0.OooOo;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOo = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.OooOo0o;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOo;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        r6 = (Throwable) r0.OooOo0O;
        C1301an.OooOOO(r8);     // Catch: Throwable -> L14
    L22:
        return C1736hE.OooO00o;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        C1301an.OooOOO(r8);
        r0.OooOo0O = r6;     // Catch: Throwable -> L14
        r0.OooOo = 1;     // Catch: Throwable -> L14
        if (r5.OooOo0o(r4, r6, r0) != r2) goto L22;
        return r2;
    L14:
        th = move-exception;
        if (r6 == null) goto L27;
        if (r6 == th) goto L27;
        C3835oOoOOO.OooO00o(th, r6);
    L27:
        throw th;
    L7:
        r0 = new OooO00o(r7);
        goto L8
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2) {
        return new OooO0O0(r1, r2);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2) {
        return new C4093OooO0o0(r2, r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2) {
        return new OooO0OO(r1, r2);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r2, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r3) {
        return C4081oo00O00o.o00000O(new OooO0o(r2, r3, null));
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2) {
        return new C4094OooO0oO(r1, r2);
    }
}
