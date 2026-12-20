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

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C4091oo00O0o0.OooO0OO(null, null, null, this);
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
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO0O0.this.OooO00o(null, this);
            }
        }

        public OooO0O0(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4245oo0OOO00;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0087  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ab A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws Throwable {
            OooO00o oooO00o;
            OooO0O0<T> oooO0O0;
            C2020kz c2020kz;
            InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00;
            C1155Wn c1155Wn;
            Throwable th;
            C1155Wn c1155Wn2;
            Object objOooOo0o;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                try {
                    InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
                    oooO00o.OooOoO0 = this;
                    oooO00o.OooOoO = interfaceC4070oo000oo0;
                    oooO00o.OooOo0o = 1;
                    if (interfaceC4066oo000oO.OooO00o(interfaceC4070oo000oo0, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    oooO0O0 = this;
                    c1155Wn = new C1155Wn(interfaceC4070oo000oo0, oooO00o.OooO());
                    InterfaceC4245oo0OOO00 interfaceC4245oo0OOO01 = oooO0O0.OooOo00;
                    oooO00o.OooOoO0 = c1155Wn;
                    oooO00o.OooOoO = null;
                    oooO00o.OooOo0o = 3;
                    C4631ooOoO000.OooO0o0(6);
                    objOooOo0o = interfaceC4245oo0OOO01.OooOo0o(c1155Wn, null, oooO00o);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOooOo0o == objOooOO0o) {
                        return objOooOO0o;
                    }
                    c1155Wn2 = c1155Wn;
                    c1155Wn2.Oooo0O0();
                    return C1736hE.OooO00o;
                } catch (Throwable th2) {
                    th = th2;
                    oooO0O0 = this;
                    c2020kz = new C2020kz(th);
                    interfaceC4245oo0OOO00 = oooO0O0.OooOo00;
                    oooO00o.OooOoO0 = th;
                    oooO00o.OooOoO = null;
                    oooO00o.OooOo0o = 2;
                    if (C4091oo00O0o0.OooO0OO(c2020kz, interfaceC4245oo0OOO00, th, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    throw th;
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    Throwable th3 = (Throwable) oooO00o.OooOoO0;
                    C1301an.OooOOO(obj);
                    throw th3;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1155Wn2 = (C1155Wn) oooO00o.OooOoO0;
                try {
                    C1301an.OooOOO(obj);
                    c1155Wn2.Oooo0O0();
                    return C1736hE.OooO00o;
                } catch (Throwable th4) {
                    th = th4;
                    c1155Wn2.Oooo0O0();
                    throw th;
                }
            }
            interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) oooO00o.OooOoO;
            oooO0O0 = (OooO0O0) oooO00o.OooOoO0;
            try {
                C1301an.OooOOO(obj);
                c1155Wn = new C1155Wn(interfaceC4070oo000oo0, oooO00o.OooO());
                try {
                    InterfaceC4245oo0OOO00 interfaceC4245oo0OOO02 = oooO0O0.OooOo00;
                    oooO00o.OooOoO0 = c1155Wn;
                    oooO00o.OooOoO = null;
                    oooO00o.OooOo0o = 3;
                    C4631ooOoO000.OooO0o0(6);
                    objOooOo0o = interfaceC4245oo0OOO02.OooOo0o(c1155Wn, null, oooO00o);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOooOo0o == objOooOO0o) {
                        return objOooOO0o;
                    }
                    c1155Wn2 = c1155Wn;
                    c1155Wn2.Oooo0O0();
                    return C1736hE.OooO00o;
                } catch (Throwable th5) {
                    th = th5;
                    c1155Wn2 = c1155Wn;
                    c1155Wn2.Oooo0O0();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                c2020kz = new C2020kz(th);
                interfaceC4245oo0OOO00 = oooO0O0.OooOo00;
                oooO00o.OooOoO0 = th;
                oooO00o.OooOoO = null;
                oooO00o.OooOo0o = 2;
                if (C4091oo00O0o0.OooO0OO(c2020kz, interfaceC4245oo0OOO00, th, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
                throw th;
            }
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
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public Object OooOoOO;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO0OO.this.OooO00o(null, this);
            }
        }

        public OooO0OO(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            OooO0OO<T> oooO0OO;
            ?? r2;
            C1702gl.OooO00o oooO00o2;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        oooO00o2 = (C1702gl.OooO00o) oooO00o.OooOoOO;
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) oooO00o.OooOoO;
                        oooO0OO = (OooO0OO) oooO00o.OooOoO0;
                        C1301an.OooOOO(obj);
                        r2 = interfaceC4070oo000oo1;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1155Wn c1155Wn = (C1155Wn) oooO00o.OooOoO0;
                        C1301an.OooOOO(obj);
                        interfaceC4070oo000oo0 = c1155Wn;
                    }
                    ((C1155Wn) interfaceC4070oo000oo0).Oooo0O0();
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj);
                C1702gl.OooO00o oooO00o3 = new C1702gl.OooO00o();
                oooO00o3.OooOOoo = true;
                InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
                C4092OooO0Oo c4092OooO0Oo = new C4092OooO0Oo(oooO00o3, interfaceC4070oo000oo0);
                oooO00o.OooOoO0 = this;
                oooO00o.OooOoO = interfaceC4070oo000oo0;
                oooO00o.OooOoOO = oooO00o3;
                oooO00o.OooOo0o = 1;
                if (interfaceC4066oo000oO.OooO00o(c4092OooO0Oo, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
                oooO0OO = this;
                r2 = interfaceC4070oo000oo0;
                oooO00o2 = oooO00o3;
                if (oooO00o2.OooOOoo) {
                    C1155Wn c1155Wn2 = new C1155Wn(r2, oooO00o.OooO());
                    InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = oooO0OO.OooOo00;
                    oooO00o.OooOoO0 = c1155Wn2;
                    oooO00o.OooOoO = null;
                    oooO00o.OooOoOO = null;
                    oooO00o.OooOo0o = 2;
                    C4631ooOoO000.OooO0o0(6);
                    Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(c1155Wn2, oooO00o);
                    C4631ooOoO000.OooO0o0(7);
                    interfaceC4070oo000oo0 = c1155Wn2;
                    if (objOoooo00 == objOooOO0o) {
                        return objOooOO0o;
                    }
                    ((C1155Wn) interfaceC4070oo000oo0).Oooo0O0();
                }
                return C1736hE.OooO00o;
            } catch (Throwable th) {
                interfaceC4070oo000oo0.Oooo0O0();
                throw th;
            }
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4092OooO0Oo<? super T> c4092OooO0Oo, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo0o = c4092OooO0Oo;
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
        public C4092OooO0Oo(C1702gl.OooO00o oooO00o, InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0) {
            this.OooOOoo = oooO00o;
            this.OooOo00 = interfaceC4070oo000oo0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                this.OooOOoo.OooOOoo = false;
                InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0 = this.OooOo00;
                oooO00o.OooOo = 1;
                if (interfaceC4070oo000oo0.OooO0Oo(t, oooO00o) == objOooOO0o) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0120OooO00o(OooO00o<? super T> oooO00o, InterfaceC3787oOo00OOO<? super C0120OooO00o> interfaceC3787oOo00OOO) {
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
            public OooO00o(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0) {
                this.OooOOoo = interfaceC4245oo0OOO00;
                this.OooOo00 = interfaceC4070oo000oo0;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @InterfaceC0687Ja
            public final Object OooO00o(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C4631ooOoO000.OooO0o0(4);
                new C0120OooO00o(this, interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(5);
                this.OooOOoo.OooOo0o((InterfaceC4070oo000oo0<? super R>) this.OooOo00, t, interfaceC3787oOo00OOO);
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C0120OooO00o c0120OooO00o;
                if (interfaceC3787oOo00OOO instanceof C0120OooO00o) {
                    c0120OooO00o = (C0120OooO00o) interfaceC3787oOo00OOO;
                    int i = c0120OooO00o.OooOo;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0120OooO00o.OooOo = i - Integer.MIN_VALUE;
                    } else {
                        c0120OooO00o = new C0120OooO00o(this, interfaceC3787oOo00OOO);
                    }
                } else {
                    c0120OooO00o = new C0120OooO00o(this, interfaceC3787oOo00OOO);
                }
                Object obj = c0120OooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = c0120OooO00o.OooOo;
                if (i2 == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4245oo0OOO00 = this.OooOOoo;
                    InterfaceC4070oo000oo0<R> interfaceC4070oo000oo0 = this.OooOo00;
                    c0120OooO00o.OooOo = 1;
                    if (interfaceC4245oo0OOO00.OooOo0o((InterfaceC4070oo000oo0<? super R>) interfaceC4070oo000oo0, t, c0120OooO00o) == objOooOO0o) {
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
        public OooO0o(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super OooO0o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oO;
            this.OooOoO = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0o oooO0o = new OooO0o(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            oooO0o.OooOo = obj;
            return oooO0o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0o) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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
            /*
                r5 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r5.OooOo0o
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                com.ninja.engine.C1301an.OooOOO(r6)
                goto L30
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                com.ninja.engine.C1301an.OooOOO(r6)
                java.lang.Object r6 = r5.OooOo
                com.ninja.engine.oo000oo0 r6 = (com.ninja.engine.InterfaceC4070oo000oo0) r6
                com.ninja.engine.oo000oO<T> r1 = r5.OooOoO0
                com.ninja.engine.oo00O0o0$OooO0o$OooO00o r3 = new com.ninja.engine.oo00O0o0$OooO0o$OooO00o
                com.ninja.engine.oo0OOO00<com.ninja.engine.oo000oo0<? super R>, T, com.ninja.engine.oOo00OOO<? super com.ninja.engine.hE>, java.lang.Object> r4 = r5.OooOoO
                r3.<init>(r4, r6)
                r5.OooOo0o = r2
                java.lang.Object r6 = r1.OooO00o(r3, r5)
                if (r6 != r0) goto L30
                return r0
            L30:
                com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4091oo00O0o0.OooO0o.Oooo00O(java.lang.Object):java.lang.Object");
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
            /*
                r3 = this;
                java.lang.Object r4 = r3.OooOo
                com.ninja.engine.oo000oo0 r4 = (com.ninja.engine.InterfaceC4070oo000oo0) r4
                com.ninja.engine.oo000oO<T> r0 = r3.OooOoO0
                com.ninja.engine.oo00O0o0$OooO0o$OooO00o r1 = new com.ninja.engine.oo00O0o0$OooO0o$OooO00o
                com.ninja.engine.oo0OOO00<com.ninja.engine.oo000oo0<? super R>, T, com.ninja.engine.oOo00OOO<? super com.ninja.engine.hE>, java.lang.Object> r2 = r3.OooOoO
                r1.<init>(r2, r4)
                r4 = 0
                com.ninja.engine.C4631ooOoO000.OooO0o0(r4)
                r0.OooO00o(r1, r3)
                r4 = 1
                com.ninja.engine.C4631ooOoO000.OooO0o0(r4)
                com.ninja.engine.hE r4 = com.ninja.engine.C1736hE.OooO00o
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4091oo00O0o0.OooO0o.OoooOoO(java.lang.Object):java.lang.Object");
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
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public Object OooOoOO;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return C4093OooO0o0.this.OooO00o(null, this);
            }
        }

        public C4093OooO0o0(InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, InterfaceC4066oo000oO interfaceC4066oo000oO) {
            this.OooOOoo = interfaceC4244oo0OO0oo;
            this.OooOo00 = interfaceC4066oo000oO;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0082 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws Throwable {
            OooO00o oooO00o;
            Throwable th;
            C1155Wn c1155Wn;
            C4093OooO0o0<T> c4093OooO0o0;
            InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo1;
            InterfaceC4066oo000oO interfaceC4066oo000oO;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                C1155Wn c1155Wn2 = new C1155Wn(interfaceC4070oo000oo0, oooO00o.OooO());
                try {
                    InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOOoo;
                    oooO00o.OooOoO0 = this;
                    oooO00o.OooOoO = interfaceC4070oo000oo0;
                    oooO00o.OooOoOO = c1155Wn2;
                    oooO00o.OooOo0o = 1;
                    C4631ooOoO000.OooO0o0(6);
                    Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(c1155Wn2, oooO00o);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOoooo00 == objOooOO0o) {
                        return objOooOO0o;
                    }
                    c4093OooO0o0 = this;
                    interfaceC4070oo000oo1 = interfaceC4070oo000oo0;
                    c1155Wn = c1155Wn2;
                    c1155Wn.Oooo0O0();
                    interfaceC4066oo000oO = c4093OooO0o0.OooOo00;
                    oooO00o.OooOoO0 = null;
                    oooO00o.OooOoO = null;
                    oooO00o.OooOoOO = null;
                    oooO00o.OooOo0o = 2;
                    if (interfaceC4066oo000oO.OooO00o(interfaceC4070oo000oo1, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c1155Wn = c1155Wn2;
                    c1155Wn.Oooo0O0();
                    throw th;
                }
            } else if (i2 == 1) {
                c1155Wn = (C1155Wn) oooO00o.OooOoOO;
                interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) oooO00o.OooOoO;
                c4093OooO0o0 = (C4093OooO0o0) oooO00o.OooOoO0;
                try {
                    C1301an.OooOOO(obj);
                    c1155Wn.Oooo0O0();
                    interfaceC4066oo000oO = c4093OooO0o0.OooOo00;
                    oooO00o.OooOoO0 = null;
                    oooO00o.OooOoO = null;
                    oooO00o.OooOoOO = null;
                    oooO00o.OooOo0o = 2;
                    if (interfaceC4066oo000oO.OooO00o(interfaceC4070oo000oo1, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c1155Wn.Oooo0O0();
                    throw th;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0oO, reason: case insensitive filesystem */
    public static final class C4094OooO0oO<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o0$OooO0oO$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return C4094OooO0oO.this.OooO00o(null, this);
            }
        }

        public C4094OooO0oO(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new C4095OooO0oo(this.OooOo00, interfaceC4070oo000oo0), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
            C4095OooO0oo c4095OooO0oo = new C4095OooO0oo(this.OooOo00, interfaceC4070oo000oo0);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4066oo000oO.OooO00o(c4095OooO0oo, interfaceC3787oOo00OOO);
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4095OooO0oo<? super T> c4095OooO0oo, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo0o = c4095OooO0oo;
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
        public C4095OooO0oo(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0) {
            this.OooOOoo = interfaceC4245oo0OOO00;
            this.OooOo00 = interfaceC4070oo000oo0;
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
        public final Object OooO00o(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(this, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            this.OooOOoo.OooOo0o(this.OooOo00, t, interfaceC3787oOo00OOO);
            return C1736hE.OooO00o;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4245oo0OOO00 = this.OooOOoo;
                Object obj2 = this.OooOo00;
                oooO00o.OooOo = 1;
                if (interfaceC4245oo0OOO00.OooOo0o(obj2, t, oooO00o) == objOooOO0o) {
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

    public static final void OooO0O0(@InterfaceC1993ka InterfaceC4070oo000oo0<?> interfaceC4070oo000oo0) {
        if (interfaceC4070oo000oo0 instanceof C2020kz) {
            throw ((C2020kz) interfaceC4070oo000oo0).OooOOoo;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object OooO0OO(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, Throwable th, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(interfaceC3787oOo00OOO);
        }
        Object obj = oooO00o.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOo;
        try {
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                oooO00o.OooOo0O = th;
                oooO00o.OooOo = 1;
                if (interfaceC4245oo0OOO00.OooOo0o(interfaceC4070oo000oo0, th, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) oooO00o.OooOo0O;
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                C3844oOoOOOO0.OooO00o(th2, th);
            }
            throw th2;
        }
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        return new OooO0O0(interfaceC4066oo000oO, interfaceC4245oo0OOO00);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new C4093OooO0o0(interfaceC4244oo0OO0oo, interfaceC4066oo000oO);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new OooO0OO(interfaceC4066oo000oO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        return C4081oo00O00o.o00000O(new OooO0o(interfaceC4066oo000oO, interfaceC4245oo0OOO00, null));
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        return new C4094OooO0oO(interfaceC4066oo000oO, interfaceC4245oo0OOO00);
    }
}
