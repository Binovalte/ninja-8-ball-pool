package com.ninja.engine;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.oO000oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3181oO000oO0 {

    /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {androidx.constraintlayout.widget.OooO0o.o0000OoO, 79, 82}, m = "invokeSuspend", n = {"latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public int OooOoO;
        public int OooOoO0;
        public int OooOoOO;
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOoo;
        public /* synthetic */ Object OooOoo0;
        public final /* synthetic */ InterfaceC4236oo0OO00o<T[]> OooOooO;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOooo;
        public final /* synthetic */ InterfaceC4070oo000oo0<R> Oooo000;

        /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0097OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo;
            public int OooOo0o;
            public final /* synthetic */ AtomicInteger OooOoO;
            public final /* synthetic */ int OooOoO0;
            public final /* synthetic */ InterfaceC2944o0o0OoO<C4615ooOo0Oo<Object>> OooOoOO;

            /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            public static final class C0098OooO00o<T> implements InterfaceC4070oo000oo0 {
                public final /* synthetic */ InterfaceC2944o0o0OoO<C4615ooOo0Oo<Object>> OooOOoo;
                public final /* synthetic */ int OooOo00;

                /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO00o$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
                @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", i = {}, l = {35, 36}, m = "emit", n = {}, s = {})
                public static final class C0099OooO00o extends AbstractC3293oO0O0ooO {
                    public int OooOo;
                    public /* synthetic */ Object OooOo0O;
                    public final /* synthetic */ C0098OooO00o<T> OooOo0o;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C0099OooO00o(C0098OooO00o<? super T> r1, InterfaceC3787oOo00OOO<? super C0099OooO00o> r2) {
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

                public C0098OooO00o(InterfaceC2944o0o0OoO<C4615ooOo0Oo<Object>> r1, int r2) {
                    this.OooOOoo = r1;
                    this.OooOo00 = r2;
                }

                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r8) {
                    if ((r8 instanceof C0099OooO00o) == false) goto L7;
                    C0099OooO00o r0 = (C0099OooO00o) r8;
                    int r1 = r0.OooOo;
                    if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                    r0.OooOo = r1 - Integer.MIN_VALUE;
                L8:
                    Object r9 = r0.OooOo0O;
                    Object r2 = C4886ooooOo.OooOO0o();
                    int r3 = r0.OooOo;
                    if (r3 == 0) goto L16;
                    if (r3 == 1) goto L15;
                    if (r3 != 2) goto L14;
                    C1301an.OooOOO(r9);
                L23:
                    return C1736hE.OooO00o;
                L14:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L15:
                    C1301an.OooOOO(r9);
                L19:
                    r0.OooOo = 2;
                    if (XK.OooO00o(r0) != r2) goto L23;
                    return r2;
                L16:
                    C1301an.OooOOO(r9);
                    InterfaceC2944o0o0OoO<C4615ooOo0Oo<Object>> r10 = this.OooOOoo;
                    C4615ooOo0Oo<Object> r4 = new C4615ooOo0Oo(this.OooOo00, r7);
                    r0.OooOo = 1;
                    if (r10.OoooOOo(r4, r0) != r2) goto L19;
                    return r2;
                L7:
                    r0 = new C0099OooO00o(this, r8);
                    goto L8
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0097OooO00o(InterfaceC4066oo000oO<? extends T>[] r1, int r2, AtomicInteger r3, InterfaceC2944o0o0OoO<C4615ooOo0Oo<Object>> r4, InterfaceC3787oOo00OOO<? super C0097OooO00o> r5) {
                this.OooOo = r1;
                this.OooOoO0 = r2;
                this.OooOoO = r3;
                this.OooOoOO = r4;
                super(2, r5);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r8) {
                return new C0097OooO00o(this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO, r8);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC3366oO0o0O0 r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((C0097OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r7) {
                Object r0 = C4886ooooOo.OooOO0o();
                int r1 = this.OooOo0o;
                if (r1 == 0) goto L11;
                if (r1 != 1) goto L10;
                C1301an.OooOOO(r7);     // Catch: Throwable -> L7
            L15:
                if (this.OooOoO.decrementAndGet() != 0) goto L19;
                InterfaceC1157Wp.OooO00o.OooO00o(this.OooOoOO, null, 1, null);
            L19:
                return C1736hE.OooO00o;
            L10:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L11:
                C1301an.OooOOO(r7);
                InterfaceC4066oo000oO[] r8 = this.OooOo;     // Catch: Throwable -> L7
                int r2 = this.OooOoO0;     // Catch: Throwable -> L7
                InterfaceC4066oo000oO r9 = r8[r2];     // Catch: Throwable -> L7
                C0098OooO00o r4 = new C0098OooO00o(this.OooOoOO, r2);     // Catch: Throwable -> L7
                this.OooOo0o = 1;     // Catch: Throwable -> L7
                if (r9.OooO00o(r4, this) != r0) goto L15;
                return r0;
            L7:
                th = move-exception;
                if (this.OooOoO.decrementAndGet() != 0) goto L23;
                InterfaceC1157Wp.OooO00o.OooO00o(this.OooOoOO, null, 1, null);
            L23:
                throw th;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC3366oO0o0O0 r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1, r2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4066oo000oO<? extends T>[] r1, InterfaceC4236oo0OO00o<T[]> r2, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r3, InterfaceC4070oo000oo0<? super R> r4, InterfaceC3787oOo00OOO<? super OooO00o> r5) {
            this.OooOoo = r1;
            this.OooOooO = r2;
            this.OooOooo = r3;
            this.Oooo000 = r4;
            super(2, r5);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r9) {
            OooO00o r6 = new OooO00o(this.OooOoo, this.OooOooO, this.OooOooo, this.Oooo000, r9);
            r6.OooOoo0 = r8;
            return r6;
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0134 -> B:45:0x0136). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r24) {
            Object r1 = C4886ooooOo.OooOO0o();
            int r2 = this.OooOoOO;
            if (r2 == 0) goto L12;
            if (r2 == 1) goto L11;
            if (r2 == 2) goto L10;
            if (r2 == 3) goto L10;
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            int r3 = this.OooOoO;
            int r6 = this.OooOoO0;
            byte[] r7 = (byte[]) this.OooOo;
            InterfaceC2944o0o0OoO r8 = (InterfaceC2944o0o0OoO) this.OooOo0o;
            Object[] r9 = (Object[]) this.OooOoo0;
            C1301an.OooOOO(r24);
            int r21 = r3;
            byte[] r4 = r7;
            InterfaceC2944o0o0OoO r10 = r8;
        L45:
            Object[] r13 = r9;
        L20:
            int r11 = (byte) (r21 + 1);
            this.OooOoo0 = r13;
            this.OooOo0o = r10;
            this.OooOo = r4;
            this.OooOoO0 = r6;
            this.OooOoO = r11;
            this.OooOoOO = 1;
            Object r12 = r10.OooOoo(this);
            if (r12 != r1) goto L23;
            return r1;
        L23:
            r9 = r13;
        L24:
            C4615ooOo0Oo r14 = (C4615ooOo0Oo) C2969o0oOo0.OooO0oo(r12);
            if (r14 == null) goto L27;
        L28:
            int r15 = r14.OooO0o0();
            Object r16 = r9[r15];
            r9[r15] = r14.OooO0o();
            if (r16 != C0650Ia.OooO0O0) goto L32;
            r6 = r6 - 1;
        L32:
            if (r4[r15] == r11) goto L35;
            r4[r15] = (byte) r11;
            r14 = (C4615ooOo0Oo) C2969o0oOo0.OooO0oo(r10.OooOoO());
            if (r14 != null) goto L28;
        L35:
            if (r6 != 0) goto L44;
            Object[] r17 = (Object[]) this.OooOooO.OooOO0O();
            if (r17 != null) goto L41;
            InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> r18 = this.OooOooo;
            Object r19 = this.Oooo000;
            this.OooOoo0 = r9;
            this.OooOo0o = r10;
            this.OooOo = r4;
            this.OooOoO0 = r6;
            this.OooOoO = r11;
            this.OooOoOO = 2;
            if (r18.OooOo0o(r19, r9, this) != r1) goto L44;
            return r1;
        L41:
            C2840o0OoOoOo.o00000Oo(r9, r17, 0, 0, 0, 14, null);
            InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> r110 = this.OooOooo;
            Object r111 = this.Oooo000;
            this.OooOoo0 = r9;
            this.OooOo0o = r10;
            this.OooOo = r4;
            this.OooOoO0 = r6;
            this.OooOoO = r11;
            this.OooOoOO = 3;
            if (r110.OooOo0o(r111, r17, this) != r1) goto L44;
            return r1;
        L44:
            r21 = r11;
            goto L45
        L27:
            return C1736hE.OooO00o;
        L11:
            int r5 = this.OooOoO;
            r6 = this.OooOoO0;
            byte[] r20 = (byte[]) this.OooOo;
            InterfaceC2944o0o0OoO r22 = (InterfaceC2944o0o0OoO) this.OooOo0o;
            r9 = (Object[]) this.OooOoo0;
            C1301an.OooOOO(r24);
            r12 = ((C2969o0oOo0) r24).OooOOOO();
            r11 = r5;
            r4 = r20;
            r10 = r22;
            goto L24
        L12:
            C1301an.OooOOO(r24);
            InterfaceC3366oO0o0O0 r23 = (InterfaceC3366oO0o0O0) this.OooOoo0;
            int r112 = this.OooOoo.length;
            if (r112 == 0) goto L15;
            r13 = new Object[r112];
            C2840o0OoOoOo.o000o00O(r13, C0650Ia.OooO0O0, 0, 0, 6, null);
            InterfaceC2944o0o0OoO r25 = C2970o0oOo00.OooO0Oo(r112, null, null, 6, null);
            AtomicInteger r113 = new AtomicInteger(r112);
            r21 = 0;
            int r114 = 0;
        L17:
            if (r114 >= r112) goto L19;
            int r115 = r114;
            C2816o0OoO0Oo.OooO0o0(r23, null, null, new C0097OooO00o(this.OooOoo, r115, r113, r25, null), 3, null);
            r114 = r115 + 1;
            r113 = r113;
            goto L17
        L19:
            r4 = new byte[r112];
            r6 = r112;
            r10 = r25;
            goto L20
        L15:
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC3366oO0o0O0 r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo(r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0O0 */
    public static final class OooO0O0<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo0;
        public final /* synthetic */ InterfaceC4066oo000oO OooOo00;

        public OooO0O0(InterfaceC4066oo000oO r1, InterfaceC4066oo000oO r2, InterfaceC4245oo0OOO00 r3) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
            this.OooOo0 = r3;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r9) {
            Object r10 = C3368oO0o0O0O.OooO0oO(new OooO0OO(r8, this.OooOOoo, this.OooOo00, this.OooOo0, null), r9);
            if (r10 != C4886ooooOo.OooOO0o()) goto L6;
            return r10;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", i = {0}, l = {129}, m = "invokeSuspend", n = {SB.C1025OooOOoo.OooO0o}, s = {"L$0"})
    public static final class OooO0OO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4066oo000oO<T2> OooOoO;
        public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOoO0;
        public final /* synthetic */ InterfaceC4066oo000oO<T1> OooOoOO;
        public final /* synthetic */ InterfaceC4245oo0OOO00<T1, T2, InterfaceC3787oOo00OOO<? super R>, Object> OooOoo0;

        /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO00o */
        public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
            public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOo0;
            public final /* synthetic */ InterfaceC3195oO00OO OooOo00;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC3195oO00OO r1, InterfaceC4070oo000oo0<? super R> r2) {
                this.OooOo00 = r1;
                this.OooOo0 = r2;
                super(1);
            }

            public final void OooO0OO(@InterfaceC0687Ja Throwable r3) {
                if (this.OooOo00.OooO0o0() == false) goto L6;
                this.OooOo00.OooO0Oo(new C0873OooOOOo(this.OooOo0));
                return;
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable r1) {
                OooO0OO(r1);
                return C1736hE.OooO00o;
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<C1736hE, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public final /* synthetic */ InterfaceC4066oo000oO<T1> OooOo;
            public int OooOo0o;
            public final /* synthetic */ Object OooOoO;
            public final /* synthetic */ InterfaceC3333oO0OoO OooOoO0;
            public final /* synthetic */ InterfaceC1132Vk<Object> OooOoOO;
            public final /* synthetic */ InterfaceC4245oo0OOO00<T1, T2, InterfaceC3787oOo00OOO<? super R>, Object> OooOoo;
            public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOoo0;

            /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO0O0$OooO00o */
            public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
                public final /* synthetic */ InterfaceC3333oO0OoO OooOOoo;
                public final /* synthetic */ InterfaceC1132Vk<Object> OooOo0;
                public final /* synthetic */ Object OooOo00;
                public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOo0O;
                public final /* synthetic */ InterfaceC4245oo0OOO00<T1, T2, InterfaceC3787oOo00OOO<? super R>, Object> OooOo0o;

                /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO00o, reason: collision with other inner class name */
                @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", i = {}, l = {132, 135, 135}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0100OooO00o extends Zw implements InterfaceC4244oo0OO0oo<C1736hE, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                    public int OooOo;
                    public Object OooOo0o;
                    public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOoO;
                    public final /* synthetic */ InterfaceC1132Vk<Object> OooOoO0;
                    public final /* synthetic */ InterfaceC4245oo0OOO00<T1, T2, InterfaceC3787oOo00OOO<? super R>, Object> OooOoOO;
                    public final /* synthetic */ T1 OooOoo0;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C0100OooO00o(InterfaceC1132Vk<? extends Object> r1, InterfaceC4070oo000oo0<? super R> r2, InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r3, T1 r4, InterfaceC3787oOo00OOO<? super C0100OooO00o> r5) {
                        this.OooOoO0 = r1;
                        this.OooOoO = r2;
                        this.OooOoOO = r3;
                        this.OooOoo0 = r4;
                        super(2, r5);
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC1993ka
                    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r8) {
                        return new C0100OooO00o(this.OooOoO0, this.OooOoO, this.OooOoOO, this.OooOoo0, r8);
                    }

                    @InterfaceC0687Ja
                    public final Object Oooo(@InterfaceC1993ka C1736hE r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                        return ((C0100OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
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
                    public final Object Oooo00O(@InterfaceC1993ka Object r9) {
                        Object r0 = C4886ooooOo.OooOO0o();
                        int r1 = this.OooOo;
                        if (r1 == 0) goto L12;
                        if (r1 == 1) goto L11;
                        if (r1 == 2) goto L10;
                        if (r1 != 3) goto L9;
                        C1301an.OooOOO(r9);
                    L31:
                        return C1736hE.OooO00o;
                    L9:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    L10:
                        InterfaceC4070oo000oo0 r2 = (InterfaceC4070oo000oo0) this.OooOo0o;
                        C1301an.OooOOO(r9);
                        InterfaceC4070oo000oo0 r3 = r2;
                    L27:
                        this.OooOo0o = null;
                        this.OooOo = 3;
                        if (r3.OooO0Oo(r9, this) != r0) goto L31;
                        return r0;
                    L11:
                        C1301an.OooOOO(r9);
                        Object r10 = ((C2969o0oOo0) r9).OooOOOO();
                    L15:
                        InterfaceC4070oo000oo0 r4 = this.OooOoO;
                        if ((r10 instanceof C2969o0oOo0.OooO0OO) == false) goto L21;
                        Throwable r11 = C2969o0oOo0.OooO0o(r10);
                        if (r11 == null) goto L20;
                        throw r11;
                    L20:
                        throw new C0873OooOOOo(r4);
                    L21:
                        InterfaceC4245oo0OOO00<T1, T2, InterfaceC3787oOo00OOO<? super R>, Object> r5 = this.OooOoOO;
                        T1 r6 = this.OooOoo0;
                        if (r10 != C0650Ia.OooO00o) goto L24;
                        r10 = null;
                    L24:
                        this.OooOo0o = r4;
                        this.OooOo = 2;
                        r9 = r5.OooOo0o(r6, r10, this);
                        r3 = r4;
                        if (r9 != r0) goto L27;
                        return r0;
                    L12:
                        C1301an.OooOOO(r9);
                        InterfaceC1132Vk<Object> r12 = this.OooOoO0;
                        this.OooOo = 1;
                        r10 = r12.OooOoo(this);
                        if (r10 != r0) goto L15;
                        return r0;
                    }

                    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                    public /* bridge */ /* synthetic */ Object Ooooo00(C1736hE r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                        return Oooo(r1, r2);
                    }
                }

                /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0, reason: collision with other inner class name */
                @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1", f = "Combine.kt", i = {}, l = {131}, m = "emit", n = {}, s = {})
                public static final class C0101OooO0O0 extends AbstractC3293oO0O0ooO {
                    public int OooOo;
                    public /* synthetic */ Object OooOo0O;
                    public final /* synthetic */ OooO00o<T> OooOo0o;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C0101OooO0O0(OooO00o<? super T> r1, InterfaceC3787oOo00OOO<? super C0101OooO0O0> r2) {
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
                public OooO00o(InterfaceC3333oO0OoO r1, Object r2, InterfaceC1132Vk<? extends Object> r3, InterfaceC4070oo000oo0<? super R> r4, InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r5) {
                    this.OooOOoo = r1;
                    this.OooOo00 = r2;
                    this.OooOo0 = r3;
                    this.OooOo0O = r4;
                    this.OooOo0o = r5;
                }

                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T1 r13, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r14) {
                    if ((r14 instanceof C0101OooO0O0) == false) goto L7;
                    C0101OooO0O0 r0 = (C0101OooO0O0) r14;
                    int r1 = r0.OooOo;
                    if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                    r0.OooOo = r1 - Integer.MIN_VALUE;
                L8:
                    Object r15 = r0.OooOo0O;
                    Object r2 = C4886ooooOo.OooOO0o();
                    int r3 = r0.OooOo;
                    if (r3 == 0) goto L14;
                    if (r3 != 1) goto L13;
                    C1301an.OooOOO(r15);
                L18:
                    return C1736hE.OooO00o;
                L13:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L14:
                    C1301an.OooOOO(r15);
                    InterfaceC3333oO0OoO r16 = this.OooOOoo;
                    C1736hE r4 = C1736hE.OooO00o;
                    Object r5 = this.OooOo00;
                    C0100OooO00o r11 = new C0100OooO00o(this.OooOo0, this.OooOo0O, this.OooOo0o, r13, null);
                    r0.OooOo = 1;
                    if (C3021o0oOooOO.OooO0OO(r16, r4, r5, r11, r0) != r2) goto L18;
                    return r2;
                L7:
                    r0 = new C0101OooO0O0(this, r14);
                    goto L8
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4066oo000oO<? extends T1> r1, InterfaceC3333oO0OoO r2, Object r3, InterfaceC1132Vk<? extends Object> r4, InterfaceC4070oo000oo0<? super R> r5, InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r6, InterfaceC3787oOo00OOO<? super OooO0O0> r7) {
                this.OooOo = r1;
                this.OooOoO0 = r2;
                this.OooOoO = r3;
                this.OooOoOO = r4;
                this.OooOoo0 = r5;
                this.OooOoo = r6;
                super(2, r7);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r9, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r10) {
                return new OooO0O0(this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO, this.OooOoo0, this.OooOoo, r10);
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka C1736hE r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((OooO0O0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.oO000oO0$OooO0OO$OooO0O0 for r9v1 'this'  com.ninja.engine.oOo00OOO
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @com.ninja.engine.InterfaceC0687Ja
            public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r10) {
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
                int r1 = r9.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L6;
                com.ninja.engine.C1301an.OooOOO(r10);
            L11:
                com.ninja.engine.C1736hE r10 = com.ninja.engine.C1736hE.OooO00o;
                return r10;
            L6:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw r10;
            L8:
                com.ninja.engine.C1301an.OooOOO(r10);
                com.ninja.engine.InterfaceC4066oo000oO<T1> r10 = r9.OooOo;
                com.ninja.engine.InterfaceC3333oO0OoO r4 = r9.OooOoO0;
                java.lang.Object r5 = r9.OooOoO;
                com.ninja.engine.InterfaceC1132Vk<java.lang.Object> r6 = r9.OooOoOO;
                com.ninja.engine.InterfaceC4070oo000oo0<R> r7 = r9.OooOoo0;
                com.ninja.engine.InterfaceC4245oo0OOO00<T1, T2, com.ninja.engine.InterfaceC3787oOo00OOO<? super R>, java.lang.Object> r8 = r9.OooOoo;
                com.ninja.engine.C3181oO000oO0.OooO0OO.OooO0O0.OooO00o r1 = new com.ninja.engine.C3181oO000oO0.OooO0OO.OooO0O0.OooO00o(r4, r5, r6, r7, r8);
                r9.OooOo0o = 1;
                com.ninja.engine.C3181oO000oO0.OooO0OO.OooO0O0.OooO00o r1 = r1;
                com.ninja.engine.InterfaceC3787oOo00OOO r9 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r9;
                java.lang.Object r10 = r10.OooO00o(r1, r9);
                if (r10 != r0) goto L11;
                return r0;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(C1736hE r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1, r2);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO0OO, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1", f = "Combine.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0102OooO0OO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super Object>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4066oo000oO<T2> OooOoO0;

            /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO0OO$OooO00o */
            public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
                public final /* synthetic */ InterfaceC0950Ph<Object> OooOOoo;

                /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO0OO$OooO00o$OooO00o, reason: collision with other inner class name */
                @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1", f = "Combine.kt", i = {}, l = {androidx.constraintlayout.widget.OooO0o.o000Oo}, m = "emit", n = {}, s = {})
                public static final class C0103OooO00o extends AbstractC3293oO0O0ooO {
                    public int OooOo;
                    public /* synthetic */ Object OooOo0O;
                    public final /* synthetic */ OooO00o<T> OooOo0o;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C0103OooO00o(OooO00o<? super T> r1, InterfaceC3787oOo00OOO<? super C0103OooO00o> r2) {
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

                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T2 r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
                    if ((r6 instanceof C0103OooO00o) == false) goto L7;
                    C0103OooO00o r0 = (C0103OooO00o) r6;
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
                    InterfaceC1157Wp<Object> r8 = this.OooOOoo.OooO0oo();
                    Object r9 = r5;
                    if (r5 != 0) goto L17;
                    r9 = C0650Ia.OooO00o;
                L17:
                    r0.OooOo = 1;
                    if (r8.OoooOOo(r9, r0) != r2) goto L21;
                    return r2;
                L7:
                    r0 = new C0103OooO00o(this, r6);
                    goto L8
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0102OooO0OO(InterfaceC4066oo000oO<? extends T2> r1, InterfaceC3787oOo00OOO<? super C0102OooO0OO> r2) {
                this.OooOoO0 = r1;
                super(2, r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                C0102OooO0OO r0 = new C0102OooO0OO(this.OooOoO0, r4);
                r0.OooOo = r3;
                return r0;
            }

            @InterfaceC0687Ja
            public final Object Oooo(@InterfaceC1993ka InterfaceC0950Ph<Object> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((C0102OooO0OO) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.ninja.engine.oOo00OOO to com.ninja.engine.oO000oO0$OooO0OO$OooO0OO for r4v1 'this'  com.ninja.engine.oOo00OOO
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @com.ninja.engine.InterfaceC0687Ja
            public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r5) {
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
                int r1 = r4.OooOo0o;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L6;
                com.ninja.engine.C1301an.OooOOO(r5);
            L11:
                com.ninja.engine.C1736hE r5 = com.ninja.engine.C1736hE.OooO00o;
                return r5;
            L6:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw r5;
            L8:
                com.ninja.engine.C1301an.OooOOO(r5);
                java.lang.Object r5 = r4.OooOo;
                com.ninja.engine.InterfaceC0950Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5;
                com.ninja.engine.InterfaceC4066oo000oO<T2> r1 = r4.OooOoO0;
                com.ninja.engine.C3181oO000oO0.OooO0OO.C0102OooO0OO.OooO00o r3 = new com.ninja.engine.C3181oO000oO0.OooO0OO.C0102OooO0OO.OooO00o(r5);
                r4.OooOo0o = 1;
                com.ninja.engine.C3181oO000oO0.OooO0OO.C0102OooO0OO.OooO00o r3 = r3;
                com.ninja.engine.InterfaceC3787oOo00OOO r4 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE>) r4;
                java.lang.Object r5 = r1.OooO00o(r3, r4);
                if (r5 != r0) goto L11;
                return r0;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC0950Ph<? super Object> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo(r1, r2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4070oo000oo0<? super R> r1, InterfaceC4066oo000oO<? extends T2> r2, InterfaceC4066oo000oO<? extends T1> r3, InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r4, InterfaceC3787oOo00OOO<? super OooO0OO> r5) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            this.OooOoOO = r3;
            this.OooOoo0 = r4;
            super(2, r5);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r9) {
            OooO0OO r6 = new OooO0OO(this.OooOoO0, this.OooOoO, this.OooOoOO, this.OooOoo0, r9);
            r6.OooOo = r8;
            return r6;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC3366oO0o0O0 r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO0OO) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v12, types: [com.ninja.engine.Vk] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.ninja.engine.Vk] */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r20) {
            Object r0 = C4886ooooOo.OooOO0o();
            ?? r1 = this.OooOo0o;
            if (r1 == 0) goto L14;
            if (r1 != 1) goto L13;
            InterfaceC1132Vk r2 = (InterfaceC1132Vk) this.OooOo;
            C1301an.OooOOO(r20);     // Catch: Throwable -> L8 C0873OooOOOo -> L10
            r1 = r2;
        L36:
        L21:
            InterfaceC1132Vk.OooO00o.OooO0O0(r1, null, 1, null);
            return C1736hE.OooO00o;
        L10:
            e = e;
        L30:
            C4036oo00.OooO0O0(e, this.OooOoO0);     // Catch: Throwable -> L8
            r1 = r2;
            goto L36
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r20);
            InterfaceC3366oO0o0O0 r3 = (InterfaceC3366oO0o0O0) this.OooOo;
            InterfaceC1132Vk r7 = C0805Nh.OooO0oo(r3, null, 0, new C0102OooO0OO(this.OooOoO, null), 3, null);
            InterfaceC3195oO00OO r4 = C4775oooOO0oo.OooO0OO(null, 1, null);
            ((InterfaceC1157Wp) r7).OooOOOO(new OooO00o(r4, this.OooOoO0));
            InterfaceC3333oO0OoO r13 = r3.o000oOoO();     // Catch: Throwable -> L26 C0873OooOOOo -> L28
            Object r14 = Xy.OooO0O0(r13);     // Catch: Throwable -> L26 C0873OooOOOo -> L28
            InterfaceC3333oO0OoO r5 = r3.o000oOoO().OoooOO0(r4);     // Catch: Throwable -> L26 C0873OooOOOo -> L28
            C1736hE r6 = C1736hE.OooO00o;     // Catch: Throwable -> L26 C0873OooOOOo -> L28
            OooO0O0 r8 = new OooO0O0(this.OooOoOO, r13, r14, r7, this.OooOoO0, this.OooOoo0, null);     // Catch: Throwable -> L26 C0873OooOOOo -> L28
            this.OooOo = r7;     // Catch: Throwable -> L26 C0873OooOOOo -> L28
            this.OooOo0o = 1;     // Catch: Throwable -> L26 C0873OooOOOo -> L28
            InterfaceC1132Vk r12 = r7;
            if (C3021o0oOooOO.OooO0Oo(r5, r6, null, r8, this, 4, null) != r0) goto L20;
            return r0;
        L20:
            r1 = r12;
            goto L21
        L24:
            e = e;
        L25:
            r2 = r12;
        L22:
            th = th;
        L23:
            r1 = r12;
        L34:
            InterfaceC1132Vk.OooO00o.OooO0O0(r1, null, 1, null);
            throw th;
        L28:
            e = e;
            r12 = r7;
        L26:
            th = th;
            r12 = r7;
        L8:
            th = th;
            goto L34
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC3366oO0o0O0 r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo(r1, r2);
        }
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static final <R, T> Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> r7, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T>[] r8, @InterfaceC1993ka InterfaceC4236oo0OO00o<T[]> r9, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r10, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r11) {
        Object r12 = C4071oo000ooO.OooO00o(new OooO00o(r8, r9, r10, r7, null), r11);
        if (r12 != C4886ooooOo.OooOO0o()) goto L6;
        return r12;
    L6:
        return C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> r1, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> r2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r3) {
        return new OooO0O0(r2, r1, r3);
    }
}
