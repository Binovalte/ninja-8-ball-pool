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

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0099OooO00o(C0098OooO00o<? super T> c0098OooO00o, InterfaceC3787oOo00OOO<? super C0099OooO00o> interfaceC3787oOo00OOO) {
                        super(interfaceC3787oOo00OOO);
                        this.OooOo0o = c0098OooO00o;
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC0687Ja
                    public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                        this.OooOo0O = obj;
                        this.OooOo |= Integer.MIN_VALUE;
                        return this.OooOo0o.OooO0Oo(null, this);
                    }
                }

                public C0098OooO00o(InterfaceC2944o0o0OoO<C4615ooOo0Oo<Object>> interfaceC2944o0o0OoO, int i) {
                    this.OooOOoo = interfaceC2944o0o0OoO;
                    this.OooOo00 = i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    C0099OooO00o c0099OooO00o;
                    if (interfaceC3787oOo00OOO instanceof C0099OooO00o) {
                        c0099OooO00o = (C0099OooO00o) interfaceC3787oOo00OOO;
                        int i = c0099OooO00o.OooOo;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0099OooO00o.OooOo = i - Integer.MIN_VALUE;
                        } else {
                            c0099OooO00o = new C0099OooO00o(this, interfaceC3787oOo00OOO);
                        }
                    } else {
                        c0099OooO00o = new C0099OooO00o(this, interfaceC3787oOo00OOO);
                    }
                    Object obj = c0099OooO00o.OooOo0O;
                    Object objOooOO0o = C4721oooO00O0.OooOO0o();
                    int i2 = c0099OooO00o.OooOo;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            C1301an.OooOOO(obj);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C1301an.OooOOO(obj);
                        }
                        return C1736hE.OooO00o;
                    }
                    C1301an.OooOOO(obj);
                    InterfaceC2944o0o0OoO<C4615ooOo0Oo<Object>> interfaceC2944o0o0OoO = this.OooOOoo;
                    C4615ooOo0Oo<Object> c4615ooOo0Oo = new C4615ooOo0Oo<>(this.OooOo00, t);
                    c0099OooO00o.OooOo = 1;
                    if (interfaceC2944o0o0OoO.OoooOOo(c4615ooOo0Oo, c0099OooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    c0099OooO00o.OooOo = 2;
                    if (XK.OooO00o(c0099OooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    return C1736hE.OooO00o;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0097OooO00o(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, int i, AtomicInteger atomicInteger, InterfaceC2944o0o0OoO<C4615ooOo0Oo<Object>> interfaceC2944o0o0OoO, InterfaceC3787oOo00OOO<? super C0097OooO00o> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
                this.OooOo = interfaceC4066oo000oOArr;
                this.OooOoO0 = i;
                this.OooOoO = atomicInteger;
                this.OooOoOO = interfaceC2944o0o0OoO;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                return new C0097OooO00o(this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                return ((C0097OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                try {
                    if (i == 0) {
                        C1301an.OooOOO(obj);
                        InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOo;
                        int i2 = this.OooOoO0;
                        InterfaceC4066oo000oO interfaceC4066oo000oO = interfaceC4066oo000oOArr[i2];
                        C0098OooO00o c0098OooO00o = new C0098OooO00o(this.OooOoOO, i2);
                        this.OooOo0o = 1;
                        if (interfaceC4066oo000oO.OooO00o(c0098OooO00o, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj);
                    }
                    if (this.OooOoO.decrementAndGet() == 0) {
                        InterfaceC1157Wp.OooO00o.OooO00o(this.OooOoOO, null, 1, null);
                    }
                    return C1736hE.OooO00o;
                } catch (Throwable th) {
                    if (this.OooOoO.decrementAndGet() == 0) {
                        InterfaceC1157Wp.OooO00o.OooO00o(this.OooOoOO, null, 1, null);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, InterfaceC4236oo0OO00o<T[]> interfaceC4236oo0OO00o, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoo = interfaceC4066oo000oOArr;
            this.OooOooO = interfaceC4236oo0OO00o;
            this.OooOooo = interfaceC4245oo0OOO00;
            this.Oooo000 = interfaceC4070oo000oo0;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoo, this.OooOooO, this.OooOooo, this.Oooo000, interfaceC3787oOo00OOO);
            oooO00o.OooOoo0 = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00bc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c9 A[LOOP:0: B:28:0x00c9->B:48:?, LOOP_START, PHI: r6 r10
          0x00c9: PHI (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:25:0x00c4, B:48:?] A[DONT_GENERATE, DONT_INLINE]
          0x00c9: PHI (r10v8 com.ninja.engine.ooOo0Oo) = (r10v7 com.ninja.engine.ooOo0Oo), (r10v21 com.ninja.engine.ooOo0Oo) binds: [B:25:0x00c4, B:48:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:33:0x00df  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:40:0x0110 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x0111  */
        /* JADX WARN: Code duplicated, block: B:43:0x0133 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ee A[EDGE_INSN: B:46:0x00ee->B:35:0x00ee BREAK  A[LOOP:0: B:28:0x00c9->B:48:?], SYNTHETIC] */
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
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 313
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C3181oO000oO0.OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0O0 */
    public static final class OooO0O0<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo0;
        public final /* synthetic */ InterfaceC4066oo000oO OooOo00;

        public OooO0O0(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4066oo000oO interfaceC4066oo000oO2, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4066oo000oO2;
            this.OooOo0 = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO0oO = C3368oO0o0O0O.OooO0oO(new OooO0OO(interfaceC4070oo000oo0, this.OooOOoo, this.OooOo00, this.OooOo0, null), interfaceC3787oOo00OOO);
            return objOooO0oO == C4721oooO00O0.OooOO0o() ? objOooO0oO : C1736hE.OooO00o;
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC3195oO00OO interfaceC3195oO00OO, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0) {
                super(1);
                this.OooOo00 = interfaceC3195oO00OO;
                this.OooOo0 = interfaceC4070oo000oo0;
            }

            public final void OooO0OO(@InterfaceC0687Ja Throwable th) {
                if (this.OooOo00.OooO0o0()) {
                    this.OooOo00.OooO0Oo(new C0873OooOOOo(this.OooOo0));
                }
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
                OooO0OO(th);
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

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0100OooO00o(InterfaceC1132Vk<? extends Object> interfaceC1132Vk, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, T1 t1, InterfaceC3787oOo00OOO<? super C0100OooO00o> interfaceC3787oOo00OOO) {
                        super(2, interfaceC3787oOo00OOO);
                        this.OooOoO0 = interfaceC1132Vk;
                        this.OooOoO = interfaceC4070oo000oo0;
                        this.OooOoOO = interfaceC4245oo0OOO00;
                        this.OooOoo0 = t1;
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC1993ka
                    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                        return new C0100OooO00o(this.OooOoO0, this.OooOoO, this.OooOoOO, this.OooOoo0, interfaceC3787oOo00OOO);
                    }

                    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                    @InterfaceC0687Ja
                    /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
                    public final Object Ooooo00(@InterfaceC1993ka C1736hE c1736hE, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                        return ((C0100OooO00o) OooOooo(c1736hE, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                    }

                    /* JADX WARN: Code duplicated, block: B:29:0x006e A[RETURN] */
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
                    public final Object Oooo00O(@InterfaceC1993ka Object obj) throws Throwable {
                        Object objOooOoo;
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
                        Object objOooOO0o = C4721oooO00O0.OooOO0o();
                        int i = this.OooOo;
                        if (i != 0) {
                            if (i == 1) {
                                C1301an.OooOOO(obj);
                                objOooOoo = ((C2969o0oOo0) obj).OooOOOO();
                            } else if (i == 2) {
                                InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) this.OooOo0o;
                                C1301an.OooOOO(obj);
                                interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                                this.OooOo0o = null;
                                this.OooOo = 3;
                                if (interfaceC4070oo000oo0.OooO0Oo(obj, this) == objOooOO0o) {
                                    return objOooOO0o;
                                }
                            } else {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                C1301an.OooOOO(obj);
                            }
                            return C1736hE.OooO00o;
                        }
                        C1301an.OooOOO(obj);
                        InterfaceC1132Vk<Object> interfaceC1132Vk = this.OooOoO0;
                        this.OooOo = 1;
                        objOooOoo = interfaceC1132Vk.OooOoo(this);
                        if (objOooOoo == objOooOO0o) {
                            return objOooOO0o;
                        }
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = this.OooOoO;
                        if (objOooOoo instanceof C2969o0oOo0.OooO0OO) {
                            Throwable thOooO0o = C2969o0oOo0.OooO0o(objOooOoo);
                            if (thOooO0o == null) {
                                throw new C0873OooOOOo(interfaceC4070oo000oo2);
                            }
                            throw thOooO0o;
                        }
                        InterfaceC4245oo0OOO00<T1, T2, InterfaceC3787oOo00OOO<? super R>, Object> interfaceC4245oo0OOO00 = this.OooOoOO;
                        T1 t1 = this.OooOoo0;
                        if (objOooOoo == C0650Ia.OooO00o) {
                            objOooOoo = null;
                        }
                        this.OooOo0o = interfaceC4070oo000oo2;
                        this.OooOo = 2;
                        obj = interfaceC4245oo0OOO00.OooOo0o(t1, objOooOoo, this);
                        interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
                        if (obj == objOooOO0o) {
                            return objOooOO0o;
                        }
                        this.OooOo0o = null;
                        this.OooOo = 3;
                        if (interfaceC4070oo000oo0.OooO0Oo(obj, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                        return C1736hE.OooO00o;
                    }
                }

                /* JADX INFO: renamed from: com.ninja.engine.oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0, reason: collision with other inner class name */
                @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1", f = "Combine.kt", i = {}, l = {131}, m = "emit", n = {}, s = {})
                public static final class C0101OooO0O0 extends AbstractC3293oO0O0ooO {
                    public int OooOo;
                    public /* synthetic */ Object OooOo0O;
                    public final /* synthetic */ OooO00o<T> OooOo0o;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0101OooO0O0(OooO00o<? super T> oooO00o, InterfaceC3787oOo00OOO<? super C0101OooO0O0> interfaceC3787oOo00OOO) {
                        super(interfaceC3787oOo00OOO);
                        this.OooOo0o = oooO00o;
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
                public OooO00o(InterfaceC3333oO0OoO interfaceC3333oO0OoO, Object obj, InterfaceC1132Vk<? extends Object> interfaceC1132Vk, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
                    this.OooOOoo = interfaceC3333oO0OoO;
                    this.OooOo00 = obj;
                    this.OooOo0 = interfaceC1132Vk;
                    this.OooOo0O = interfaceC4070oo000oo0;
                    this.OooOo0o = interfaceC4245oo0OOO00;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T1 t1, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    C0101OooO0O0 c0101OooO0O0;
                    if (interfaceC3787oOo00OOO instanceof C0101OooO0O0) {
                        c0101OooO0O0 = (C0101OooO0O0) interfaceC3787oOo00OOO;
                        int i = c0101OooO0O0.OooOo;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0101OooO0O0.OooOo = i - Integer.MIN_VALUE;
                        } else {
                            c0101OooO0O0 = new C0101OooO0O0(this, interfaceC3787oOo00OOO);
                        }
                    } else {
                        c0101OooO0O0 = new C0101OooO0O0(this, interfaceC3787oOo00OOO);
                    }
                    Object obj = c0101OooO0O0.OooOo0O;
                    Object objOooOO0o = C4721oooO00O0.OooOO0o();
                    int i2 = c0101OooO0O0.OooOo;
                    if (i2 == 0) {
                        C1301an.OooOOO(obj);
                        InterfaceC3333oO0OoO interfaceC3333oO0OoO = this.OooOOoo;
                        C1736hE c1736hE = C1736hE.OooO00o;
                        Object obj2 = this.OooOo00;
                        C0100OooO00o c0100OooO00o = new C0100OooO00o(this.OooOo0, this.OooOo0O, this.OooOo0o, t1, null);
                        c0101OooO0O0.OooOo = 1;
                        if (C3021o0oOooOO.OooO0OO(interfaceC3333oO0OoO, c1736hE, obj2, c0100OooO00o, c0101OooO0O0) == objOooOO0o) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, InterfaceC3333oO0OoO interfaceC3333oO0OoO, Object obj, InterfaceC1132Vk<? extends Object> interfaceC1132Vk, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
                this.OooOo = interfaceC4066oo000oO;
                this.OooOoO0 = interfaceC3333oO0OoO;
                this.OooOoO = obj;
                this.OooOoOO = interfaceC1132Vk;
                this.OooOoo0 = interfaceC4070oo000oo0;
                this.OooOoo = interfaceC4245oo0OOO00;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                return new OooO0O0(this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO, this.OooOoo0, this.OooOoo, interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka C1736hE c1736hE, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                return ((OooO0O0) OooOooo(c1736hE, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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
                /*
                    r9 = this;
                    java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                    int r1 = r9.OooOo0o
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    com.ninja.engine.C1301an.OooOOO(r10)
                    goto L35
                Lf:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L17:
                    com.ninja.engine.C1301an.OooOOO(r10)
                    com.ninja.engine.oo000oO<T1> r10 = r9.OooOo
                    com.ninja.engine.oO000oO0$OooO0OO$OooO0O0$OooO00o r1 = new com.ninja.engine.oO000oO0$OooO0OO$OooO0O0$OooO00o
                    com.ninja.engine.oO0OoO r4 = r9.OooOoO0
                    java.lang.Object r5 = r9.OooOoO
                    com.ninja.engine.Vk<java.lang.Object> r6 = r9.OooOoOO
                    com.ninja.engine.oo000oo0<R> r7 = r9.OooOoo0
                    com.ninja.engine.oo0OOO00<T1, T2, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r8 = r9.OooOoo
                    r3 = r1
                    r3.<init>(r4, r5, r6, r7, r8)
                    r9.OooOo0o = r2
                    java.lang.Object r10 = r10.OooO00o(r1, r9)
                    if (r10 != r0) goto L35
                    return r0
                L35:
                    com.ninja.engine.hE r10 = com.ninja.engine.C1736hE.OooO00o
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C3181oO000oO0.OooO0OO.OooO0O0.Oooo00O(java.lang.Object):java.lang.Object");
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

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0103OooO00o(OooO00o<? super T> oooO00o, InterfaceC3787oOo00OOO<? super C0103OooO00o> interfaceC3787oOo00OOO) {
                        super(interfaceC3787oOo00OOO);
                        this.OooOo0o = oooO00o;
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC0687Ja
                    public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                        this.OooOo0O = obj;
                        this.OooOo |= Integer.MIN_VALUE;
                        return this.OooOo0o.OooO0Oo(null, this);
                    }
                }

                public OooO00o(InterfaceC0950Ph<Object> interfaceC0950Ph) {
                    this.OooOOoo = interfaceC0950Ph;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T2 t2, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    C0103OooO00o c0103OooO00o;
                    if (interfaceC3787oOo00OOO instanceof C0103OooO00o) {
                        c0103OooO00o = (C0103OooO00o) interfaceC3787oOo00OOO;
                        int i = c0103OooO00o.OooOo;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0103OooO00o.OooOo = i - Integer.MIN_VALUE;
                        } else {
                            c0103OooO00o = new C0103OooO00o(this, interfaceC3787oOo00OOO);
                        }
                    } else {
                        c0103OooO00o = new C0103OooO00o(this, interfaceC3787oOo00OOO);
                    }
                    Object obj = c0103OooO00o.OooOo0O;
                    Object objOooOO0o = C4721oooO00O0.OooOO0o();
                    int i2 = c0103OooO00o.OooOo;
                    if (i2 == 0) {
                        C1301an.OooOOO(obj);
                        InterfaceC1157Wp<Object> interfaceC1157WpOooO0oo = this.OooOOoo.OooO0oo();
                        Object obj2 = t2;
                        if (t2 == 0) {
                            obj2 = C0650Ia.OooO00o;
                        }
                        c0103OooO00o.OooOo = 1;
                        if (interfaceC1157WpOooO0oo.OoooOOo(obj2, c0103OooO00o) == objOooOO0o) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0102OooO0OO(InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO, InterfaceC3787oOo00OOO<? super C0102OooO0OO> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
                this.OooOoO0 = interfaceC4066oo000oO;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                C0102OooO0OO c0102OooO0OO = new C0102OooO0OO(this.OooOoO0, interfaceC3787oOo00OOO);
                c0102OooO0OO.OooOo = obj;
                return c0102OooO0OO;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<Object> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                return ((C0102OooO0OO) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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
                /*
                    r4 = this;
                    java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                    int r1 = r4.OooOo0o
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    com.ninja.engine.C1301an.OooOOO(r5)
                    goto L2e
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L17:
                    com.ninja.engine.C1301an.OooOOO(r5)
                    java.lang.Object r5 = r4.OooOo
                    com.ninja.engine.Ph r5 = (com.ninja.engine.InterfaceC0950Ph) r5
                    com.ninja.engine.oo000oO<T2> r1 = r4.OooOoO0
                    com.ninja.engine.oO000oO0$OooO0OO$OooO0OO$OooO00o r3 = new com.ninja.engine.oO000oO0$OooO0OO$OooO0OO$OooO00o
                    r3.<init>(r5)
                    r4.OooOo0o = r2
                    java.lang.Object r5 = r1.OooO00o(r3, r4)
                    if (r5 != r0) goto L2e
                    return r0
                L2e:
                    com.ninja.engine.hE r5 = com.ninja.engine.C1736hE.OooO00o
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C3181oO000oO0.OooO0OO.C0102OooO0OO.Oooo00O(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO, InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO2, InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4070oo000oo0;
            this.OooOoO = interfaceC4066oo000oO;
            this.OooOoOO = interfaceC4066oo000oO2;
            this.OooOoo0 = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0OO oooO0OO = new OooO0OO(this.OooOoO0, this.OooOoO, this.OooOoOO, this.OooOoo0, interfaceC3787oOo00OOO);
            oooO0OO.OooOo = obj;
            return oooO0OO;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0OO) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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
        public final Object Oooo00O(@InterfaceC1993ka Object obj) throws Throwable {
            InterfaceC1132Vk interfaceC1132Vk;
            InterfaceC1132Vk interfaceC1132Vk2;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            ?? r1 = this.OooOo0o;
            try {
                if (r1 != 0) {
                    if (r1 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1132Vk2 = (InterfaceC1132Vk) this.OooOo;
                    try {
                        C1301an.OooOOO(obj);
                        r1 = interfaceC1132Vk2;
                    } catch (C0873OooOOOo e) {
                        e = e;
                        C4036oo00.OooO0O0(e, this.OooOoO0);
                        r1 = interfaceC1132Vk2;
                    }
                    InterfaceC1132Vk.OooO00o.OooO0O0(r1, null, 1, null);
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj);
                InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0 = (InterfaceC3366oO0o0O0) this.OooOo;
                InterfaceC1132Vk interfaceC1132VkOooO0oo = C0805Nh.OooO0oo(interfaceC3366oO0o0O0, null, 0, new C0102OooO0OO(this.OooOoO, null), 3, null);
                InterfaceC3195oO00OO interfaceC3195oO00OOOooO0OO = C4778oooOOO00.OooO0OO(null, 1, null);
                ((InterfaceC1157Wp) interfaceC1132VkOooO0oo).OooOOOO(new OooO00o(interfaceC3195oO00OOOooO0OO, this.OooOoO0));
                try {
                    InterfaceC3333oO0OoO coroutineContext = interfaceC3366oO0o0O0.getCoroutineContext();
                    Object objOooO0O0 = Xy.OooO0O0(coroutineContext);
                    InterfaceC3333oO0OoO interfaceC3333oO0OoOOoooOO0 = interfaceC3366oO0o0O0.getCoroutineContext().OoooOO0(interfaceC3195oO00OOOooO0OO);
                    C1736hE c1736hE = C1736hE.OooO00o;
                    OooO0O0 oooO0O0 = new OooO0O0(this.OooOoOO, coroutineContext, objOooO0O0, interfaceC1132VkOooO0oo, this.OooOoO0, this.OooOoo0, null);
                    this.OooOo = interfaceC1132VkOooO0oo;
                    this.OooOo0o = 1;
                    interfaceC1132Vk = interfaceC1132VkOooO0oo;
                    try {
                        if (C3021o0oOooOO.OooO0Oo(interfaceC3333oO0OoOOoooOO0, c1736hE, null, oooO0O0, this, 4, null) == objOooOO0o) {
                            return objOooOO0o;
                        }
                        r1 = interfaceC1132Vk;
                        InterfaceC1132Vk.OooO00o.OooO0O0(r1, null, 1, null);
                        return C1736hE.OooO00o;
                    } catch (C0873OooOOOo e2) {
                        e = e2;
                        interfaceC1132Vk2 = interfaceC1132Vk;
                        C4036oo00.OooO0O0(e, this.OooOoO0);
                        r1 = interfaceC1132Vk2;
                    } catch (Throwable th) {
                        th = th;
                        r1 = interfaceC1132Vk;
                        InterfaceC1132Vk.OooO00o.OooO0O0(r1, null, 1, null);
                        throw th;
                    }
                } catch (C0873OooOOOo e3) {
                    e = e3;
                    interfaceC1132Vk = interfaceC1132VkOooO0oo;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC1132Vk = interfaceC1132VkOooO0oo;
                }
                C4036oo00.OooO0O0(e, this.OooOoO0);
                r1 = interfaceC1132Vk2;
                InterfaceC1132Vk.OooO00o.OooO0O0(r1, null, 1, null);
                return C1736hE.OooO00o;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static final <R, T> Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, @InterfaceC1993ka InterfaceC4236oo0OO00o<T[]> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO00o = C4071oo000ooO.OooO00o(new OooO00o(interfaceC4066oo000oOArr, interfaceC4236oo0OO00o, interfaceC4245oo0OOO00, interfaceC4070oo000oo0, null), interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        return new OooO0O0(interfaceC4066oo000oO2, interfaceC4066oo000oO, interfaceC4245oo0OOO00);
    }
}
