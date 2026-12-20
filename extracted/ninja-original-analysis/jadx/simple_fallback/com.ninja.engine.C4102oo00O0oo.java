package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4102oo00O0oo {
    public static final int OooO00o = 0;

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
                public final /* synthetic */ C0122OooO00o OooOoO0;

                public C0123OooO00o(C0122OooO00o r1, InterfaceC3787oOo00OOO r2) {
                    this.OooOoO0 = r1;
                    super(r2);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                    this.OooOo0O = r2;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return this.OooOoO0.OooO0Oo(null, this);
                }
            }

            public C0122OooO00o(InterfaceC4070oo000oo0 r1, InterfaceC4244oo0OO0oo r2) {
                this.OooOOoo = r1;
                this.OooOo00 = r2;
            }

            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(Object r7, @InterfaceC1993ka InterfaceC3787oOo00OOO r8) {
                if ((r8 instanceof C0123OooO00o) == false) goto L7;
                C0123OooO00o r0 = (C0123OooO00o) r8;
                int r1 = r0.OooOo0o;
                if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                r0.OooOo0o = r1 - Integer.MIN_VALUE;
            L8:
                Object r9 = r0.OooOo0O;
                Object r2 = C4886ooooOo.OooOO0o();
                int r3 = r0.OooOo0o;
                if (r3 == 0) goto L16;
                if (r3 == 1) goto L15;
                if (r3 != 2) goto L14;
                C1301an.OooOOO(r9);
            L24:
                return C1736hE.OooO00o;
            L14:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L15:
                InterfaceC4070oo000oo0 r10 = (InterfaceC4070oo000oo0) r0.OooOo;
                C1301an.OooOOO(r9);
                InterfaceC4070oo000oo0 r11 = r10;
            L20:
                r0.OooOo = null;
                r0.OooOo0o = 2;
                if (r11.OooO0Oo(r9, r0) != r2) goto L24;
                return r2;
            L16:
                C1301an.OooOOO(r9);
                InterfaceC4070oo000oo0 r12 = this.OooOOoo;
                InterfaceC4244oo0OO0oo r4 = this.OooOo00;
                r0.OooOo = r12;
                r0.OooOo0o = 1;
                Object r13 = r4.Ooooo00(r7, r0);
                if (r13 != r2) goto L19;
                return r2;
            L19:
                r9 = r13;
                r11 = r12;
            L7:
                r0 = new C0123OooO00o(this, r8);
                goto L8
            }
        }

        public OooO00o(InterfaceC4066oo000oO r1, InterfaceC4244oo0OO0oo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 r4, @InterfaceC1993ka InterfaceC3787oOo00OOO r5) {
            Object r6 = this.OooOOoo.OooO00o(new C0122OooO00o(r4, this.OooOo00), r5);
            if (r6 != C4886ooooOo.OooOO0o()) goto L6;
            return r6;
        L6:
            return C1736hE.OooO00o;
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

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super OooO0O0> r2) {
            this.OooOoO = r1;
            super(3, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, T r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
            OooO0O0 r0 = new OooO0O0(this.OooOoO, r5);
            r0.OooOo = r3;
            r0.OooOoO0 = r4;
            return r0.Oooo00O(C1736hE.OooO00o);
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
            java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
            int r1 = r5.OooOo0o;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L7;
            com.ninja.engine.C1301an.OooOOO(r6);
        L16:
            com.ninja.engine.C1736hE r6 = com.ninja.engine.C1736hE.OooO00o;
            return r6;
        L7:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw r6;
        L9:
            java.lang.Object r1 = r5.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1;
            com.ninja.engine.C1301an.OooOOO(r6);
        L13:
            com.ninja.engine.InterfaceC4066oo000oO r6 = (com.ninja.engine.InterfaceC4066oo000oO) r6;
            r5.OooOo = null;
            r5.OooOo0o = 2;
            java.lang.Object r6 = com.ninja.engine.C4081oo00O00o.ooOO(r1, r6, r5);
            if (r6 != r0) goto L16;
            return r0;
        L10:
            com.ninja.engine.C1301an.OooOOO(r6);
            java.lang.Object r6 = r5.OooOo;
            r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r6;
            java.lang.Object r6 = r5.OooOoO0;
            com.ninja.engine.InterfaceC4244oo0OO0oo<T, com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.InterfaceC4066oo000oO<? extends R>>, java.lang.Object> r4 = r5.OooOoO;
            r5.OooOo = r1;
            r5.OooOo0o = 1;
            T r6 = (T) r6;
            java.lang.Object r5 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.InterfaceC4066oo000oO<? extends R>>) r5;
            r6 = r4.Ooooo00(r6, r5);
            if (r6 != r0) goto L13;
            return r0;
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
            java.lang.Object r3 = r2.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0 r3 = (com.ninja.engine.InterfaceC4070oo000oo0) r3;
            java.lang.Object r0 = r2.OooOoO0;
            com.ninja.engine.InterfaceC4244oo0OO0oo<T, com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.InterfaceC4066oo000oO<? extends R>>, java.lang.Object> r1 = r2.OooOoO;
            T r0 = (T) r0;
            java.lang.Object r2 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.InterfaceC4066oo000oO<? extends R>>) r2;
            java.lang.Object r0 = r1.Ooooo00(r0, r2);
            com.ninja.engine.InterfaceC4066oo000oO r0 = (com.ninja.engine.InterfaceC4066oo000oO) r0;
            com.ninja.engine.C4631ooOoO000.OooO0o0(0);
            com.ninja.engine.C4081oo00O00o.ooOO(r3, r0, r2);
            com.ninja.engine.C4631ooOoO000.OooO0o0(1);
            com.ninja.engine.C1736hE r3 = com.ninja.engine.C1736hE.OooO00o;
            return r3;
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
                public final /* synthetic */ OooO00o OooOoO0;

                public C0124OooO00o(OooO00o r1, InterfaceC3787oOo00OOO r2) {
                    this.OooOoO0 = r1;
                    super(r2);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                    this.OooOo0O = r2;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return this.OooOoO0.OooO0Oo(null, this);
                }
            }

            public OooO00o(InterfaceC4070oo000oo0 r1, InterfaceC4244oo0OO0oo r2) {
                this.OooOOoo = r1;
                this.OooOo00 = r2;
            }

            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(Object r7, @InterfaceC1993ka InterfaceC3787oOo00OOO r8) {
                if ((r8 instanceof C0124OooO00o) == false) goto L7;
                C0124OooO00o r0 = (C0124OooO00o) r8;
                int r1 = r0.OooOo0o;
                if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                r0.OooOo0o = r1 - Integer.MIN_VALUE;
            L8:
                Object r9 = r0.OooOo0O;
                Object r2 = C4886ooooOo.OooOO0o();
                int r3 = r0.OooOo0o;
                if (r3 == 0) goto L16;
                if (r3 == 1) goto L15;
                if (r3 != 2) goto L14;
                C1301an.OooOOO(r9);
            L24:
                return C1736hE.OooO00o;
            L14:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L15:
                InterfaceC4070oo000oo0 r10 = (InterfaceC4070oo000oo0) r0.OooOo;
                C1301an.OooOOO(r9);
                InterfaceC4070oo000oo0 r11 = r10;
            L20:
                r0.OooOo = null;
                r0.OooOo0o = 2;
                if (r11.OooO0Oo(r9, r0) != r2) goto L24;
                return r2;
            L16:
                C1301an.OooOOO(r9);
                InterfaceC4070oo000oo0 r12 = this.OooOOoo;
                InterfaceC4244oo0OO0oo r4 = this.OooOo00;
                r0.OooOo = r12;
                r0.OooOo0o = 1;
                Object r13 = r4.Ooooo00(r7, r0);
                if (r13 != r2) goto L19;
                return r2;
            L19:
                r9 = r13;
                r11 = r12;
            L7:
                r0 = new C0124OooO00o(this, r8);
                goto L8
            }
        }

        public OooO0OO(InterfaceC4066oo000oO r1, InterfaceC4244oo0OO0oo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 r4, @InterfaceC1993ka InterfaceC3787oOo00OOO r5) {
            Object r6 = this.OooOOoo.OooO00o(new OooO00o(r4, this.OooOo00), r5);
            if (r6 != C4886ooooOo.OooOO0o()) goto L6;
            return r6;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oo$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4103OooO0Oo<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;

        public C4103OooO0Oo(InterfaceC4066oo000oO r1) {
            this.OooOOoo = r1;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r4) {
            Object r5 = this.OooOOoo.OooO00o(new C4104OooO0o0(r3), r4);
            if (r5 != C4886ooooOo.OooOO0o()) goto L6;
            return r5;
        L6:
            return C1736hE.OooO00o;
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

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super OooO0o> r2) {
            this.OooOoO = r1;
            super(3, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, T r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
            OooO0o r0 = new OooO0o(this.OooOoO, r5);
            r0.OooOo = r3;
            r0.OooOoO0 = r4;
            return r0.Oooo00O(C1736hE.OooO00o);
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
            java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
            int r1 = r5.OooOo0o;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L7;
            com.ninja.engine.C1301an.OooOOO(r6);
        L16:
            com.ninja.engine.C1736hE r6 = com.ninja.engine.C1736hE.OooO00o;
            return r6;
        L7:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw r6;
        L9:
            java.lang.Object r1 = r5.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1;
            com.ninja.engine.C1301an.OooOOO(r6);
            com.ninja.engine.InterfaceC4070oo000oo0 r1 = r1;
        L13:
            r5.OooOo = null;
            r5.OooOo0o = 2;
            java.lang.Object r6 = r1.OooO0Oo(r6, r5);
            if (r6 != r0) goto L16;
            return r0;
        L10:
            com.ninja.engine.C1301an.OooOOO(r6);
            java.lang.Object r6 = r5.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r6;
            java.lang.Object r6 = r5.OooOoO0;
            com.ninja.engine.InterfaceC4244oo0OO0oo<T, com.ninja.engine.InterfaceC3787oOo00OOO<? super R>, java.lang.Object> r4 = r5.OooOoO;
            r5.OooOo = r1;
            r5.OooOo0o = 1;
            T r6 = (T) r6;
            java.lang.Object r5 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super R>) r5;
            r6 = r4.Ooooo00(r6, r5);
            r1 = r1;
            if (r6 != r0) goto L13;
            return r0;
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

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4104OooO0o0<? super T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
                this.OooOo0o = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0O = r2;
                this.OooOo |= Integer.MIN_VALUE;
                return this.OooOo0o.OooO00o(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C4104OooO0o0(InterfaceC4070oo000oo0<? super T> r1) {
            this.OooOOoo = r1;
        }

        @InterfaceC0687Ja
        public final Object OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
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
            InterfaceC4070oo000oo0<T> r8 = this.OooOOoo;
            r0.OooOo = 1;
            if (C4081oo00O00o.ooOO(r8, r5, r0) != r2) goto L18;
            return r2;
        L7:
            r0 = new OooO00o(this, r6);
            goto L8
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        public /* bridge */ /* synthetic */ Object OooO0Oo(Object r1, InterfaceC3787oOo00OOO r2) {
            return OooO00o((InterfaceC4066oo000oO) r1, r2);
        }
    }

    static {
        OooO00o = C2222nx.OooO0O0(C4081oo00O00o.OooO00o, 16, 1, Integer.MAX_VALUE);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> r2) {
        return C4081oo00O00o.o000000o(new OooO00o(r1, r2));
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r2, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> r3) {
        return C4081oo00O00o.o000o0Oo(r2, new OooO0O0(r3, null));
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, int r2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> r3) {
        return C4081oo00O00o.o00000(new OooO0OO(r1, r3), r2);
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooO0Oo(InterfaceC4066oo000oO r0, int r1, InterfaceC4244oo0OO0oo r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = OooO00o;
    L6:
        return C4081oo00O00o.o000OOo(r0, r1, r2);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends InterfaceC4066oo000oO<? extends T>> r9, int r10) {
        if (r10 <= 0) goto L9;
        if (r10 != 1) goto L7;
        return C4081oo00O00o.o000000o(r9);
    L7:
        return new C2963o0oOOoOo(r9, r10, null, 0, null, 28, null);
    L9:
        throw new IllegalArgumentException(("Expected positive concurrency level, but had " + r10).toString());
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends InterfaceC4066oo000oO<? extends T>> r1) {
        return new C4103OooO0Oo(r1);
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooO0oO(InterfaceC4066oo000oO r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = OooO00o;
    L6:
        return C4081oo00O00o.o00000(r0, r1);
    }

    public static final int OooO0oo() {
        return OooO00o;
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public static final <T, R> InterfaceC4066oo000oO<R> OooOO0O(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r2, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r3) {
        return C4081oo00O00o.o000o0Oo(r2, new OooO0o(r3, null));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOO0o(@InterfaceC1993ka Iterable<? extends InterfaceC4066oo000oO<? extends T>> r8) {
        InterfaceC3333oO0OoO r2 = null;
        int r3 = 0;
        EnumC2803o0Oo0oOo r4 = null;
        return new C2972o0oOo00O(r8, r2, r3, r4, 14, null);
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public static final <T, R> InterfaceC4066oo000oO<R> OooOOO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r9, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r10) {
        InterfaceC3333oO0OoO r3 = null;
        int r4 = 0;
        EnumC2803o0Oo0oOo r5 = null;
        return new C2966o0oOOooO(r10, r9, r3, r4, r5, 28, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T>... r0) {
        return C4081oo00O00o.o0000OOO(C2840o0OoOoOo.o00oOoOo(r0));
    }

    @InterfaceC4140oo00OOOo
    public static /* synthetic */ void OooO() {
    }

    @InterfaceC4140oo00OOOo
    public static /* synthetic */ void OooOO0() {
    }
}
