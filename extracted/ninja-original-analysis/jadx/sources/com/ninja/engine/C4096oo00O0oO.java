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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooO<? super T> oooO, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo0o = oooO;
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
        public OooO(C1702gl.OooO0o oooO0o, int i, InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0) {
            this.OooOOoo = oooO0o;
            this.OooOo00 = i;
            this.OooOo0 = interfaceC4070oo000oo0;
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
            if (i2 != 0) {
                if (i2 == 1) {
                    C1301an.OooOOO(obj);
                    return C1736hE.OooO00o;
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            C1702gl.OooO0o oooO0o = this.OooOOoo;
            int i3 = oooO0o.OooOOoo + 1;
            oooO0o.OooOOoo = i3;
            if (i3 < this.OooOo00) {
                InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0 = this.OooOo0;
                oooO00o.OooOo = 1;
                if (interfaceC4070oo000oo0.OooO0Oo(t, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
                return C1736hE.OooO00o;
            }
            InterfaceC4070oo000oo0<T> interfaceC4070oo000oo1 = this.OooOo0;
            oooO00o.OooOo = 2;
            if (C4096oo00O0oO.OooO0o(interfaceC4070oo000oo1, t, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", i = {0}, l = {136}, m = "collectWhile", n = {"collector"}, s = {"L$0"})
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
            public Object OooOo0O;
            public /* synthetic */ Object OooOo0o;
            public int OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0o = obj;
                this.OooOoO0 |= Integer.MIN_VALUE;
                return OooO0O0.this.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4244oo0OO0oo;
        }

        @InterfaceC0687Ja
        public Object OooO00o(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            if (((Boolean) this.OooOOoo.Ooooo00(t, interfaceC3787oOo00OOO)).booleanValue()) {
                return C1736hE.OooO00o;
            }
            throw new C0873OooOOOo(this);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            OooO0O0<T> oooO0O0;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOoO0;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOoO0 = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object objOoooo00 = oooO00o.OooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOoO0;
            if (i2 == 0) {
                C1301an.OooOOO(objOoooo00);
                InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super Boolean>, Object> interfaceC4244oo0OO0oo = this.OooOOoo;
                oooO00o.OooOo0O = this;
                oooO00o.OooOoO0 = 1;
                objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, oooO00o);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                oooO0O0 = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oooO0O0 = (OooO0O0) oooO00o.OooOo0O;
                C1301an.OooOOO(objOoooo00);
            }
            if (((Boolean) objOoooo00).booleanValue()) {
                return C1736hE.OooO00o;
            }
            throw new C0873OooOOOo(oooO0O0);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0OO */
    public static final class OooO0OO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ int OooOo00;

        public OooO0OO(InterfaceC4066oo000oO interfaceC4066oo000oO, int i) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = i;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new C4097OooO0Oo(new C1702gl.OooO0o(), this.OooOo00, interfaceC4070oo000oo0), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4097OooO0Oo<? super T> c4097OooO0Oo, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo0o = c4097OooO0Oo;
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
        public C4097OooO0Oo(C1702gl.OooO0o oooO0o, int i, InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0) {
            this.OooOOoo = oooO0o;
            this.OooOo00 = i;
            this.OooOo0 = interfaceC4070oo000oo0;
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
                C1702gl.OooO0o oooO0o = this.OooOOoo;
                int i3 = oooO0o.OooOOoo;
                if (i3 < this.OooOo00) {
                    oooO0o.OooOOoo = i3 + 1;
                    return C1736hE.OooO00o;
                }
                InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0 = this.OooOo0;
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooO0o<? super T> oooO0o, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOoO0 = oooO0o;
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
        public OooO0o(C1702gl.OooO00o oooO00o, InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
            this.OooOOoo = oooO00o;
            this.OooOo00 = interfaceC4070oo000oo0;
            this.OooOo0 = interfaceC4244oo0OO0oo;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:33:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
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
            OooO0o<T> oooO0o;
            InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0;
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
            Object objOoooo00 = oooO00o.OooOo;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOoO;
            if (i2 == 0) {
                C1301an.OooOOO(objOoooo00);
                if (this.OooOOoo.OooOOoo) {
                    InterfaceC4070oo000oo0<T> interfaceC4070oo000oo1 = this.OooOo00;
                    oooO00o.OooOoO = 1;
                    if (interfaceC4070oo000oo1.OooO0Oo(t, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    return C1736hE.OooO00o;
                }
                InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super Boolean>, Object> interfaceC4244oo0OO0oo = this.OooOo0;
                oooO00o.OooOo0O = this;
                oooO00o.OooOo0o = t;
                oooO00o.OooOoO = 2;
                objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, oooO00o);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                oooO0o = this;
                if (!((Boolean) objOoooo00).booleanValue()) {
                    return C1736hE.OooO00o;
                }
                oooO0o.OooOOoo.OooOOoo = true;
                interfaceC4070oo000oo0 = oooO0o.OooOo00;
                oooO00o.OooOo0O = null;
                oooO00o.OooOo0o = null;
                oooO00o.OooOoO = 3;
                if (interfaceC4070oo000oo0.OooO0Oo(t, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 == 1) {
                    C1301an.OooOOO(objOoooo00);
                    return C1736hE.OooO00o;
                }
                if (i2 == 2) {
                    t = (T) oooO00o.OooOo0o;
                    oooO0o = (OooO0o) oooO00o.OooOo0O;
                    C1301an.OooOOO(objOoooo00);
                    if (!((Boolean) objOoooo00).booleanValue()) {
                        return C1736hE.OooO00o;
                    }
                    oooO0o.OooOOoo.OooOOoo = true;
                    interfaceC4070oo000oo0 = oooO0o.OooOo00;
                    oooO00o.OooOo0O = null;
                    oooO00o.OooOo0o = null;
                    oooO00o.OooOoO = 3;
                    if (interfaceC4070oo000oo0.OooO0Oo(t, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(objOoooo00);
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0o0, reason: case insensitive filesystem */
    public static final class C4098OooO0o0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        public C4098OooO0o0(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO00o = this.OooOOoo.OooO00o(new OooO0o(new C1702gl.OooO00o(), interfaceC4070oo000oo0, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0oO$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", i = {0}, l = {73}, m = "emitAbort$FlowKt__LimitKt", n = {"$this$emitAbort"}, s = {"L$0"})
    public static final class C4099OooO0oO<T> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public C4099OooO0oO(InterfaceC3787oOo00OOO<? super C4099OooO0oO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C4096oo00O0oO.OooO0o(null, null, this);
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
                return C4100OooO0oo.this.OooO00o(null, this);
            }
        }

        public C4100OooO0oo(InterfaceC4066oo000oO interfaceC4066oo000oO, int i) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = i;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.ninja.engine.oo000oo0, com.ninja.engine.oo000oo0<? super T>, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v1, types: [com.ninja.engine.oo000oo0] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v9 */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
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
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            try {
                if (i2 == 0) {
                    C1301an.OooOOO(obj);
                    C1702gl.OooO0o oooO0o = new C1702gl.OooO0o();
                    InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
                    OooO oooO = new OooO(oooO0o, this.OooOo00, interfaceC4070oo000oo0);
                    oooO00o.OooOoO0 = interfaceC4070oo000oo0;
                    oooO00o.OooOo0o = 1;
                    Object objOooO00o = interfaceC4066oo000oO.OooO00o(oooO, oooO00o);
                    interfaceC4070oo000oo0 = objOooO00o;
                    if (objOooO00o == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z = (InterfaceC4070oo000oo0<? super T>) ((InterfaceC4070oo000oo0) oooO00o.OooOoO0);
                    C1301an.OooOOO(obj);
                    interfaceC4070oo000oo0 = z;
                }
            } catch (C0873OooOOOo e) {
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
            return C1736hE.OooO00o;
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
                return OooOO0.this.OooO00o(null, this);
            }
        }

        public OooOO0(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            OooOO0O oooOO0O;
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
                InterfaceC4066oo000oO interfaceC4066oo000oO = this.OooOOoo;
                OooOO0O oooOO0O2 = new OooOO0O(this.OooOo00, interfaceC4070oo000oo0);
                try {
                    oooO00o.OooOoO0 = oooOO0O2;
                    oooO00o.OooOo0o = 1;
                    if (interfaceC4066oo000oO.OooO00o(oooOO0O2, oooO00o) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } catch (C0873OooOOOo e) {
                    e = e;
                    oooOO0O = oooOO0O2;
                    C4036oo00.OooO0O0(e, oooOO0O);
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oooOO0O = (OooOO0O) oooO00o.OooOoO0;
                try {
                    C1301an.OooOOO(obj);
                } catch (C0873OooOOOo e2) {
                    e = e2;
                    C4036oo00.OooO0O0(e, oooOO0O);
                }
            }
            return C1736hE.OooO00o;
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

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0o = obj;
                this.OooOo |= Integer.MIN_VALUE;
                return OooOO0O.this.OooO0Oo(null, this);
            }
        }

        public OooOO0O(InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, InterfaceC4070oo000oo0 interfaceC4070oo000oo0) {
            this.OooOOoo = interfaceC4244oo0OO0oo;
            this.OooOo00 = interfaceC4070oo000oo0;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            Object obj;
            Object obj2;
            OooOO0O<T> oooOO0O;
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
            Object obj3 = oooO00o.OooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo;
            boolean z = true;
            if (i2 != 0) {
                if (i2 == 1) {
                    Object obj4 = oooO00o.OooOoO;
                    OooOO0O<T> oooOO0O2 = (OooOO0O) oooO00o.OooOo0O;
                    C1301an.OooOOO(obj3);
                    obj2 = obj4;
                    oooOO0O = oooOO0O2;
                    obj = obj3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    oooOO0O = (OooOO0O) oooO00o.OooOo0O;
                    C1301an.OooOOO(obj3);
                }
                if (z) {
                    return C1736hE.OooO00o;
                }
                throw new C0873OooOOOo(oooOO0O);
            }
            C1301an.OooOOO(obj3);
            InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOOoo;
            oooO00o.OooOo0O = this;
            oooO00o.OooOoO = t;
            oooO00o.OooOo = 1;
            C4631ooOoO000.OooO0o0(6);
            Object objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, oooO00o);
            C4631ooOoO000.OooO0o0(7);
            if (objOoooo00 == objOooOO0o) {
                return objOooOO0o;
            }
            obj = objOoooo00;
            obj2 = t;
            oooOO0O = this;
            if (((Boolean) obj).booleanValue()) {
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = oooOO0O.OooOo00;
                oooO00o.OooOo0O = oooOO0O;
                oooO00o.OooOoO = null;
                oooO00o.OooOo = 2;
                if (interfaceC4070oo000oo0.OooO0Oo(obj2, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                z = false;
            }
            if (z) {
                return C1736hE.OooO00o;
            }
            throw new C0873OooOOOo(oooOO0O);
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

                public C0121OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0o = obj;
                    this.OooOo |= Integer.MIN_VALUE;
                    return OooO00o.this.OooO0Oo(null, this);
                }
            }

            public OooO00o(InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00, InterfaceC4070oo000oo0 interfaceC4070oo000oo0) {
                this.OooOOoo = interfaceC4245oo0OOO00;
                this.OooOo00 = interfaceC4070oo000oo0;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C0121OooO00o c0121OooO00o;
                OooO00o<T> oooO00o;
                if (interfaceC3787oOo00OOO instanceof C0121OooO00o) {
                    c0121OooO00o = (C0121OooO00o) interfaceC3787oOo00OOO;
                    int i = c0121OooO00o.OooOo;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0121OooO00o.OooOo = i - Integer.MIN_VALUE;
                    } else {
                        c0121OooO00o = new C0121OooO00o(interfaceC3787oOo00OOO);
                    }
                } else {
                    c0121OooO00o = new C0121OooO00o(interfaceC3787oOo00OOO);
                }
                Object objOooOo0o = c0121OooO00o.OooOo0o;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i2 = c0121OooO00o.OooOo;
                if (i2 == 0) {
                    C1301an.OooOOO(objOooOo0o);
                    InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00 = this.OooOOoo;
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = this.OooOo00;
                    c0121OooO00o.OooOo0O = this;
                    c0121OooO00o.OooOo = 1;
                    C4631ooOoO000.OooO0o0(6);
                    objOooOo0o = interfaceC4245oo0OOO00.OooOo0o(interfaceC4070oo000oo0, t, c0121OooO00o);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOooOo0o == objOooOO0o) {
                        return objOooOO0o;
                    }
                    oooO00o = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    oooO00o = (OooO00o) c0121OooO00o.OooOo0O;
                    C1301an.OooOOO(objOooOo0o);
                }
                if (((Boolean) objOooOo0o).booleanValue()) {
                    return C1736hE.OooO00o;
                }
                throw new C0873OooOOOo(oooO00o);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4101OooOO0o(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C4101OooOO0o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oO;
            this.OooOoO = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C4101OooOO0o c4101OooOO0o = new C4101OooOO0o(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            c4101OooOO0o.OooOo = obj;
            return c4101OooOO0o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C4101OooOO0o) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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
            /*
                r5 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r5.OooOo0o
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r0 = r5.OooOo
                com.ninja.engine.oo00O0oO$OooOO0o$OooO00o r0 = (com.ninja.engine.C4096oo00O0oO.C4101OooOO0o.OooO00o) r0
                com.ninja.engine.C1301an.OooOOO(r6)     // Catch: com.ninja.engine.C0873OooOOOo -> L13
                goto L3d
            L13:
                r6 = move-exception
                goto L3a
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1d:
                com.ninja.engine.C1301an.OooOOO(r6)
                java.lang.Object r6 = r5.OooOo
                com.ninja.engine.oo000oo0 r6 = (com.ninja.engine.InterfaceC4070oo000oo0) r6
                com.ninja.engine.oo000oO<T> r1 = r5.OooOoO0
                com.ninja.engine.oo0OOO00<com.ninja.engine.oo000oo0<? super R>, T, com.ninja.engine.oOo00OOO<? super java.lang.Boolean>, java.lang.Object> r3 = r5.OooOoO
                com.ninja.engine.oo00O0oO$OooOO0o$OooO00o r4 = new com.ninja.engine.oo00O0oO$OooOO0o$OooO00o
                r4.<init>(r3, r6)
                r5.OooOo = r4     // Catch: com.ninja.engine.C0873OooOOOo -> L38
                r5.OooOo0o = r2     // Catch: com.ninja.engine.C0873OooOOOo -> L38
                java.lang.Object r6 = r1.OooO00o(r4, r5)     // Catch: com.ninja.engine.C0873OooOOOo -> L38
                if (r6 != r0) goto L3d
                return r0
            L38:
                r6 = move-exception
                r0 = r4
            L3a:
                com.ninja.engine.C4036oo00.OooO0O0(r6, r0)
            L3d:
                com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4096oo00O0oO.C4101OooOO0o.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC4066oo000oO<R> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4245oo0OOO00) {
        return C4081oo00O00o.o00000O(new C4101OooOO0o(interfaceC4066oo000oO, interfaceC4245oo0OOO00, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        InterfaceC4070oo000oo0<? super Object> interfaceC4070oo000oo0;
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
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            InterfaceC4070oo000oo0<? super Object> oooO0O0 = new OooO0O0<>(interfaceC4244oo0OO0oo);
            try {
                oooO00o.OooOo0O = oooO0O0;
                oooO00o.OooOo = 1;
                if (interfaceC4066oo000oO.OooO00o(oooO0O0, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            } catch (C0873OooOOOo e) {
                e = e;
                interfaceC4070oo000oo0 = oooO0O0;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4070oo000oo0 = (OooO0O0) oooO00o.OooOo0O;
            try {
                C1301an.OooOOO(obj);
            } catch (C0873OooOOOo e2) {
                e = e2;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        }
        return C1736hE.OooO00o;
    }

    public static final <T> Object OooO0OO(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO0O0 oooO0O0 = new OooO0O0(interfaceC4244oo0OO0oo);
        try {
            C4631ooOoO000.OooO0o0(0);
            interfaceC4066oo000oO.OooO00o(oooO0O0, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
        } catch (C0873OooOOOo e) {
            C4036oo00.OooO0O0(e, oooO0O0);
        }
        return C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, int i) {
        if (i >= 0) {
            return new OooO0OO(interfaceC4066oo000oO, i);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i).toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object OooO0o(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, T t, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C4099OooO0oO c4099OooO0oO;
        if (interfaceC3787oOo00OOO instanceof C4099OooO0oO) {
            c4099OooO0oO = (C4099OooO0oO) interfaceC3787oOo00OOO;
            int i = c4099OooO0oO.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4099OooO0oO.OooOo = i - Integer.MIN_VALUE;
            } else {
                c4099OooO0oO = new C4099OooO0oO(interfaceC3787oOo00OOO);
            }
        } else {
            c4099OooO0oO = new C4099OooO0oO(interfaceC3787oOo00OOO);
        }
        Object obj = c4099OooO0oO.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c4099OooO0oO.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            c4099OooO0oO.OooOo0O = interfaceC4070oo000oo0;
            c4099OooO0oO.OooOo = 1;
            if (interfaceC4070oo000oo0.OooO0Oo(t, c4099OooO0oO) == objOooOO0o) {
                return objOooOO0o;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) c4099OooO0oO.OooOo0O;
            C1301an.OooOOO(obj);
        }
        throw new C0873OooOOOo(interfaceC4070oo000oo0);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new C4098OooO0o0(interfaceC4066oo000oO, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, int i) {
        if (i > 0) {
            return new C4100OooO0oo(interfaceC4066oo000oO, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " should be positive").toString());
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new OooOO0(interfaceC4066oo000oO, interfaceC4244oo0OO0oo);
    }
}
