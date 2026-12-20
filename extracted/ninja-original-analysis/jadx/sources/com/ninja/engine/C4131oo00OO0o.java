package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00OO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4131oo00OO0o {

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO */
    public static final class OooO<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.C1706OooO0oo<R> OooOOoo;
        public final /* synthetic */ InterfaceC4070oo000oo0<R> OooOo0;
        public final /* synthetic */ InterfaceC4245oo0OOO00<R, T, InterfaceC3787oOo00OOO<? super R>, Object> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", f = "Transform.kt", i = {0}, l = {103, Oo0OoOO.OooOO0O}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo;
            public Object OooOo0O;
            public Object OooOo0o;
            public int OooOoO;
            public final /* synthetic */ OooO<T> OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooO<? super T> oooO, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOoO0 = oooO;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo = obj;
                this.OooOoO |= Integer.MIN_VALUE;
                return this.OooOoO0.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO(C1702gl.C1706OooO0oo<R> c1706OooO0oo, InterfaceC4245oo0OOO00<? super R, ? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0) {
            this.OooOOoo = c1706OooO0oo;
            this.OooOo00 = interfaceC4245oo0OOO00;
            this.OooOo0 = interfaceC4070oo000oo0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            OooO<T> oooO;
            C1702gl.C1706OooO0oo c1706OooO0oo;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOoO;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOoO = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOoO;
            if (i2 != 0) {
                if (i2 == 1) {
                    c1706OooO0oo = (C1702gl.C1706OooO0oo) oooO00o.OooOo0o;
                    oooO = (OooO) oooO00o.OooOo0O;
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
            C1702gl.C1706OooO0oo c1706OooO0oo2 = this.OooOOoo;
            InterfaceC4245oo0OOO00<R, T, InterfaceC3787oOo00OOO<? super R>, Object> interfaceC4245oo0OOO00 = this.OooOo00;
            T t2 = c1706OooO0oo2.OooOOoo;
            oooO00o.OooOo0O = this;
            oooO00o.OooOo0o = c1706OooO0oo2;
            oooO00o.OooOoO = 1;
            Object objOooOo0o = interfaceC4245oo0OOO00.OooOo0o((R) t2, t, oooO00o);
            if (objOooOo0o == objOooOO0o) {
                return objOooOO0o;
            }
            oooO = this;
            obj = (T) objOooOo0o;
            c1706OooO0oo = c1706OooO0oo2;
            c1706OooO0oo.OooOOoo = (T) obj;
            InterfaceC4070oo000oo0<R> interfaceC4070oo000oo0 = oooO.OooOo0;
            T t3 = oooO.OooOOoo.OooOOoo;
            oooO00o.OooOo0O = null;
            oooO00o.OooOo0o = null;
            oooO00o.OooOoO = 2;
            if (interfaceC4070oo000oo0.OooO0Oo((R) t3, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0128OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public C0128OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO00o.this.OooO00o(null, this);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO00o$OooO0O0 */
        public static final class OooO0O0<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;
            public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO00o$OooO0O0$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {223, 223}, m = "emit", n = {"value", "$this$filter_u24lambda_u2d0"}, s = {"L$0", "L$1"})
            public static final class C0129OooO00o extends AbstractC3293oO0O0ooO {
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;
                public Object OooOoO;
                public Object OooOoO0;

                public C0129OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return OooO0O0.this.OooO0Oo(null, this);
                }
            }

            public OooO0O0(InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
                this.OooOOoo = interfaceC4070oo000oo0;
                this.OooOo00 = interfaceC4244oo0OO0oo;
            }

            @InterfaceC0687Ja
            public final Object OooO00o(Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                C4631ooOoO000.OooO0o0(4);
                new C0129OooO00o(interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(5);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = this.OooOOoo;
                if (((Boolean) this.OooOo00.Ooooo00(obj, interfaceC3787oOo00OOO)).booleanValue()) {
                    C4631ooOoO000.OooO0o0(0);
                    interfaceC4070oo000oo0.OooO0Oo(obj, interfaceC3787oOo00OOO);
                    C4631ooOoO000.OooO0o0(1);
                }
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C0129OooO00o c0129OooO00o;
                Object obj;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
                if (interfaceC3787oOo00OOO instanceof C0129OooO00o) {
                    c0129OooO00o = (C0129OooO00o) interfaceC3787oOo00OOO;
                    int i = c0129OooO00o.OooOo0o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0129OooO00o.OooOo0o = i - Integer.MIN_VALUE;
                    } else {
                        c0129OooO00o = new C0129OooO00o(interfaceC3787oOo00OOO);
                    }
                } else {
                    c0129OooO00o = new C0129OooO00o(interfaceC3787oOo00OOO);
                }
                Object obj2 = c0129OooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = c0129OooO00o.OooOo0o;
                if (i2 != 0) {
                    if (i2 == 1) {
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) c0129OooO00o.OooOoO;
                        obj = c0129OooO00o.OooOoO0;
                        C1301an.OooOOO(obj2);
                        interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj2);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj2);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = this.OooOOoo;
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOo00;
                c0129OooO00o.OooOoO0 = t;
                c0129OooO00o.OooOoO = interfaceC4070oo000oo2;
                c0129OooO00o.OooOo0o = 1;
                Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, c0129OooO00o);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                obj = t;
                interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
                obj2 = objOoooo00;
                if (((Boolean) obj2).booleanValue()) {
                    c0129OooO00o.OooOoO0 = null;
                    c0129OooO00o.OooOoO = null;
                    c0129OooO00o.OooOo0o = 2;
                    if (interfaceC4070oo000oo0.OooO0Oo(obj, c0129OooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO00o(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooO0O0(interfaceC4070oo000oo0, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new C0128OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
            OooO0O0 oooO0O0 = new OooO0O0(interfaceC4070oo000oo0, this.OooOo00);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4066oo000oO.OooO00o(oooO0O0, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0O0 */
    public static final class OooO0O0 implements InterfaceC4066oo000oO<Object> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0O0$OooO00o */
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
                return OooO0O0.this.OooO00o(null, this);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0O0$OooO0O0, reason: collision with other inner class name */
        public static final class C0130OooO0O0<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0O0$OooO0O0$OooO00o */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2", f = "Transform.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
            public static final class OooO00o extends AbstractC3293oO0O0ooO {
                public Object OooOo;
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;
                public Object OooOoO0;

                public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return C0130OooO0O0.this.OooO0Oo(null, this);
                }
            }

            public C0130OooO0O0(InterfaceC4070oo000oo0 interfaceC4070oo000oo0) {
                this.OooOOoo = interfaceC4070oo000oo0;
            }

            @InterfaceC0687Ja
            public final Object OooO00o(Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                C4631ooOoO000.OooO0o0(4);
                new OooO00o(interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(5);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = this.OooOOoo;
                C4897ooooo0.OooOoO0(3, "R");
                if (obj instanceof Object) {
                    C4631ooOoO000.OooO0o0(0);
                    interfaceC4070oo000oo0.OooO0Oo(obj, interfaceC3787oOo00OOO);
                    C4631ooOoO000.OooO0o0(1);
                }
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                OooO00o oooO00o;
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
                Object obj2 = oooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = oooO00o.OooOo0o;
                if (i2 == 0) {
                    C1301an.OooOOO(obj2);
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = this.OooOOoo;
                    C4897ooooo0.OooOoO0(3, "R");
                    if (obj instanceof Object) {
                        oooO00o.OooOo0o = 1;
                        if (interfaceC4070oo000oo0.OooO0Oo(obj, oooO00o) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj2);
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO0O0(InterfaceC4066oo000oO interfaceC4066oo000oO) {
            this.OooOOoo = interfaceC4066oo000oO;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super Object> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            Object objOooO00o = interfaceC4066oo000oO.OooO00o(new C0130OooO0O0(interfaceC4070oo000oo0), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            C0130OooO0O0 c0130OooO0O0 = new C0130OooO0O0(interfaceC4070oo000oo0);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4066oo000oO.OooO00o(c0130OooO0O0, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0OO */
    public static final class OooO0OO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0OO$OooO00o */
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
                return OooO0OO.this.OooO00o(null, this);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0OO$OooO0O0 */
        public static final class OooO0O0<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;
            public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0OO$OooO0O0$OooO00o */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {223, 223}, m = "emit", n = {"value", "$this$filterNot_u24lambda_u2d1"}, s = {"L$0", "L$1"})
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
                    return OooO0O0.this.OooO0Oo(null, this);
                }
            }

            public OooO0O0(InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
                this.OooOOoo = interfaceC4070oo000oo0;
                this.OooOo00 = interfaceC4244oo0OO0oo;
            }

            @InterfaceC0687Ja
            public final Object OooO00o(Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                C4631ooOoO000.OooO0o0(4);
                new OooO00o(interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(5);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = this.OooOOoo;
                if (!((Boolean) this.OooOo00.Ooooo00(obj, interfaceC3787oOo00OOO)).booleanValue()) {
                    C4631ooOoO000.OooO0o0(0);
                    interfaceC4070oo000oo0.OooO0Oo(obj, interfaceC3787oOo00OOO);
                    C4631ooOoO000.OooO0o0(1);
                }
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o;
                Object obj;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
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
                Object obj2 = oooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = oooO00o.OooOo0o;
                if (i2 != 0) {
                    if (i2 == 1) {
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) oooO00o.OooOoO;
                        obj = oooO00o.OooOoO0;
                        C1301an.OooOOO(obj2);
                        interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj2);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj2);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = this.OooOOoo;
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOo00;
                oooO00o.OooOoO0 = t;
                oooO00o.OooOoO = interfaceC4070oo000oo2;
                oooO00o.OooOo0o = 1;
                Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, oooO00o);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                obj = t;
                interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
                obj2 = objOoooo00;
                if (!((Boolean) obj2).booleanValue()) {
                    oooO00o.OooOoO0 = null;
                    oooO00o.OooOoO = null;
                    oooO00o.OooOo0o = 2;
                    if (interfaceC4070oo000oo0.OooO0Oo(obj, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO0OO(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooO0O0(interfaceC4070oo000oo0, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
            OooO0O0 oooO0O0 = new OooO0O0(interfaceC4070oo000oo0, this.OooOo00);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4066oo000oO.OooO00o(oooO0O0, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4132OooO0Oo<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0Oo$OooO00o */
        public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0Oo$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
            public static final class C0131OooO00o extends AbstractC3293oO0O0ooO {
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;

                public C0131OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return OooO00o.this.OooO0Oo(null, this);
                }
            }

            public OooO00o(InterfaceC4070oo000oo0 interfaceC4070oo000oo0) {
                this.OooOOoo = interfaceC4070oo000oo0;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C0131OooO00o c0131OooO00o;
                if (interfaceC3787oOo00OOO instanceof C0131OooO00o) {
                    c0131OooO00o = (C0131OooO00o) interfaceC3787oOo00OOO;
                    int i = c0131OooO00o.OooOo0o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0131OooO00o.OooOo0o = i - Integer.MIN_VALUE;
                    } else {
                        c0131OooO00o = new C0131OooO00o(interfaceC3787oOo00OOO);
                    }
                } else {
                    c0131OooO00o = new C0131OooO00o(interfaceC3787oOo00OOO);
                }
                Object obj = c0131OooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = c0131OooO00o.OooOo0o;
                if (i2 == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = this.OooOOoo;
                    if (t != null) {
                        c0131OooO00o.OooOo0o = 1;
                        if (interfaceC4070oo000oo0.OooO0Oo(t, c0131OooO00o) == objOooOO0o) {
                            return objOooOO0o;
                        }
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

        public C4132OooO0Oo(InterfaceC4066oo000oO interfaceC4066oo000oO) {
            this.OooOOoo = interfaceC4066oo000oO;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooO00o(interfaceC4070oo000oo0), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0o */
    public static final class OooO0o<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0o$OooO00o */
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
                return OooO0o.this.OooO00o(null, this);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0o$OooO0O0 */
        public static final class OooO0O0<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;
            public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0o$OooO0O0$OooO00o */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0}, l = {223, 224}, m = "emit", n = {"$this$mapNotNull_u24lambda_u2d5"}, s = {"L$0"})
            public static final class OooO00o extends AbstractC3293oO0O0ooO {
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;
                public Object OooOoO0;

                public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return OooO0O0.this.OooO0Oo(null, this);
                }
            }

            public OooO0O0(InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
                this.OooOOoo = interfaceC4070oo000oo0;
                this.OooOo00 = interfaceC4244oo0OO0oo;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @InterfaceC0687Ja
            public final Object OooO00o(Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                C4631ooOoO000.OooO0o0(4);
                new OooO00o(interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(5);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = this.OooOOoo;
                Object objOoooo00 = this.OooOo00.Ooooo00(obj, interfaceC3787oOo00OOO);
                if (objOoooo00 != null) {
                    C4631ooOoO000.OooO0o0(0);
                    interfaceC4070oo000oo0.OooO0Oo(objOoooo00, interfaceC3787oOo00OOO);
                    C4631ooOoO000.OooO0o0(1);
                }
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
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
                if (i2 != 0) {
                    if (i2 == 1) {
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) oooO00o.OooOoO0;
                        C1301an.OooOOO(obj);
                        interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = this.OooOOoo;
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOo00;
                oooO00o.OooOoO0 = interfaceC4070oo000oo2;
                oooO00o.OooOo0o = 1;
                Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, oooO00o);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                obj = objOoooo00;
                interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
                if (obj != null) {
                    oooO00o.OooOoO0 = null;
                    oooO00o.OooOo0o = 2;
                    if (interfaceC4070oo000oo0.OooO0Oo(obj, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO0o(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooO0O0(interfaceC4070oo000oo0, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
            OooO0O0 oooO0O0 = new OooO0O0(interfaceC4070oo000oo0, this.OooOo00);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4066oo000oO.OooO00o(oooO0O0, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0o0, reason: case insensitive filesystem */
    public static final class C4133OooO0o0<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0o0$OooO00o */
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
                return C4133OooO0o0.this.OooO00o(null, this);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0o0$OooO0O0 */
        public static final class OooO0O0<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;
            public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0o0$OooO0O0$OooO00o */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {}, l = {223, 223}, m = "emit", n = {}, s = {})
            public static final class OooO00o extends AbstractC3293oO0O0ooO {
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;
                public Object OooOoO0;

                public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return OooO0O0.this.OooO0Oo(null, this);
                }
            }

            public OooO0O0(InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
                this.OooOOoo = interfaceC4070oo000oo0;
                this.OooOo00 = interfaceC4244oo0OO0oo;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @InterfaceC0687Ja
            public final Object OooO00o(Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                C4631ooOoO000.OooO0o0(4);
                new OooO00o(interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(5);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = this.OooOOoo;
                Object objOoooo00 = this.OooOo00.Ooooo00(obj, interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(0);
                interfaceC4070oo000oo0.OooO0Oo(objOoooo00, interfaceC3787oOo00OOO);
                C4631ooOoO000.OooO0o0(1);
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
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
                if (i2 != 0) {
                    if (i2 == 1) {
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) oooO00o.OooOoO0;
                        C1301an.OooOOO(obj);
                        interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = this.OooOOoo;
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOo00;
                oooO00o.OooOoO0 = interfaceC4070oo000oo2;
                oooO00o.OooOo0o = 1;
                Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, oooO00o);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                obj = objOoooo00;
                interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
                oooO00o.OooOoO0 = null;
                oooO00o.OooOo0o = 2;
                if (interfaceC4070oo000oo0.OooO0Oo(obj, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
                return C1736hE.OooO00o;
            }
        }

        public C4133OooO0o0(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooO0O0(interfaceC4070oo000oo0, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
            OooO0O0 oooO0O0 = new OooO0O0(interfaceC4070oo000oo0, this.OooOo00);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4066oo000oO.OooO00o(oooO0O0, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0oO, reason: case insensitive filesystem */
    public static final class C4134OooO0oO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0oO$OooO00o */
        public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC4070oo000oo0 OooOOoo;
            public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0oO$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {223, 224}, m = "emit", n = {"value", "$this$onEach_u24lambda_u2d7"}, s = {"L$0", "L$1"})
            public static final class C0132OooO00o extends AbstractC3293oO0O0ooO {
                public /* synthetic */ Object OooOo0O;
                public int OooOo0o;
                public Object OooOoO;
                public Object OooOoO0;

                public C0132OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo0o |= Integer.MIN_VALUE;
                    return OooO00o.this.OooO0Oo(null, this);
                }
            }

            public OooO00o(InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
                this.OooOOoo = interfaceC4070oo000oo0;
                this.OooOo00 = interfaceC4244oo0OO0oo;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C0132OooO00o c0132OooO00o;
                Object obj;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
                if (interfaceC3787oOo00OOO instanceof C0132OooO00o) {
                    c0132OooO00o = (C0132OooO00o) interfaceC3787oOo00OOO;
                    int i = c0132OooO00o.OooOo0o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0132OooO00o.OooOo0o = i - Integer.MIN_VALUE;
                    } else {
                        c0132OooO00o = new C0132OooO00o(interfaceC3787oOo00OOO);
                    }
                } else {
                    c0132OooO00o = new C0132OooO00o(interfaceC3787oOo00OOO);
                }
                Object obj2 = c0132OooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = c0132OooO00o.OooOo0o;
                if (i2 != 0) {
                    if (i2 == 1) {
                        InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) c0132OooO00o.OooOoO;
                        obj = c0132OooO00o.OooOoO0;
                        C1301an.OooOOO(obj2);
                        interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj2);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj2);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = this.OooOOoo;
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOo00;
                c0132OooO00o.OooOoO0 = t;
                c0132OooO00o.OooOoO = interfaceC4070oo000oo2;
                c0132OooO00o.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, c0132OooO00o);
                C4631ooOoO000.OooO0o0(7);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                obj = t;
                interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
                c0132OooO00o.OooOoO0 = null;
                c0132OooO00o.OooOoO = null;
                c0132OooO00o.OooOo0o = 2;
                if (interfaceC4070oo000oo0.OooO0Oo(obj, c0132OooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
                return C1736hE.OooO00o;
            }
        }

        public C4134OooO0oO(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooO00o(interfaceC4070oo000oo0, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0oo, reason: case insensitive filesystem */
    public static final class C4135OooO0oo<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ Object OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo0;
        public final /* synthetic */ InterfaceC4066oo000oO OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooO0oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", f = "Transform.kt", i = {0, 0, 0}, l = {114, 115}, m = "collect", n = {"this", "$this$runningFold_u24lambda_u2d8", "accumulator"}, s = {"L$0", "L$1", "L$2"})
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
                return C4135OooO0oo.this.OooO00o(null, this);
            }
        }

        public C4135OooO0oo(Object obj, InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
            this.OooOOoo = obj;
            this.OooOo00 = interfaceC4066oo000oO;
            this.OooOo0 = interfaceC4245oo0OOO00;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            C4135OooO0oo<R> c4135OooO0oo;
            InterfaceC4070oo000oo0 interfaceC4070oo000oo1;
            C1702gl.C1706OooO0oo c1706OooO0oo;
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
            if (i2 != 0) {
                if (i2 == 1) {
                    c1706OooO0oo = (C1702gl.C1706OooO0oo) oooO00o.OooOoOO;
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) oooO00o.OooOoO;
                    c4135OooO0oo = (C4135OooO0oo) oooO00o.OooOoO0;
                    C1301an.OooOOO(obj);
                    interfaceC4070oo000oo1 = interfaceC4070oo000oo2;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            ?? r2 = this.OooOOoo;
            c1706OooO0oo2.OooOOoo = r2;
            oooO00o.OooOoO0 = this;
            oooO00o.OooOoO = interfaceC4070oo000oo0;
            oooO00o.OooOoOO = c1706OooO0oo2;
            oooO00o.OooOo0o = 1;
            if (interfaceC4070oo000oo0.OooO0Oo(r2, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            c4135OooO0oo = this;
            interfaceC4070oo000oo1 = interfaceC4070oo000oo0;
            c1706OooO0oo = c1706OooO0oo2;
            InterfaceC4066oo000oO interfaceC4066oo000oO = c4135OooO0oo.OooOo00;
            OooO oooO = new OooO(c1706OooO0oo, c4135OooO0oo.OooOo0, interfaceC4070oo000oo1);
            oooO00o.OooOoO0 = null;
            oooO00o.OooOoO = null;
            oooO00o.OooOoOO = null;
            oooO00o.OooOo0o = 2;
            if (interfaceC4066oo000oO.OooO00o(oooO, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooOO0 */
    public static final class OooOO0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo00;

        public OooOO0(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C1702gl.C1706OooO0oo c1706OooO0oo = new C1702gl.C1706OooO0oo();
            c1706OooO0oo.OooOOoo = (T) C0650Ia.OooO00o;
            Object objOooO00o = this.OooOOoo.OooO00o(new OooOO0O(c1706OooO0oo, this.OooOo00, interfaceC4070oo000oo0), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooOO0O */
    public static final class OooOO0O<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOOoo;
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOo0;
        public final /* synthetic */ InterfaceC4245oo0OOO00<T, T, InterfaceC3787oOo00OOO<? super T>, Object> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooOO0O$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1", f = "Transform.kt", i = {0}, l = {125, 127}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo;
            public Object OooOo0O;
            public Object OooOo0o;
            public int OooOoO;
            public final /* synthetic */ OooOO0O<T> OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooOO0O<? super T> oooOO0O, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOoO0 = oooOO0O;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo = obj;
                this.OooOoO |= Integer.MIN_VALUE;
                return this.OooOoO0.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooOO0O(C1702gl.C1706OooO0oo<Object> c1706OooO0oo, InterfaceC4245oo0OOO00<? super T, ? super T, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0) {
            this.OooOOoo = c1706OooO0oo;
            this.OooOo00 = interfaceC4245oo0OOO00;
            this.OooOo0 = interfaceC4070oo000oo0;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0078 A[RETURN] */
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
            C1702gl.C1706OooO0oo<Object> c1706OooO0oo;
            OooOO0O<T> oooOO0O;
            C1702gl.C1706OooO0oo<Object> c1706OooO0oo2;
            InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0;
            T t2;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOoO;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOoO = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOoO;
            if (i2 != 0) {
                if (i2 == 1) {
                    c1706OooO0oo2 = (C1702gl.C1706OooO0oo) oooO00o.OooOo0o;
                    oooOO0O = (OooOO0O) oooO00o.OooOo0O;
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
            c1706OooO0oo = this.OooOOoo;
            Object obj2 = c1706OooO0oo.OooOOoo;
            if (obj2 == C0650Ia.OooO00o) {
                oooOO0O = this;
            } else {
                InterfaceC4245oo0OOO00<T, T, InterfaceC3787oOo00OOO<? super T>, Object> interfaceC4245oo0OOO00 = this.OooOo00;
                oooO00o.OooOo0O = this;
                oooO00o.OooOo0o = c1706OooO0oo;
                oooO00o.OooOoO = 1;
                Object objOooOo0o = interfaceC4245oo0OOO00.OooOo0o((T) obj2, t, oooO00o);
                if (objOooOo0o == objOooOO0o) {
                    return objOooOO0o;
                }
                oooOO0O = this;
                obj = objOooOo0o;
                c1706OooO0oo2 = c1706OooO0oo;
            }
            c1706OooO0oo.OooOOoo = t;
            interfaceC4070oo000oo0 = oooOO0O.OooOo0;
            t2 = oooOO0O.OooOOoo.OooOOoo;
            oooO00o.OooOo0O = null;
            oooO00o.OooOo0o = null;
            oooO00o.OooOoO = 2;
            if (interfaceC4070oo000oo0.OooO0Oo(t2, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
            Object obj3 = obj;
            c1706OooO0oo = c1706OooO0oo2;
            t = (T) obj3;
            c1706OooO0oo.OooOOoo = t;
            interfaceC4070oo000oo0 = oooOO0O.OooOo0;
            t2 = oooOO0O.OooOOoo.OooOOoo;
            oooO00o.OooOo0O = null;
            oooO00o.OooOo0o = null;
            oooO00o.OooOoO = 2;
            if (interfaceC4070oo000oo0.OooO0Oo(t2, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooOO0o, reason: case insensitive filesystem */
    public static final class C4136OooOO0o<T> implements InterfaceC4066oo000oO<C4615ooOo0Oo<? extends T>> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;

        public C4136OooOO0o(InterfaceC4066oo000oO interfaceC4066oo000oO) {
            this.OooOOoo = interfaceC4066oo000oO;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super C4615ooOo0Oo<? extends T>> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooOOO0(interfaceC4070oo000oo0, new C1702gl.OooO0o()), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooOOO0 */
    public static final class OooOOO0<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ InterfaceC4070oo000oo0<C4615ooOo0Oo<? extends T>> OooOOoo;
        public final /* synthetic */ C1702gl.OooO0o OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0o$OooOOO0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", i = {}, l = {65}, m = "emit", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;
            public final /* synthetic */ OooOOO0<T> OooOo0o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooOOO0<? super T> oooOOO0, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo0o = oooOOO0;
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
        public OooOOO0(InterfaceC4070oo000oo0<? super C4615ooOo0Oo<? extends T>> interfaceC4070oo000oo0, C1702gl.OooO0o oooO0o) {
            this.OooOOoo = interfaceC4070oo000oo0;
            this.OooOo00 = oooO0o;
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
                InterfaceC4070oo000oo0<C4615ooOo0Oo<? extends T>> interfaceC4070oo000oo0 = this.OooOOoo;
                C1702gl.OooO0o oooO0o = this.OooOo00;
                int i3 = oooO0o.OooOOoo;
                oooO0o.OooOOoo = i3 + 1;
                if (i3 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                C4615ooOo0Oo<? extends T> c4615ooOo0Oo = new C4615ooOo0Oo<>(i3, t);
                oooO00o.OooOo = 1;
                if (interfaceC4070oo000oo0.OooO0Oo(c4615ooOo0Oo, oooO00o) == objOooOO0o) {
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

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T, ? super T, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4245oo0OOO00) {
        return new OooOO0(interfaceC4066oo000oO, interfaceC4245oo0OOO00);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new OooO00o(interfaceC4066oo000oO, interfaceC4244oo0OO0oo);
    }

    public static final /* synthetic */ <R> InterfaceC4066oo000oO<R> OooO0O0(InterfaceC4066oo000oO<?> interfaceC4066oo000oO) {
        C4897ooooo0.OooOo0o();
        return new OooO0O0(interfaceC4066oo000oO);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new OooO0OO(interfaceC4066oo000oO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        return new C4132OooO0Oo(interfaceC4066oo000oO);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new OooO0o(interfaceC4066oo000oO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new C4133OooO0o0(interfaceC4066oo000oO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new C4134OooO0oO(interfaceC4066oo000oO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, R r, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super R, ? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        return new C4135OooO0oo(r, interfaceC4066oo000oO, interfaceC4245oo0OOO00);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, R r, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super R, ? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        return C4081oo00O00o.o000OO0O(interfaceC4066oo000oO, r, interfaceC4245oo0OOO00);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<C4615ooOo0Oo<T>> OooOO0O(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        return new C4136OooOO0o(interfaceC4066oo000oO);
    }
}
