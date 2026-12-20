package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oooO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n204#1,4:270\n225#1:274\n204#1,4:275\n225#1:279\n*S KotlinDebug\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n130#1:270,4\n130#1:274\n165#1:275,4\n165#1:279\n*E\n"})
public class C4711oooO00 {

    /* JADX INFO: renamed from: com.ninja.engine.oooO00$OooO00o */
    @InterfaceC1585eu({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1\n*L\n1#1,269:1\n*E\n"})
    public static final class OooO00o extends AbstractC1154Wm {
        public final /* synthetic */ InterfaceC4234oo0OO00<InterfaceC3787oOo00OOO<? super T>, Object> OooOo0;
        public int OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC3787oOo00OOO<? super T> r1, InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r2) {
            this.OooOo0 = r2;
            C4897ooooo0.OooOOO(r1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            super(r1);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.oooO00$OooO00o for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r3) {
            int r0 = r2.OooOo00;
            if (r0 == 0) goto L8;
            if (r0 != 1) goto L6;
            r2.OooOo00 = 2;
            com.ninja.engine.C1301an.OooOOO(r3);
            return r3;
        L6:
            java.lang.String r0 = "This coroutine had already completed".toString();
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException(r0);
            throw r3;
        L8:
            r2.OooOo00 = 1;
            com.ninja.engine.C1301an.OooOOO(r3);
            com.ninja.engine.InterfaceC4234oo0OO00<com.ninja.engine.InterfaceC3787oOo00OOO<? super T>, java.lang.Object> r3 = r2.OooOo0;
            java.lang.Object r2 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super T>) r2;
            java.lang.Object r3 = r3.OooOoO(r2);
            return r3;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO00$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2\n*L\n1#1,269:1\n*E\n"})
    public static final class OooO0O0 extends AbstractC3293oO0O0ooO {
        public int OooOo0O;
        public final /* synthetic */ InterfaceC4234oo0OO00<InterfaceC3787oOo00OOO<? super T>, Object> OooOo0o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC3787oOo00OOO<? super T> r1, InterfaceC3333oO0OoO r2, InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r3) {
            this.OooOo0o = r3;
            C4897ooooo0.OooOOO(r1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            super(r1, r2);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.oooO00$OooO0O0 for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r3) {
            int r0 = r2.OooOo0O;
            if (r0 == 0) goto L8;
            if (r0 != 1) goto L6;
            r2.OooOo0O = 2;
            com.ninja.engine.C1301an.OooOOO(r3);
            return r3;
        L6:
            java.lang.String r0 = "This coroutine had already completed".toString();
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException(r0);
            throw r3;
        L8:
            r2.OooOo0O = 1;
            com.ninja.engine.C1301an.OooOOO(r3);
            com.ninja.engine.InterfaceC4234oo0OO00<com.ninja.engine.InterfaceC3787oOo00OOO<? super T>, java.lang.Object> r3 = r2.OooOo0o;
            java.lang.Object r2 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super T>) r2;
            java.lang.Object r3 = r3.OooOoO(r2);
            return r3;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO00$OooO0OO */
    @InterfaceC1585eu({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n131#2:270\n*E\n"})
    public static final class OooO0OO extends AbstractC1154Wm {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooOo0;
        public int OooOo00;

        public OooO0OO(InterfaceC3787oOo00OOO r1, InterfaceC4234oo0OO00 r2) {
            this.OooOo0 = r2;
            C4897ooooo0.OooOOO(r1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public Object Oooo00O(@InterfaceC1993ka Object r3) {
            int r0 = this.OooOo00;
            if (r0 == 0) goto L8;
            if (r0 != 1) goto L7;
            this.OooOo00 = 2;
            C1301an.OooOOO(r3);
            return r3;
        L7:
            throw new IllegalStateException("This coroutine had already completed".toString());
        L8:
            this.OooOo00 = 1;
            C1301an.OooOOO(r3);
            C4897ooooo0.OooOOO(this.OooOo0, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
            return ((InterfaceC4234oo0OO00) YB.OooOOo0(this.OooOo0, 1)).OooOoO(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO00$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n131#2:270\n*E\n"})
    public static final class C4712OooO0Oo extends AbstractC3293oO0O0ooO {
        public int OooOo0O;
        public final /* synthetic */ InterfaceC4234oo0OO00 OooOo0o;

        public C4712OooO0Oo(InterfaceC3787oOo00OOO r1, InterfaceC3333oO0OoO r2, InterfaceC4234oo0OO00 r3) {
            this.OooOo0o = r3;
            C4897ooooo0.OooOOO(r1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            super(r1, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public Object Oooo00O(@InterfaceC1993ka Object r3) {
            int r0 = this.OooOo0O;
            if (r0 == 0) goto L8;
            if (r0 != 1) goto L7;
            this.OooOo0O = 2;
            C1301an.OooOOO(r3);
            return r3;
        L7:
            throw new IllegalStateException("This coroutine had already completed".toString());
        L8:
            this.OooOo0O = 1;
            C1301an.OooOOO(r3);
            C4897ooooo0.OooOOO(this.OooOo0o, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
            return ((InterfaceC4234oo0OO00) YB.OooOOo0(this.OooOo0o, 1)).OooOoO(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO00$OooO0o */
    @InterfaceC1585eu({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n166#2:270\n*E\n"})
    public static final class OooO0o extends AbstractC3293oO0O0ooO {
        public final /* synthetic */ Object OooOo;
        public int OooOo0O;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo0o;

        public OooO0o(InterfaceC3787oOo00OOO r1, InterfaceC3333oO0OoO r2, InterfaceC4244oo0OO0oo r3, Object r4) {
            this.OooOo0o = r3;
            this.OooOo = r4;
            C4897ooooo0.OooOOO(r1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            super(r1, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public Object Oooo00O(@InterfaceC1993ka Object r4) {
            int r0 = this.OooOo0O;
            if (r0 == 0) goto L8;
            if (r0 != 1) goto L7;
            this.OooOo0O = 2;
            C1301an.OooOOO(r4);
            return r4;
        L7:
            throw new IllegalStateException("This coroutine had already completed".toString());
        L8:
            this.OooOo0O = 1;
            C1301an.OooOOO(r4);
            C4897ooooo0.OooOOO(this.OooOo0o, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            return ((InterfaceC4244oo0OO0oo) YB.OooOOo0(this.OooOo0o, 2)).Ooooo00(this.OooOo, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO00$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n166#2:270\n*E\n"})
    public static final class C4713OooO0o0 extends AbstractC1154Wm {
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo0;
        public int OooOo00;
        public final /* synthetic */ Object OooOo0O;

        public C4713OooO0o0(InterfaceC3787oOo00OOO r1, InterfaceC4244oo0OO0oo r2, Object r3) {
            this.OooOo0 = r2;
            this.OooOo0O = r3;
            C4897ooooo0.OooOOO(r1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public Object Oooo00O(@InterfaceC1993ka Object r4) {
            int r0 = this.OooOo00;
            if (r0 == 0) goto L8;
            if (r0 != 1) goto L7;
            this.OooOo00 = 2;
            C1301an.OooOOO(r4);
            return r4;
        L7:
            throw new IllegalStateException("This coroutine had already completed".toString());
        L8:
            this.OooOo00 = 1;
            C1301an.OooOOO(r4);
            C4897ooooo0.OooOOO(this.OooOo0, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            return ((InterfaceC4244oo0OO0oo) YB.OooOOo0(this.OooOo0, 2)).Ooooo00(this.OooOo0O, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO00$OooO0oO, reason: case insensitive filesystem */
    public static final class C4714OooO0oO extends AbstractC1154Wm {
        public C4714OooO0oO(InterfaceC3787oOo00OOO<? super T> r2) {
            C4897ooooo0.OooOOO(r2, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            super(r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public Object Oooo00O(@InterfaceC1993ka Object r1) {
            C1301an.OooOOO(r1);
            return r1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO00$OooO0oo, reason: case insensitive filesystem */
    public static final class C4715OooO0oo extends AbstractC3293oO0O0ooO {
        public C4715OooO0oo(InterfaceC3787oOo00OOO<? super T> r2, InterfaceC3333oO0OoO r3) {
            C4897ooooo0.OooOOO(r2, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            super(r2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public Object Oooo00O(@InterfaceC1993ka Object r1) {
            C1301an.OooOOO(r1);
            return r1;
        }
    }

    public C4711oooO00() {
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static final <T> Object OooO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r1, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "completion");
        InterfaceC3787oOo00OOO r3 = OooO0Oo(C3773oOo000OO.OooO00o(r2));
        return ((InterfaceC4234oo0OO00) YB.OooOOo0(r1, 1)).OooOoO(r3);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final <T> InterfaceC3787oOo00OOO<C1736hE> OooO00o(InterfaceC3787oOo00OOO<? super T> r2, InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r3) {
        InterfaceC3333oO0OoO r0 = r2.OooO();
        if (r0 != C3750oOOooOo.OooOOoo) goto L6;
        return new OooO00o(r2, r3);
    L6:
        return new OooO0O0(r2, r0, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static <T> InterfaceC3787oOo00OOO<C1736hE> OooO0O0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r2, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "completion");
        InterfaceC3787oOo00OOO<?> r4 = C3773oOo000OO.OooO00o(r3);
        if ((r2 instanceof AbstractC2685o0O0oooo) == true) goto L10;
        InterfaceC3333oO0OoO r0 = r4.OooO();
        if (r0 != C3750oOOooOo.OooOOoo) goto L9;
        return new OooO0OO(r4, r2);
    L9:
        return new C4712OooO0Oo(r4, r0, r2);
    L10:
        return ((AbstractC2685o0O0oooo) r2).OooOoOO(r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static <R, T> InterfaceC3787oOo00OOO<C1736hE> OooO0OO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r2, R r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> r4) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r4, "completion");
        InterfaceC3787oOo00OOO<?> r5 = C3773oOo000OO.OooO00o(r4);
        if ((r2 instanceof AbstractC2685o0O0oooo) == true) goto L10;
        InterfaceC3333oO0OoO r0 = r5.OooO();
        if (r0 != C3750oOOooOo.OooOOoo) goto L9;
        return new C4713OooO0o0(r5, r2, r3);
    L9:
        return new OooO0o(r5, r0, r2, r3);
    L10:
        return ((AbstractC2685o0O0oooo) r2).OooOooo(r3, r5);
    }

    public static final <T> InterfaceC3787oOo00OOO<T> OooO0Oo(InterfaceC3787oOo00OOO<? super T> r2) {
        InterfaceC3333oO0OoO r0 = r2.OooO();
        if (r0 != C3750oOOooOo.OooOOoo) goto L6;
        return new C4714OooO0oO(r2);
    L6:
        return new C4715OooO0oo(r2, r0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T> Object OooO0o(InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super T> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "completion");
        if ((r1 instanceof AbstractC2685o0O0oooo) == true) goto L6;
        return OooO(r1, r2);
    L6:
        return ((InterfaceC4234oo0OO00) YB.OooOOo0(r1, 1)).OooOoO(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static <T> InterfaceC3787oOo00OOO<T> OooO0o0(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        if ((r1 instanceof AbstractC3293oO0O0ooO) == false) goto L5;
        AbstractC3293oO0O0ooO r0 = (AbstractC3293oO0O0ooO) r1;
    L6:
        if (r0 == null) goto L12;
        InterfaceC3787oOo00OOO<T> r2 = (InterfaceC3787oOo00OOO<T>) r0.Oooo0oo();
        if (r2 != null) goto L11;
        return r1;
    L11:
        return r2;
    L12:
        return r1;
    L5:
        r0 = null;
        goto L6
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R, T> Object OooO0oO(InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r1, R r2, InterfaceC3787oOo00OOO<? super T> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r3, "completion");
        if ((r1 instanceof AbstractC2685o0O0oooo) == true) goto L6;
        return OooOO0(r1, r2, r3);
    L6:
        return ((InterfaceC4244oo0OO0oo) YB.OooOOo0(r1, 2)).Ooooo00(r2, r3);
    }

    @InterfaceC4629ooOoO0
    public static final <R, P, T> Object OooO0oo(InterfaceC4245oo0OOO00<? super R, ? super P, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r1, R r2, P r3, InterfaceC3787oOo00OOO<? super T> r4) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r4, "completion");
        if ((r1 instanceof AbstractC2685o0O0oooo) == true) goto L6;
        return C4886ooooOo.OooOO0O(r1, r2, r3, r4);
    L6:
        return ((InterfaceC4245oo0OOO00) YB.OooOOo0(r1, 3)).OooOo0o(r2, r3, r4);
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static final <R, T> Object OooOO0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r1, R r2, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r3, "completion");
        InterfaceC3787oOo00OOO r4 = OooO0Oo(C3773oOo000OO.OooO00o(r3));
        return ((InterfaceC4244oo0OO0oo) YB.OooOOo0(r1, 2)).Ooooo00(r2, r4);
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static <R, P, T> Object OooOO0O(@InterfaceC1993ka InterfaceC4245oo0OOO00<? super R, ? super P, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r1, R r2, P r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> r4) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r4, "completion");
        InterfaceC3787oOo00OOO r5 = OooO0Oo(C3773oOo000OO.OooO00o(r4));
        return ((InterfaceC4245oo0OOO00) YB.OooOOo0(r1, 3)).OooOo0o(r2, r3, r5);
    }
}
