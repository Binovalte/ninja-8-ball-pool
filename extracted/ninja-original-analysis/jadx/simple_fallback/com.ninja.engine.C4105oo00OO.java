package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4105oo00OO {

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$5$2", f = "Zip.kt", i = {}, l = {238, 238}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO(InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super OooO> r2) {
            this.OooOoO = r1;
            super(3, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            return Oooo((InterfaceC4070oo000oo0) r1, (Object[]) r2, r3);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka T[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
            OooO r0 = new OooO(this.OooOoO, r5);
            r0.OooOo = r3;
            r0.OooOoO0 = r4;
            return r0.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
        public final Object Oooo00O(@InterfaceC1993ka Object r6) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            C1301an.OooOOO(r6);
        L17:
            return C1736hE.OooO00o;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            InterfaceC4070oo000oo0 r2 = (InterfaceC4070oo000oo0) this.OooOo;
            C1301an.OooOOO(r6);
            InterfaceC4070oo000oo0 r3 = r2;
        L13:
            this.OooOo = null;
            this.OooOo0o = 2;
            if (r3.OooO0Oo(r6, this) != r0) goto L17;
            return r0;
        L10:
            C1301an.OooOOO(r6);
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] r7 = (Object[]) this.OooOoO0;
            InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> r5 = this.OooOoO;
            this.OooOo = r4;
            this.OooOo0o = 1;
            r6 = r5.Ooooo00(r7, this);
            r3 = r4;
            if (r6 != r0) goto L13;
            return r0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object r3) {
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] r0 = (Object[]) this.OooOoO0;
            Object r1 = this.OooOoO.Ooooo00(r0, this);
            C4631ooOoO000.OooO0o0(0);
            r4.OooO0Oo(r1, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO00o */
    public static final class OooO00o<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", f = "Zip.kt", i = {}, l = {333, 333}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0125OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
            public /* synthetic */ Object OooOoO0;

            public C0125OooO00o(InterfaceC3787oOo00OOO r1, InterfaceC4247oo0OOOo r2) {
                this.OooOoO = r2;
                super(3, r1);
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                C0125OooO00o r0 = new C0125OooO00o(r5, this.OooOoO);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r8) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L10;
                if (r1 == 1) goto L9;
                if (r1 != 2) goto L8;
                C1301an.OooOOO(r8);
            L17:
                return C1736hE.OooO00o;
            L8:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L9:
                InterfaceC4070oo000oo0 r2 = (InterfaceC4070oo000oo0) this.OooOo;
                C1301an.OooOOO(r8);
            L13:
                this.OooOo = null;
                this.OooOo0o = 2;
                if (r2.OooO0Oo(r8, this) != r0) goto L17;
                return r0;
            L10:
                C1301an.OooOOO(r8);
                r2 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r9 = (Object[]) this.OooOoO0;
                InterfaceC4247oo0OOOo r4 = this.OooOoO;
                Object r5 = r9[0];
                Object r6 = r9[1];
                Object r10 = r9[2];
                this.OooOo = r2;
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                r8 = r4.Oooo0o0(r5, r6, r10, this);
                C4631ooOoO000.OooO0o0(7);
                if (r8 != r0) goto L13;
                return r0;
            }
        }

        public OooO00o(InterfaceC4066oo000oO[] r1, InterfaceC4247oo0OOOo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 r6, @InterfaceC1993ka InterfaceC3787oOo00OOO r7) {
            Object r8 = C3181oO000oO0.OooO00o(r6, this.OooOOoo, C4105oo00OO.OooO00o(), new C0125OooO00o(null, this.OooOo00), r7);
            if (r8 != C4886ooooOo.OooOO0o()) goto L6;
            return r8;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0O0 */
    public static final class OooO0O0<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4248oo0OOOoO OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0O0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", f = "Zip.kt", i = {}, l = {333, 333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4248oo0OOOoO OooOoO;
            public /* synthetic */ Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO r1, InterfaceC4248oo0OOOoO r2) {
                this.OooOoO = r2;
                super(3, r1);
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO00o r0 = new OooO00o(r5, this.OooOoO);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r11) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L10;
                if (r1 == 1) goto L9;
                if (r1 != 2) goto L8;
                C1301an.OooOOO(r11);
            L17:
                return C1736hE.OooO00o;
            L8:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L9:
                InterfaceC4070oo000oo0 r2 = (InterfaceC4070oo000oo0) this.OooOo;
                C1301an.OooOOO(r11);
            L13:
                this.OooOo = null;
                this.OooOo0o = 2;
                if (r2.OooO0Oo(r11, this) != r0) goto L17;
                return r0;
            L10:
                C1301an.OooOOO(r11);
                r2 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r12 = (Object[]) this.OooOoO0;
                InterfaceC4248oo0OOOoO r4 = this.OooOoO;
                Object r5 = r12[0];
                Object r6 = r12[1];
                Object r7 = r12[2];
                Object r8 = r12[3];
                this.OooOo = r2;
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                r11 = r4.OooooOO(r5, r6, r7, r8, this);
                C4631ooOoO000.OooO0o0(7);
                if (r11 != r0) goto L13;
                return r0;
            }
        }

        public OooO0O0(InterfaceC4066oo000oO[] r1, InterfaceC4248oo0OOOoO r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 r6, @InterfaceC1993ka InterfaceC3787oOo00OOO r7) {
            Object r8 = C3181oO000oO0.OooO00o(r6, this.OooOOoo, C4105oo00OO.OooO00o(), new OooO00o(null, this.OooOo00), r7);
            if (r8 != C4886ooooOo.OooOO0o()) goto L6;
            return r8;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0OO */
    public static final class OooO0OO<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4698ooo0000O OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0OO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", f = "Zip.kt", i = {}, l = {333, 333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4698ooo0000O OooOoO;
            public /* synthetic */ Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO r1, InterfaceC4698ooo0000O r2) {
                this.OooOoO = r2;
                super(3, r1);
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO00o r0 = new OooO00o(r5, this.OooOoO);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r12) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L10;
                if (r1 == 1) goto L9;
                if (r1 != 2) goto L8;
                C1301an.OooOOO(r12);
            L17:
                return C1736hE.OooO00o;
            L8:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L9:
                InterfaceC4070oo000oo0 r2 = (InterfaceC4070oo000oo0) this.OooOo;
                C1301an.OooOOO(r12);
            L13:
                this.OooOo = null;
                this.OooOo0o = 2;
                if (r2.OooO0Oo(r12, this) != r0) goto L17;
                return r0;
            L10:
                C1301an.OooOOO(r12);
                r2 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r13 = (Object[]) this.OooOoO0;
                InterfaceC4698ooo0000O r4 = this.OooOoO;
                Object r5 = r13[0];
                Object r6 = r13[1];
                Object r7 = r13[2];
                Object r8 = r13[3];
                Object r9 = r13[4];
                this.OooOo = r2;
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                r12 = r4.OoooOOO(r5, r6, r7, r8, r9, this);
                C4631ooOoO000.OooO0o0(7);
                if (r12 != r0) goto L13;
                return r0;
            }
        }

        public OooO0OO(InterfaceC4066oo000oO[] r1, InterfaceC4698ooo0000O r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 r6, @InterfaceC1993ka InterfaceC3787oOo00OOO r7) {
            Object r8 = C3181oO000oO0.OooO00o(r6, this.OooOOoo, C4105oo00OO.OooO00o(), new OooO00o(null, this.OooOo00), r7);
            if (r8 != C4886ooooOo.OooOO0o()) goto L6;
            return r8;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4106OooO0Oo<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo0;
        public final /* synthetic */ InterfaceC4066oo000oO OooOo00;

        public C4106OooO0Oo(InterfaceC4066oo000oO r1, InterfaceC4066oo000oO r2, InterfaceC4245oo0OOO00 r3) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
            this.OooOo0 = r3;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            Object r8 = C3181oO000oO0.OooO00o(r6, new InterfaceC4066oo000oO[]{this.OooOOoo, this.OooOo00}, C4105oo00OO.OooO00o(), new C4108OooO0oO(this.OooOo0, null), r7);
            if (r8 != C4886ooooOo.OooOO0o()) goto L6;
            return r8;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0o */
    public static final class OooO0o<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0o$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0o OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO00o(OooO0o r1, InterfaceC3787oOo00OOO r2) {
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

        public OooO0o(InterfaceC4066oo000oO[] r1, InterfaceC4244oo0OO0oo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            InterfaceC4066oo000oO[] r0 = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            OooOO0 r1 = new OooOO0(this.OooOOoo);
            C4897ooooo0.OooOo0o();
            Object r8 = C3181oO000oO0.OooO00o(r6, r0, r1, new OooOO0O(this.OooOo00, null), r7);
            if (r8 != C4886ooooOo.OooOO0o()) goto L6;
            return r8;
        L6:
            return C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 r6, @InterfaceC1993ka InterfaceC3787oOo00OOO r7) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(this, r7);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO[] r0 = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            OooOO0 r1 = new OooOO0(this.OooOOoo);
            C4897ooooo0.OooOo0o();
            OooOO0O r2 = new OooOO0O(this.OooOo00, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(r6, r0, r1, r2, r7);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0o0, reason: case insensitive filesystem */
    public static final class C4107OooO0o0<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0o0$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4107OooO0o0 OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO00o(C4107OooO0o0 r1, InterfaceC3787oOo00OOO r2) {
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

        public C4107OooO0o0(InterfaceC4066oo000oO[] r1, InterfaceC4244oo0OO0oo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            InterfaceC4066oo000oO[] r0 = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            C4109OooO0oo r1 = new C4109OooO0oo(this.OooOOoo);
            C4897ooooo0.OooOo0o();
            Object r8 = C3181oO000oO0.OooO00o(r6, r0, r1, new OooO(this.OooOo00, null), r7);
            if (r8 != C4886ooooOo.OooOO0o()) goto L6;
            return r8;
        L6:
            return C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 r6, @InterfaceC1993ka InterfaceC3787oOo00OOO r7) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(this, r7);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO[] r0 = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            C4109OooO0oo r1 = new C4109OooO0oo(this.OooOOoo);
            C4897ooooo0.OooOo0o();
            OooO r2 = new OooO(this.OooOo00, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(r6, r0, r1, r2, r7);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", i = {}, l = {33, 33}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4108OooO0oO<R> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<T1, T2, InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public C4108OooO0oO(InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super C4108OooO0oO> r2) {
            this.OooOoO = r1;
            super(3, r2);
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
            C4108OooO0oO r0 = new C4108OooO0oO(this.OooOoO, r5);
            r0.OooOo = r3;
            r0.OooOoO0 = r4;
            return r0.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.oo00OO$OooO0oO<R> for r6v1 'this'  java.lang.Object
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
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L7;
            com.ninja.engine.C1301an.OooOOO(r7);
        L16:
            com.ninja.engine.C1736hE r7 = com.ninja.engine.C1736hE.OooO00o;
            return r7;
        L7:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw r7;
        L9:
            java.lang.Object r1 = r6.OooOo;
            com.ninja.engine.InterfaceC4070oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1;
            com.ninja.engine.C1301an.OooOOO(r7);
        L13:
            r6.OooOo = null;
            r6.OooOo0o = 2;
            java.lang.Object r7 = r1.OooO0Oo(r7, r6);
            if (r7 != r0) goto L16;
            return r0;
        L10:
            com.ninja.engine.C1301an.OooOOO(r7);
            java.lang.Object r7 = r6.OooOo;
            r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r7;
            java.lang.Object r7 = r6.OooOoO0;
            java.lang.Object[] r7 = (java.lang.Object[]) r7;
            com.ninja.engine.InterfaceC4245oo0OOO00<T1, T2, com.ninja.engine.InterfaceC3787oOo00OOO<? super R>, java.lang.Object> r4 = r6.OooOoO;
            java.lang.Object r5 = r7[0];
            java.lang.Object r7 = r7[1];
            r6.OooOo = r1;
            r6.OooOo0o = 1;
            T1 r5 = (T1) r5;
            T2 r7 = (T2) r7;
            java.lang.Object r6 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super R>) r6;
            r7 = r4.OooOo0o(r5, r7, r6);
            if (r7 != r0) goto L13;
            return r0;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0oo, reason: case insensitive filesystem */
    public static final class C4109OooO0oo<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T[]> {
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public C4109OooO0oo(InterfaceC4066oo000oO<? extends T>[] r1) {
            this.OooOo00 = r1;
            super(0);
        }

        @InterfaceC0687Ja
        public final T[] OooO0OO() {
            int r0 = this.OooOo00.length;
            C4897ooooo0.OooOoO0(0, "T?");
            return (T[]) new Object[r0];
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ Object OooOO0O() {
            return OooO0OO();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOO0 */
    public static final class OooOO0<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T[]> {
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo00;

        public OooOO0(InterfaceC4066oo000oO<T>[] r1) {
            this.OooOo00 = r1;
            super(0);
        }

        @InterfaceC0687Ja
        public final T[] OooO0OO() {
            int r0 = this.OooOo00.length;
            C4897ooooo0.OooOoO0(0, "T?");
            return (T[]) new Object[r0];
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ Object OooOO0O() {
            return OooO0OO();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOO0O */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$6$2", f = "Zip.kt", i = {}, l = {292, 292}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOO0O<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooOO0O(InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super OooOO0O> r2) {
            this.OooOoO = r1;
            super(3, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            return Oooo((InterfaceC4070oo000oo0) r1, (Object[]) r2, r3);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka T[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
            OooOO0O r0 = new OooOO0O(this.OooOoO, r5);
            r0.OooOo = r3;
            r0.OooOoO0 = r4;
            return r0.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
        public final Object Oooo00O(@InterfaceC1993ka Object r6) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            C1301an.OooOOO(r6);
        L17:
            return C1736hE.OooO00o;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            InterfaceC4070oo000oo0 r2 = (InterfaceC4070oo000oo0) this.OooOo;
            C1301an.OooOOO(r6);
            InterfaceC4070oo000oo0 r3 = r2;
        L13:
            this.OooOo = null;
            this.OooOo0o = 2;
            if (r3.OooO0Oo(r6, this) != r0) goto L17;
            return r0;
        L10:
            C1301an.OooOOO(r6);
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] r7 = (Object[]) this.OooOoO0;
            InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> r5 = this.OooOoO;
            this.OooOo = r4;
            this.OooOo0o = 1;
            r6 = r5.Ooooo00(r7, this);
            r3 = r4;
            if (r6 != r0) goto L13;
            return r0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object r3) {
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] r0 = (Object[]) this.OooOoO0;
            Object r1 = this.OooOoO.Ooooo00(r0, this);
            C4631ooOoO000.OooO0o0(0);
            r4.OooO0Oo(r1, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4110OooOO0o<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOO0o$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
            public /* synthetic */ Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO r1, InterfaceC4247oo0OOOo r2) {
                this.OooOoO = r2;
                super(3, r1);
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO00o r0 = new OooO00o(r5, this.OooOoO);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r6) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r6);
            L12:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r6);
                InterfaceC4070oo000oo0 r7 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r2 = (Object[]) this.OooOoO0;
                InterfaceC4247oo0OOOo r3 = this.OooOoO;
                Object r4 = r2[0];
                Object r5 = r2[1];
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                Object r8 = r3.Oooo0o0(r7, r4, r5, this);
                C4631ooOoO000.OooO0o0(7);
                if (r8 != r0) goto L12;
                return r0;
            }
        }

        public C4110OooOO0o(InterfaceC4066oo000oO[] r1, InterfaceC3787oOo00OOO r2, InterfaceC4247oo0OOOo r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r3;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C4110OooOO0o r0 = new C4110OooOO0o(this.OooOoO0, r5, this.OooOoO);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C4110OooOO0o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r9 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO[] r2 = this.OooOoO0;
            InterfaceC4236oo0OO00o r3 = C4105oo00OO.OooO00o();
            OooO00o r4 = new OooO00o(null, this.OooOoO);
            this.OooOo0o = 1;
            if (C3181oO000oO0.OooO00o(r9, r2, r3, r4, this) != r0) goto L12;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOOO<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4248oo0OOOoO OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4248oo0OOOoO OooOoO;
            public /* synthetic */ Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO r1, InterfaceC4248oo0OOOoO r2) {
                this.OooOoO = r2;
                super(3, r1);
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO00o r0 = new OooO00o(r5, this.OooOoO);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r10) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r10);
            L12:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r10);
                InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r11 = (Object[]) this.OooOoO0;
                InterfaceC4248oo0OOOoO r3 = this.OooOoO;
                Object r5 = r11[0];
                Object r6 = r11[1];
                Object r7 = r11[2];
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                Object r12 = r3.OooooOO(r4, r5, r6, r7, this);
                C4631ooOoO000.OooO0o0(7);
                if (r12 != r0) goto L12;
                return r0;
            }
        }

        public OooOOO(InterfaceC4066oo000oO[] r1, InterfaceC3787oOo00OOO r2, InterfaceC4248oo0OOOoO r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r3;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            OooOOO r0 = new OooOOO(this.OooOoO0, r5, this.OooOoO);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooOOO) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r9 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO[] r2 = this.OooOoO0;
            InterfaceC4236oo0OO00o r3 = C4105oo00OO.OooO00o();
            OooO00o r4 = new OooO00o(null, this.OooOoO);
            this.OooOo0o = 1;
            if (C3181oO000oO0.OooO00o(r9, r2, r3, r4, this) != r0) goto L12;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOO0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOOO0<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOO0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
            public /* synthetic */ Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO r1, InterfaceC4247oo0OOOo r2) {
                this.OooOoO = r2;
                super(3, r1);
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO00o r0 = new OooO00o(r5, this.OooOoO);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r6) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r6);
            L12:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r6);
                InterfaceC4070oo000oo0 r7 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r2 = (Object[]) this.OooOoO0;
                InterfaceC4247oo0OOOo r3 = this.OooOoO;
                Object r4 = r2[0];
                Object r5 = r2[1];
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                Object r8 = r3.Oooo0o0(r7, r4, r5, this);
                C4631ooOoO000.OooO0o0(7);
                if (r8 != r0) goto L12;
                return r0;
            }
        }

        public OooOOO0(InterfaceC4066oo000oO[] r1, InterfaceC3787oOo00OOO r2, InterfaceC4247oo0OOOo r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r3;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            OooOOO0 r0 = new OooOOO0(this.OooOoO0, r5, this.OooOoO);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooOOO0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r9 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO[] r2 = this.OooOoO0;
            InterfaceC4236oo0OO00o r3 = C4105oo00OO.OooO00o();
            OooO00o r4 = new OooO00o(null, this.OooOoO);
            this.OooOo0o = 1;
            if (C3181oO000oO0.OooO00o(r9, r2, r3, r4, this) != r0) goto L12;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOOO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOOOO<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4698ooo0000O OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOOO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4698ooo0000O OooOoO;
            public /* synthetic */ Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO r1, InterfaceC4698ooo0000O r2) {
                this.OooOoO = r2;
                super(3, r1);
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO00o r0 = new OooO00o(r5, this.OooOoO);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r11) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r11);
            L12:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r11);
                InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r12 = (Object[]) this.OooOoO0;
                InterfaceC4698ooo0000O r3 = this.OooOoO;
                Object r5 = r12[0];
                Object r6 = r12[1];
                Object r7 = r12[2];
                Object r8 = r12[3];
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                Object r13 = r3.OoooOOO(r4, r5, r6, r7, r8, this);
                C4631ooOoO000.OooO0o0(7);
                if (r13 != r0) goto L12;
                return r0;
            }
        }

        public OooOOOO(InterfaceC4066oo000oO[] r1, InterfaceC3787oOo00OOO r2, InterfaceC4698ooo0000O r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r3;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            OooOOOO r0 = new OooOOOO(this.OooOoO0, r5, this.OooOoO);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooOOOO) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r9 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO[] r2 = this.OooOoO0;
            InterfaceC4236oo0OO00o r3 = C4105oo00OO.OooO00o();
            OooO00o r4 = new OooO00o(null, this.OooOoO);
            this.OooOo0o = 1;
            if (C3181oO000oO0.OooO00o(r9, r2, r3, r4, this) != r0) goto L12;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOOo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4111OooOOOo<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4697ooo00000 OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOOo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4697ooo00000 OooOoO;
            public /* synthetic */ Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO r1, InterfaceC4697ooo00000 r2) {
                this.OooOoO = r2;
                super(3, r1);
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object[] r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka Object[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO00o r0 = new OooO00o(r5, this.OooOoO);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r12) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r12);
            L12:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r12);
                InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r13 = (Object[]) this.OooOoO0;
                InterfaceC4697ooo00000 r3 = this.OooOoO;
                Object r5 = r13[0];
                Object r6 = r13[1];
                Object r7 = r13[2];
                Object r8 = r13[3];
                Object r9 = r13[4];
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                Object r14 = r3.Ooooooo(r4, r5, r6, r7, r8, r9, this);
                C4631ooOoO000.OooO0o0(7);
                if (r14 != r0) goto L12;
                return r0;
            }
        }

        public C4111OooOOOo(InterfaceC4066oo000oO[] r1, InterfaceC3787oOo00OOO r2, InterfaceC4697ooo00000 r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r3;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C4111OooOOOo r0 = new C4111OooOOOo(this.OooOoO0, r5, this.OooOoO);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C4111OooOOOo) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r9 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO[] r2 = this.OooOoO0;
            InterfaceC4236oo0OO00o r3 = C4105oo00OO.OooO00o();
            OooO00o r4 = new OooO00o(null, this.OooOoO);
            this.OooOo0o = 1;
            if (C3181oO000oO0.OooO00o(r9, r2, r3, r4, this) != r0) goto L12;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7", f = "Zip.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4112OooOOo<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOoO0;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo$OooO00o */
        public static final class OooO00o<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T[]> {
            public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo00;

            public OooO00o(InterfaceC4066oo000oO<T>[] r1) {
                this.OooOo00 = r1;
                super(0);
            }

            @InterfaceC0687Ja
            public final T[] OooO0OO() {
                int r0 = this.OooOo00.length;
                C4897ooooo0.OooOoO0(0, "T?");
                return (T[]) new Object[r0];
            }

            @Override // com.ninja.engine.InterfaceC4236oo0OO00o
            public /* bridge */ /* synthetic */ Object OooOO0O() {
                return OooO0OO();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2", f = "Zip.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO0O0<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super OooO0O0> r2) {
                this.OooOoO = r1;
                super(3, r2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, (Object[]) r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka T[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO0O0 r0 = new OooO0O0(this.OooOoO, r5);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
            public final Object Oooo00O(@InterfaceC1993ka Object r6) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r6);
            L12:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r6);
                InterfaceC4070oo000oo0<? super R> r7 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r2 = (Object[]) this.OooOoO0;
                InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> r3 = this.OooOoO;
                this.OooOo = null;
                this.OooOo0o = 1;
                if (r3.OooOo0o(r7, r2, this) != r0) goto L12;
                return r0;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @InterfaceC0687Ja
            public final Object OoooOoO(@InterfaceC1993ka Object r3) {
                InterfaceC4070oo000oo0<? super R> r4 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r0 = (Object[]) this.OooOoO0;
                this.OooOoO.OooOo0o(r4, r0, this);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C4112OooOOo(InterfaceC4066oo000oO<T>[] r1, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2, InterfaceC3787oOo00OOO<? super C4112OooOOo> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C4112OooOOo r0 = new C4112OooOOo(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C4112OooOOo) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r9 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] r2 = this.OooOoO0;
            C4897ooooo0.OooOo0o();
            OooO00o r3 = new OooO00o(this.OooOoO0);
            C4897ooooo0.OooOo0o();
            OooO0O0 r4 = new OooO0O0(this.OooOoO, null);
            this.OooOo0o = 1;
            if (C3181oO000oO0.OooO00o(r9, r2, r3, r4, this) != r0) goto L12;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object r6) {
            InterfaceC4070oo000oo0 r7 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] r0 = this.OooOoO0;
            C4897ooooo0.OooOo0o();
            OooO00o r1 = new OooO00o(this.OooOoO0);
            C4897ooooo0.OooOo0o();
            OooO0O0 r2 = new OooO0O0(this.OooOoO, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(r7, r0, r1, r2, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6", f = "Zip.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4113OooOOo0<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOoO0;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo0$OooO00o */
        public static final class OooO00o<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T[]> {
            public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo00;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC4066oo000oO<? extends T>[] r1) {
                this.OooOo00 = r1;
                super(0);
            }

            @InterfaceC0687Ja
            public final T[] OooO0OO() {
                int r0 = this.OooOo00.length;
                C4897ooooo0.OooOoO0(0, "T?");
                return (T[]) new Object[r0];
            }

            @Override // com.ninja.engine.InterfaceC4236oo0OO00o
            public /* bridge */ /* synthetic */ Object OooOO0O() {
                return OooO0OO();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo0$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2", f = "Zip.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO0O0<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super OooO0O0> r2) {
                this.OooOoO = r1;
                super(3, r2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, (Object[]) r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka T[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO0O0 r0 = new OooO0O0(this.OooOoO, r5);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
            public final Object Oooo00O(@InterfaceC1993ka Object r6) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r6);
            L12:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r6);
                InterfaceC4070oo000oo0<? super R> r7 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r2 = (Object[]) this.OooOoO0;
                InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> r3 = this.OooOoO;
                this.OooOo = null;
                this.OooOo0o = 1;
                if (r3.OooOo0o(r7, r2, this) != r0) goto L12;
                return r0;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @InterfaceC0687Ja
            public final Object OoooOoO(@InterfaceC1993ka Object r3) {
                InterfaceC4070oo000oo0<? super R> r4 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r0 = (Object[]) this.OooOoO0;
                this.OooOoO.OooOo0o(r4, r0, this);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C4113OooOOo0(InterfaceC4066oo000oO<? extends T>[] r1, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2, InterfaceC3787oOo00OOO<? super C4113OooOOo0> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C4113OooOOo0 r0 = new C4113OooOOo0(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C4113OooOOo0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r9 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] r2 = this.OooOoO0;
            C4897ooooo0.OooOo0o();
            OooO00o r3 = new OooO00o(this.OooOoO0);
            C4897ooooo0.OooOo0o();
            OooO0O0 r4 = new OooO0O0(this.OooOoO, null);
            this.OooOo0o = 1;
            if (C3181oO000oO0.OooO00o(r9, r2, r3, r4, this) != r0) goto L12;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object r6) {
            InterfaceC4070oo000oo0 r7 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] r0 = this.OooOoO0;
            C4897ooooo0.OooOo0o();
            OooO00o r1 = new OooO00o(this.OooOoO0);
            C4897ooooo0.OooOo0o();
            OooO0O0 r2 = new OooO0O0(this.OooOoO, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(r7, r0, r1, r2, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOoo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4114OooOOoo<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOoO0;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOoo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1$1", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
                this.OooOoO = r1;
                super(3, r2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
                return Oooo((InterfaceC4070oo000oo0) r1, (Object[]) r2, r3);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka T[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
                OooO00o r0 = new OooO00o(this.OooOoO, r5);
                r0.OooOo = r3;
                r0.OooOoO0 = r4;
                return r0.Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
            public final Object Oooo00O(@InterfaceC1993ka Object r6) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                C1301an.OooOOO(r6);
            L12:
                return C1736hE.OooO00o;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r6);
                InterfaceC4070oo000oo0<? super R> r7 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r2 = (Object[]) this.OooOoO0;
                InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> r3 = this.OooOoO;
                this.OooOo = null;
                this.OooOo0o = 1;
                if (r3.OooOo0o(r7, r2, this) != r0) goto L12;
                return r0;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @InterfaceC0687Ja
            public final Object OoooOoO(@InterfaceC1993ka Object r3) {
                InterfaceC4070oo000oo0<? super R> r4 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] r0 = (Object[]) this.OooOoO0;
                this.OooOoO.OooOo0o(r4, r0, this);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C4114OooOOoo(InterfaceC4066oo000oO<? extends T>[] r1, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2, InterfaceC3787oOo00OOO<? super C4114OooOOoo> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C4114OooOOoo r0 = new C4114OooOOoo(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C4114OooOOoo) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L12:
            return C1736hE.OooO00o;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r9 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] r2 = this.OooOoO0;
            InterfaceC4236oo0OO00o r3 = C4105oo00OO.OooO00o();
            C4897ooooo0.OooOo0o();
            OooO00o r4 = new OooO00o(this.OooOoO, null);
            this.OooOo0o = 1;
            if (C3181oO000oO0.OooO00o(r9, r2, r3, r4, this) != r0) goto L12;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object r6) {
            InterfaceC4070oo000oo0 r7 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] r0 = this.OooOoO0;
            InterfaceC4236oo0OO00o r1 = C4105oo00OO.OooO00o();
            C4897ooooo0.OooOo0o();
            OooO00o r2 = new OooO00o(this.OooOoO, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(r7, r0, r1, r2, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC4070oo000oo0) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineUnsafe$1$1", f = "Zip.kt", i = {}, l = {262, 262}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4115OooOo0<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public C4115OooOo0(InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super C4115OooOo0> r2) {
            this.OooOoO = r1;
            super(3, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(Object r1, Object r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            return Oooo((InterfaceC4070oo000oo0) r1, (Object[]) r2, r3);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r3, @InterfaceC1993ka T[] r4, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r5) {
            C4115OooOo0 r0 = new C4115OooOo0(this.OooOoO, r5);
            r0.OooOo = r3;
            r0.OooOoO0 = r4;
            return r0.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
        public final Object Oooo00O(@InterfaceC1993ka Object r6) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            C1301an.OooOOO(r6);
        L17:
            return C1736hE.OooO00o;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            InterfaceC4070oo000oo0 r2 = (InterfaceC4070oo000oo0) this.OooOo;
            C1301an.OooOOO(r6);
            InterfaceC4070oo000oo0 r3 = r2;
        L13:
            this.OooOo = null;
            this.OooOo0o = 2;
            if (r3.OooO0Oo(r6, this) != r0) goto L17;
            return r0;
        L10:
            C1301an.OooOOO(r6);
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] r7 = (Object[]) this.OooOoO0;
            InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> r5 = this.OooOoO;
            this.OooOo = r4;
            this.OooOo0o = 1;
            r6 = r5.Ooooo00(r7, this);
            r3 = r4;
            if (r6 != r0) goto L13;
            return r0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object r3) {
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] r0 = (Object[]) this.OooOoO0;
            Object r1 = this.OooOoO.Ooooo00(r0, this);
            C4631ooOoO000.OooO0o0(0);
            r4.OooO0Oo(r1, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOo00 */
    public static final class OooOo00<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOo00$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooOo00 OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO00o(OooOo00 r1, InterfaceC3787oOo00OOO r2) {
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

        public OooOo00(InterfaceC4066oo000oO[] r1, InterfaceC4244oo0OO0oo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            InterfaceC4066oo000oO[] r0 = this.OooOOoo;
            InterfaceC4236oo0OO00o r1 = C4105oo00OO.OooO00o();
            C4897ooooo0.OooOo0o();
            Object r8 = C3181oO000oO0.OooO00o(r6, r0, r1, new C4115OooOo0(this.OooOo00, null), r7);
            if (r8 != C4886ooooOo.OooOO0o()) goto L6;
            return r8;
        L6:
            return C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 r6, @InterfaceC1993ka InterfaceC3787oOo00OOO r7) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(this, r7);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO[] r0 = this.OooOOoo;
            InterfaceC4236oo0OO00o r1 = C4105oo00OO.OooO00o();
            C4897ooooo0.OooOo0o();
            C4115OooOo0 r2 = new C4115OooOo0(this.OooOo00, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(r6, r0, r1, r2, r7);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOo0O, reason: case insensitive filesystem */
    public static final class C4116OooOo0O extends O000OO0O implements InterfaceC4236oo0OO00o {
        public static final C4116OooOo0O OooOo00 = null;

        static {
            OooOo00 = new C4116OooOo0O();
        }

        public C4116OooOo0O() {
            super(0);
        }

        @InterfaceC0687Ja
        public final Void OooO0OO() {
            return null;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ Object OooOO0O() {
            return OooO0OO();
        }
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, T4, R> InterfaceC4066oo000oO<R> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> r4, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> r5, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4698ooo0000O<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r6) {
        return C4081oo00O00o.o00000O(new OooOOOO(new InterfaceC4066oo000oO[]{r2, r3, r4, r5}, null, r6));
    }

    public static final /* synthetic */ InterfaceC4236oo0OO00o OooO00o() {
        return OooOOo();
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, T4, T5, R> InterfaceC4066oo000oO<R> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> r4, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> r5, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T5> r6, @InterfaceC1993ka InterfaceC4698ooo0000O<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r7) {
        return new OooO0OO(new InterfaceC4066oo000oO[]{r2, r3, r4, r5, r6}, r7);
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, T4, R> InterfaceC4066oo000oO<R> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> r4, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> r5, @InterfaceC1993ka InterfaceC4248oo0OOOoO<? super T1, ? super T2, ? super T3, ? super T4, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r6) {
        return new OooO0O0(new InterfaceC4066oo000oO[]{r2, r3, r4, r5}, r6);
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, R> InterfaceC4066oo000oO<R> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> r4, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4247oo0OOOo<? super T1, ? super T2, ? super T3, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r5) {
        return new OooO00o(new InterfaceC4066oo000oO[]{r2, r3, r4}, r5);
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooO0o(Iterable<? extends InterfaceC4066oo000oO<? extends T>> r1, InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r2) {
        Object[] r3 = C3113o0oooOo0.o00ooOO(r1).toArray(new InterfaceC4066oo000oO[0]);
        if (r3 == null) goto L7;
        C4897ooooo0.OooOo0o();
        return new OooO0o((InterfaceC4066oo000oO[]) r3, r2);
    L7:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r0, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r1, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r2) {
        return C4081oo00O00o.o00000OO(r0, r1, r2);
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooO0oO(InterfaceC4066oo000oO<? extends T>[] r1, InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r2) {
        C4897ooooo0.OooOo0o();
        return new C4107OooO0o0(r1, r2);
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, T4, T5, R> InterfaceC4066oo000oO<R> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> r4, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> r5, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T5> r6, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4697ooo00000<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r7) {
        return C4081oo00O00o.o00000O(new C4111OooOOOo(new InterfaceC4066oo000oO[]{r2, r3, r4, r5, r6}, null, r7));
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, R> InterfaceC4066oo000oO<R> OooOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> r4, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4248oo0OOOoO<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super T3, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r5) {
        return C4081oo00O00o.o00000O(new OooOOO(new InterfaceC4066oo000oO[]{r2, r3, r4}, null, r5));
    }

    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooOO0O(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r3, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4247oo0OOOo<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r4) {
        return C4081oo00O00o.o00000O(new OooOOO0(new InterfaceC4066oo000oO[]{r2, r3}, null, r4));
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooOO0o(Iterable<? extends InterfaceC4066oo000oO<? extends T>> r2, @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r3) {
        Object[] r4 = C3113o0oooOo0.o00ooOO(r2).toArray(new InterfaceC4066oo000oO[0]);
        if (r4 == null) goto L7;
        C4897ooooo0.OooOo0o();
        return C4081oo00O00o.o00000O(new C4112OooOOo((InterfaceC4066oo000oO[]) r4, r3, null));
    L7:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooOOO(InterfaceC4066oo000oO<? extends T>[] r2, @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r3) {
        C4897ooooo0.OooOo0o();
        return C4081oo00O00o.o00000O(new C4114OooOOoo(r2, r3, null));
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooOOO0(InterfaceC4066oo000oO<? extends T>[] r2, @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r3) {
        C4897ooooo0.OooOo0o();
        return C4081oo00O00o.o00000O(new C4113OooOOo0(r2, r3, null));
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooOOOO(InterfaceC4066oo000oO<? extends T>[] r1, InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r2) {
        C4897ooooo0.OooOo0o();
        return new OooOo00(r1, r2);
    }

    @InterfaceC4821oooOooO0(name = "flowCombine")
    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooOOOo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r1, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r3) {
        return new C4106OooO0Oo(r1, r2, r3);
    }

    public static final <T> InterfaceC4236oo0OO00o<T[]> OooOOo() {
        return C4116OooOo0O.OooOo00;
    }

    @InterfaceC4821oooOooO0(name = "flowCombineTransform")
    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooOOo0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r3, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4247oo0OOOo<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r4) {
        return C4081oo00O00o.o00000O(new C4110OooOO0o(new InterfaceC4066oo000oO[]{r2, r3}, null, r4));
    }

    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooOOoo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r0, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r1, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r2) {
        return C3181oO000oO0.OooO0O0(r0, r1, r2);
    }
}
