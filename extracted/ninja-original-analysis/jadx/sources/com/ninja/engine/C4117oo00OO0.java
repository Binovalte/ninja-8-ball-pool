package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.oo00OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4117oo00OO0 {

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {44}, m = "fold", n = {"accumulator"}, s = {"L$0"})
    public static final class OooO<T, R> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooO(InterfaceC3787oOo00OOO<? super OooO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C4117oo00OO0.OooO0o0(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4070oo000oo0<T> {
        public final /* synthetic */ C1702gl.C1706OooO0oo OooOOoo;

        public OooO00o(C1702gl.C1706OooO0oo c1706OooO0oo) {
            this.OooOOoo = c1706OooO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            this.OooOOoo.OooOOoo = t;
            throw new C0873OooOOOo(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0O0 */
    public static final class OooO0O0<T> implements InterfaceC4070oo000oo0<T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOOoo;
        public final /* synthetic */ C1702gl.C1706OooO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0O0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", i = {0, 0}, l = {142}, m = "emit", n = {"this", "it"}, s = {"L$0", "L$1"})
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
                return OooO0O0.this.OooO0Oo(null, this);
            }
        }

        public OooO0O0(InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, C1702gl.C1706OooO0oo c1706OooO0oo) {
            this.OooOOoo = interfaceC4244oo0OO0oo;
            this.OooOo00 = c1706OooO0oo;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            OooO0O0<T> oooO0O0;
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
            Object objOoooo00 = oooO00o.OooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo;
            if (i2 == 0) {
                C1301an.OooOOO(objOoooo00);
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOOoo;
                oooO00o.OooOo0O = this;
                oooO00o.OooOoO = t;
                oooO00o.OooOo = 1;
                C4631ooOoO000.OooO0o0(6);
                objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, oooO00o);
                C4631ooOoO000.OooO0o0(7);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                oooO0O0 = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t = (T) oooO00o.OooOoO;
                oooO0O0 = (OooO0O0) oooO00o.OooOo0O;
                C1301an.OooOOO(objOoooo00);
            }
            if (!((Boolean) objOoooo00).booleanValue()) {
                return C1736hE.OooO00o;
            }
            oooO0O0.OooOo00.OooOOoo = t;
            throw new C0873OooOOOo(oooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {183}, m = "first", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    public static final class OooO0OO<T> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public OooO0OO(InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C4081oo00O00o.o00oO0O(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0, 0}, l = {183}, m = "first", n = {"predicate", "result", "collector$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class C4118OooO0Oo<T> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public C4118OooO0Oo(InterfaceC3787oOo00OOO<? super C4118OooO0Oo> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C4081oo00O00o.o0ooOO0(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0o */
    public static final class OooO0o<T> implements InterfaceC4070oo000oo0<T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOOoo;
        public final /* synthetic */ C1702gl.C1706OooO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0o$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2", f = "Reduce.kt", i = {0, 0}, l = {142}, m = "emit", n = {"this", "it"}, s = {"L$0", "L$1"})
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
                return OooO0o.this.OooO0Oo(null, this);
            }
        }

        public OooO0o(InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, C1702gl.C1706OooO0oo c1706OooO0oo) {
            this.OooOOoo = interfaceC4244oo0OO0oo;
            this.OooOo00 = c1706OooO0oo;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            OooO0o<T> oooO0o;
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
            Object objOoooo00 = oooO00o.OooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo;
            if (i2 == 0) {
                C1301an.OooOOO(objOoooo00);
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOOoo;
                oooO00o.OooOo0O = this;
                oooO00o.OooOoO = t;
                oooO00o.OooOo = 1;
                C4631ooOoO000.OooO0o0(6);
                objOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(t, oooO00o);
                C4631ooOoO000.OooO0o0(7);
                if (objOoooo00 == objOooOO0o) {
                    return objOooOO0o;
                }
                oooO0o = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t = (T) oooO00o.OooOoO;
                oooO0o = (OooO0o) oooO00o.OooOo0O;
                C1301an.OooOOO(objOoooo00);
            }
            if (!((Boolean) objOoooo00).booleanValue()) {
                return C1736hE.OooO00o;
            }
            oooO0o.OooOo00.OooOOoo = t;
            throw new C0873OooOOOo(oooO0o);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0o0, reason: case insensitive filesystem */
    public static final class C4119OooO0o0<T> implements InterfaceC4070oo000oo0<T> {
        public final /* synthetic */ C1702gl.C1706OooO0oo OooOOoo;

        public C4119OooO0o0(C1702gl.C1706OooO0oo c1706OooO0oo) {
            this.OooOOoo = c1706OooO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            this.OooOOoo.OooOOoo = t;
            throw new C0873OooOOOo(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {183}, m = "firstOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    public static final class C4120OooO0oO<T> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public C4120OooO0oO(InterfaceC3787oOo00OOO<? super C4120OooO0oO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C4081oo00O00o.o0ooOOo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {183}, m = "firstOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    public static final class C4121OooO0oo<T> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public C4121OooO0oo(InterfaceC3787oOo00OOO<? super C4121OooO0oo> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C4081oo00O00o.o0ooOoO(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOO0 */
    public static final class OooOO0<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.C1706OooO0oo<R> OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00<R, T, InterfaceC3787oOo00OOO<? super R>, Object> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOO0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$fold$2", f = "Reduce.kt", i = {}, l = {45}, m = "emit", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooOO0<T> OooOo;
            public Object OooOo0O;
            public /* synthetic */ Object OooOo0o;
            public int OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooOO0<? super T> oooOO0, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo = oooOO0;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0o = obj;
                this.OooOoO0 |= Integer.MIN_VALUE;
                return this.OooOo.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooOO0(C1702gl.C1706OooO0oo<R> c1706OooO0oo, InterfaceC4245oo0OOO00<? super R, ? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
            this.OooOOoo = c1706OooO0oo;
            this.OooOo00 = interfaceC4245oo0OOO00;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @InterfaceC0687Ja
        public final Object OooO00o(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(this, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            C1702gl.C1706OooO0oo<R> c1706OooO0oo = this.OooOOoo;
            c1706OooO0oo.OooOOoo = (T) this.OooOo00.OooOo0o((R) c1706OooO0oo.OooOOoo, t, (InterfaceC3787oOo00OOO<? super R>) interfaceC3787oOo00OOO);
            return C1736hE.OooO00o;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            C1702gl.C1706OooO0oo c1706OooO0oo;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOoO0;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOoO0 = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOoO0;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                C1702gl.C1706OooO0oo c1706OooO0oo2 = this.OooOOoo;
                InterfaceC4245oo0OOO00<R, T, InterfaceC3787oOo00OOO<? super R>, Object> interfaceC4245oo0OOO00 = this.OooOo00;
                T t2 = c1706OooO0oo2.OooOOoo;
                oooO00o.OooOo0O = c1706OooO0oo2;
                oooO00o.OooOoO0 = 1;
                Object objOooOo0o = interfaceC4245oo0OOO00.OooOo0o((R) t2, t, oooO00o);
                if (objOooOo0o == objOooOO0o) {
                    return objOooOO0o;
                }
                obj = (T) objOooOo0o;
                c1706OooO0oo = c1706OooO0oo2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1706OooO0oo = (C1702gl.C1706OooO0oo) oooO00o.OooOo0O;
                C1301an.OooOOO(obj);
            }
            c1706OooO0oo.OooOOoo = (T) obj;
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOO0O */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {155}, m = "last", n = {"result"}, s = {"L$0"})
    public static final class OooOO0O<T> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooOO0O(InterfaceC3787oOo00OOO<? super OooOO0O> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C4081oo00O00o.o0000oO(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOO0o, reason: case insensitive filesystem */
    public static final class C4122OooOO0o<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOOoo;

        public C4122OooOO0o(C1702gl.C1706OooO0oo<Object> c1706OooO0oo) {
            this.OooOOoo = c1706OooO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            this.OooOOoo.OooOOoo = t;
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOOO */
    public static final class OooOOO<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.C1706OooO0oo<T> OooOOoo;

        public OooOOO(C1702gl.C1706OooO0oo<T> c1706OooO0oo) {
            this.OooOOoo = c1706OooO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            this.OooOOoo.OooOOoo = t;
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOOO0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {167}, m = "lastOrNull", n = {"result"}, s = {"L$0"})
    public static final class OooOOO0<T> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooOOO0(InterfaceC3787oOo00OOO<? super OooOOO0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C4081oo00O00o.o0000O0(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOOOO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {22}, m = "reduce", n = {"accumulator"}, s = {"L$0"})
    public static final class OooOOOO<S, T extends S> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooOOOO(InterfaceC3787oOo00OOO<? super OooOOOO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C4081oo00O00o.o000O0O(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOOOo, reason: case insensitive filesystem */
    public static final class C4123OooOOOo<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00<S, T, InterfaceC3787oOo00OOO<? super S>, Object> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOOOo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$reduce$2", f = "Reduce.kt", i = {}, l = {25}, m = "emit", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4123OooOOOo<T> OooOo;
            public Object OooOo0O;
            public /* synthetic */ Object OooOo0o;
            public int OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(C4123OooOOOo<? super T> c4123OooOOOo, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo = c4123OooOOOo;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0o = obj;
                this.OooOoO0 |= Integer.MIN_VALUE;
                return this.OooOo.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C4123OooOOOo(C1702gl.C1706OooO0oo<Object> c1706OooO0oo, InterfaceC4245oo0OOO00<? super S, ? super T, ? super InterfaceC3787oOo00OOO<? super S>, ? extends Object> interfaceC4245oo0OOO00) {
            this.OooOOoo = c1706OooO0oo;
            this.OooOo00 = interfaceC4245oo0OOO00;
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
            C1702gl.C1706OooO0oo<Object> c1706OooO0oo;
            C1702gl.C1706OooO0oo<Object> c1706OooO0oo2;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOoO0;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOoO0 = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOoO0;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                c1706OooO0oo = this.OooOOoo;
                Object obj2 = c1706OooO0oo.OooOOoo;
                if (obj2 != C0650Ia.OooO00o) {
                    InterfaceC4245oo0OOO00<S, T, InterfaceC3787oOo00OOO<? super S>, Object> interfaceC4245oo0OOO00 = this.OooOo00;
                    oooO00o.OooOo0O = c1706OooO0oo;
                    oooO00o.OooOoO0 = 1;
                    Object objOooOo0o = interfaceC4245oo0OOO00.OooOo0o((S) obj2, t, oooO00o);
                    if (objOooOo0o == objOooOO0o) {
                        return objOooOO0o;
                    }
                    obj = objOooOo0o;
                    c1706OooO0oo2 = c1706OooO0oo;
                }
                c1706OooO0oo.OooOOoo = t;
                return C1736hE.OooO00o;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1706OooO0oo2 = (C1702gl.C1706OooO0oo) oooO00o.OooOo0O;
            C1301an.OooOOO(obj);
            Object obj3 = obj;
            c1706OooO0oo = c1706OooO0oo2;
            t = (T) obj3;
            c1706OooO0oo.OooOOoo = t;
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOOo, reason: case insensitive filesystem */
    public static final class C4124OooOOo<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ C1702gl.C1706OooO0oo<Object> OooOOoo;

        public C4124OooOOo(C1702gl.C1706OooO0oo<Object> c1706OooO0oo) {
            this.OooOOoo = c1706OooO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C1702gl.C1706OooO0oo<Object> c1706OooO0oo = this.OooOOoo;
            if (c1706OooO0oo.OooOOoo != C0650Ia.OooO00o) {
                throw new IllegalArgumentException("Flow has more than one element".toString());
            }
            c1706OooO0oo.OooOOoo = t;
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOOo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {androidx.constraintlayout.widget.OooO0o.o0000OoO}, m = "single", n = {"result"}, s = {"L$0"})
    public static final class C4125OooOOo0<T> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public C4125OooOOo0(InterfaceC3787oOo00OOO<? super C4125OooOOo0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C4081oo00O00o.o000OOO(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOOoo, reason: case insensitive filesystem */
    public static final class C4126OooOOoo<T> implements InterfaceC4070oo000oo0<T> {
        public final /* synthetic */ C1702gl.C1706OooO0oo OooOOoo;

        public C4126OooOOoo(C1702gl.C1706OooO0oo c1706OooO0oo) {
            this.OooOOoo = c1706OooO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C1702gl.C1706OooO0oo c1706OooO0oo = this.OooOOoo;
            T t2 = c1706OooO0oo.OooOOoo;
            T t3 = (T) C0650Ia.OooO00o;
            if (t2 == t3) {
                c1706OooO0oo.OooOOoo = t;
                return C1736hE.OooO00o;
            }
            c1706OooO0oo.OooOOoo = t3;
            throw new C0873OooOOOo(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO0$OooOo00 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {183}, m = "singleOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    public static final class OooOo00<T> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public OooOo00(InterfaceC3787oOo00OOO<? super OooOo00> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C4081oo00O00o.o000OOo0(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.ninja.engine.dx] */
    @InterfaceC0687Ja
    public static final <S, T extends S> Object OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super S, ? super T, ? super InterfaceC3787oOo00OOO<? super S>, ? extends Object> interfaceC4245oo0OOO00, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super S> interfaceC3787oOo00OOO) {
        OooOOOO oooOOOO;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        if (interfaceC3787oOo00OOO instanceof OooOOOO) {
            oooOOOO = (OooOOOO) interfaceC3787oOo00OOO;
            int i = oooOOOO.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooOOOO.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooOOOO = new OooOOOO(interfaceC3787oOo00OOO);
            }
        } else {
            oooOOOO = new OooOOOO(interfaceC3787oOo00OOO);
        }
        Object obj = oooOOOO.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooOOOO.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            c1706OooO0oo2.OooOOoo = C0650Ia.OooO00o;
            InterfaceC4070oo000oo0<? super Object> c4123OooOOOo = new C4123OooOOOo<>(c1706OooO0oo2, interfaceC4245oo0OOO00);
            oooOOOO.OooOo0O = c1706OooO0oo2;
            oooOOOO.OooOo = 1;
            if (interfaceC4066oo000oO.OooO00o(c4123OooOOOo, oooOOOO) == objOooOO0o) {
                return objOooOO0o;
            }
            c1706OooO0oo = c1706OooO0oo2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1706OooO0oo = (C1702gl.C1706OooO0oo) oooOOOO.OooOo0O;
            C1301an.OooOOO(obj);
        }
        T t = c1706OooO0oo.OooOOoo;
        if (t != C0650Ia.OooO00o) {
            return t;
        }
        throw new NoSuchElementException("Empty flow can't be reduced");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        OooO0OO oooO0OO;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        C0873OooOOOo e;
        InterfaceC4070oo000oo0<? super Object> interfaceC4070oo000oo0;
        if (interfaceC3787oOo00OOO instanceof OooO0OO) {
            oooO0OO = (OooO0OO) interfaceC3787oOo00OOO;
            int i = oooO0OO.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO0OO.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                oooO0OO = new OooO0OO(interfaceC3787oOo00OOO);
            }
        } else {
            oooO0OO = new OooO0OO(interfaceC3787oOo00OOO);
        }
        Object obj = oooO0OO.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO0OO.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            c1706OooO0oo2.OooOOoo = (T) C0650Ia.OooO00o;
            InterfaceC4070oo000oo0<? super Object> oooO00o = new OooO00o<>(c1706OooO0oo2);
            try {
                oooO0OO.OooOo0O = c1706OooO0oo2;
                oooO0OO.OooOo0o = oooO00o;
                oooO0OO.OooOoO0 = 1;
                if (interfaceC4066oo000oO.OooO00o(oooO00o, oooO0OO) == objOooOO0o) {
                    return objOooOO0o;
                }
                c1706OooO0oo = c1706OooO0oo2;
            } catch (C0873OooOOOo e2) {
                c1706OooO0oo = c1706OooO0oo2;
                e = e2;
                interfaceC4070oo000oo0 = oooO00o;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4070oo000oo0 = (OooO00o) oooO0OO.OooOo0o;
            c1706OooO0oo = (C1702gl.C1706OooO0oo) oooO0OO.OooOo0O;
            try {
                C1301an.OooOOO(obj);
            } catch (C0873OooOOOo e3) {
                e = e3;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        }
        T t = c1706OooO0oo.OooOOoo;
        if (t != C0650Ia.OooO00o) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        C4118OooO0Oo c4118OooO0Oo;
        InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo2;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        C0873OooOOOo e;
        InterfaceC4070oo000oo0<? super Object> interfaceC4070oo000oo0;
        if (interfaceC3787oOo00OOO instanceof C4118OooO0Oo) {
            c4118OooO0Oo = (C4118OooO0Oo) interfaceC3787oOo00OOO;
            int i = c4118OooO0Oo.OooOoO;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4118OooO0Oo.OooOoO = i - Integer.MIN_VALUE;
            } else {
                c4118OooO0Oo = new C4118OooO0Oo(interfaceC3787oOo00OOO);
            }
        } else {
            c4118OooO0Oo = new C4118OooO0Oo(interfaceC3787oOo00OOO);
        }
        Object obj = c4118OooO0Oo.OooOoO0;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c4118OooO0Oo.OooOoO;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            c1706OooO0oo2.OooOOoo = (T) C0650Ia.OooO00o;
            InterfaceC4070oo000oo0<? super Object> oooO0O0 = new OooO0O0<>(interfaceC4244oo0OO0oo, c1706OooO0oo2);
            try {
                c4118OooO0Oo.OooOo0O = interfaceC4244oo0OO0oo;
                c4118OooO0Oo.OooOo0o = c1706OooO0oo2;
                c4118OooO0Oo.OooOo = oooO0O0;
                c4118OooO0Oo.OooOoO = 1;
                if (interfaceC4066oo000oO.OooO00o(oooO0O0, c4118OooO0Oo) == objOooOO0o) {
                    return objOooOO0o;
                }
                interfaceC4244oo0OO0oo2 = interfaceC4244oo0OO0oo;
                c1706OooO0oo = c1706OooO0oo2;
            } catch (C0873OooOOOo e2) {
                interfaceC4244oo0OO0oo2 = interfaceC4244oo0OO0oo;
                c1706OooO0oo = c1706OooO0oo2;
                e = e2;
                interfaceC4070oo000oo0 = oooO0O0;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4070oo000oo0 = (OooO0O0) c4118OooO0Oo.OooOo;
            c1706OooO0oo = (C1702gl.C1706OooO0oo) c4118OooO0Oo.OooOo0o;
            interfaceC4244oo0OO0oo2 = (InterfaceC4244oo0OO0oo) c4118OooO0Oo.OooOo0O;
            try {
                C1301an.OooOOO(obj);
            } catch (C0873OooOOOo e3) {
                e = e3;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        }
        T t = c1706OooO0oo.OooOOoo;
        if (t != C0650Ia.OooO00o) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + interfaceC4244oo0OO0oo2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        C4120OooO0oO c4120OooO0oO;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        C0873OooOOOo e;
        InterfaceC4070oo000oo0<? super Object> interfaceC4070oo000oo0;
        if (interfaceC3787oOo00OOO instanceof C4120OooO0oO) {
            c4120OooO0oO = (C4120OooO0oO) interfaceC3787oOo00OOO;
            int i = c4120OooO0oO.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4120OooO0oO.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                c4120OooO0oO = new C4120OooO0oO(interfaceC3787oOo00OOO);
            }
        } else {
            c4120OooO0oO = new C4120OooO0oO(interfaceC3787oOo00OOO);
        }
        Object obj = c4120OooO0oO.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c4120OooO0oO.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            InterfaceC4070oo000oo0<? super Object> c4119OooO0o0 = new C4119OooO0o0<>(c1706OooO0oo2);
            try {
                c4120OooO0oO.OooOo0O = c1706OooO0oo2;
                c4120OooO0oO.OooOo0o = c4119OooO0o0;
                c4120OooO0oO.OooOoO0 = 1;
                if (interfaceC4066oo000oO.OooO00o(c4119OooO0o0, c4120OooO0oO) == objOooOO0o) {
                    return objOooOO0o;
                }
                c1706OooO0oo = c1706OooO0oo2;
            } catch (C0873OooOOOo e2) {
                c1706OooO0oo = c1706OooO0oo2;
                e = e2;
                interfaceC4070oo000oo0 = c4119OooO0o0;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4070oo000oo0 = (C4119OooO0o0) c4120OooO0oO.OooOo0o;
            c1706OooO0oo = (C1702gl.C1706OooO0oo) c4120OooO0oO.OooOo0O;
            try {
                C1301an.OooOOO(obj);
            } catch (C0873OooOOOo e3) {
                e = e3;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        }
        return c1706OooO0oo.OooOOoo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        C4121OooO0oo c4121OooO0oo;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        C0873OooOOOo e;
        InterfaceC4070oo000oo0<? super Object> interfaceC4070oo000oo0;
        if (interfaceC3787oOo00OOO instanceof C4121OooO0oo) {
            c4121OooO0oo = (C4121OooO0oo) interfaceC3787oOo00OOO;
            int i = c4121OooO0oo.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4121OooO0oo.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                c4121OooO0oo = new C4121OooO0oo(interfaceC3787oOo00OOO);
            }
        } else {
            c4121OooO0oo = new C4121OooO0oo(interfaceC3787oOo00OOO);
        }
        Object obj = c4121OooO0oo.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c4121OooO0oo.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            InterfaceC4070oo000oo0<? super Object> oooO0o = new OooO0o<>(interfaceC4244oo0OO0oo, c1706OooO0oo2);
            try {
                c4121OooO0oo.OooOo0O = c1706OooO0oo2;
                c4121OooO0oo.OooOo0o = oooO0o;
                c4121OooO0oo.OooOoO0 = 1;
                if (interfaceC4066oo000oO.OooO00o(oooO0o, c4121OooO0oo) == objOooOO0o) {
                    return objOooOO0o;
                }
                c1706OooO0oo = c1706OooO0oo2;
            } catch (C0873OooOOOo e2) {
                c1706OooO0oo = c1706OooO0oo2;
                e = e2;
                interfaceC4070oo000oo0 = oooO0o;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4070oo000oo0 = (OooO0o) c4121OooO0oo.OooOo0o;
            c1706OooO0oo = (C1702gl.C1706OooO0oo) c4121OooO0oo.OooOo0O;
            try {
                C1301an.OooOOO(obj);
            } catch (C0873OooOOOo e3) {
                e = e3;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        }
        return c1706OooO0oo.OooOOoo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> Object OooO0o(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, R r, InterfaceC4245oo0OOO00<? super R, ? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        C1702gl.C1706OooO0oo c1706OooO0oo = new C1702gl.C1706OooO0oo();
        c1706OooO0oo.OooOOoo = r;
        OooOO0 oooOO0 = new OooOO0(c1706OooO0oo, interfaceC4245oo0OOO00);
        C4631ooOoO000.OooO0o0(0);
        interfaceC4066oo000oO.OooO00o(oooOO0, interfaceC3787oOo00OOO);
        C4631ooOoO000.OooO0o0(1);
        return c1706OooO0oo.OooOOoo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0687Ja
    public static final <T, R> Object OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super R, ? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        OooO oooO;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        if (interfaceC3787oOo00OOO instanceof OooO) {
            oooO = (OooO) interfaceC3787oOo00OOO;
            int i = oooO.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooO = new OooO(interfaceC3787oOo00OOO);
            }
        } else {
            oooO = new OooO(interfaceC3787oOo00OOO);
        }
        Object obj = oooO.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            c1706OooO0oo2.OooOOoo = r;
            InterfaceC4070oo000oo0<? super Object> oooOO0 = new OooOO0<>(c1706OooO0oo2, interfaceC4245oo0OOO00);
            oooO.OooOo0O = c1706OooO0oo2;
            oooO.OooOo = 1;
            if (interfaceC4066oo000oO.OooO00o(oooOO0, oooO) == objOooOO0o) {
                return objOooOO0o;
            }
            c1706OooO0oo = c1706OooO0oo2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1706OooO0oo = (C1702gl.C1706OooO0oo) oooO.OooOo0O;
            C1301an.OooOOO(obj);
        }
        return c1706OooO0oo.OooOOoo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        OooOO0O oooOO0O;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        if (interfaceC3787oOo00OOO instanceof OooOO0O) {
            oooOO0O = (OooOO0O) interfaceC3787oOo00OOO;
            int i = oooOO0O.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooOO0O.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooOO0O = new OooOO0O(interfaceC3787oOo00OOO);
            }
        } else {
            oooOO0O = new OooOO0O(interfaceC3787oOo00OOO);
        }
        Object obj = oooOO0O.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooOO0O.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            c1706OooO0oo2.OooOOoo = (T) C0650Ia.OooO00o;
            InterfaceC4070oo000oo0<? super Object> c4122OooOO0o = new C4122OooOO0o<>(c1706OooO0oo2);
            oooOO0O.OooOo0O = c1706OooO0oo2;
            oooOO0O.OooOo = 1;
            if (interfaceC4066oo000oO.OooO00o(c4122OooOO0o, oooOO0O) == objOooOO0o) {
                return objOooOO0o;
            }
            c1706OooO0oo = c1706OooO0oo2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1706OooO0oo = (C1702gl.C1706OooO0oo) oooOO0O.OooOo0O;
            C1301an.OooOOO(obj);
        }
        T t = c1706OooO0oo.OooOOoo;
        if (t != C0650Ia.OooO00o) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        OooOOO0 oooOOO0;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        if (interfaceC3787oOo00OOO instanceof OooOOO0) {
            oooOOO0 = (OooOOO0) interfaceC3787oOo00OOO;
            int i = oooOOO0.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooOOO0.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooOOO0 = new OooOOO0(interfaceC3787oOo00OOO);
            }
        } else {
            oooOOO0 = new OooOOO0(interfaceC3787oOo00OOO);
        }
        Object obj = oooOOO0.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooOOO0.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            InterfaceC4070oo000oo0<? super Object> oooOOO = new OooOOO<>(c1706OooO0oo2);
            oooOOO0.OooOo0O = c1706OooO0oo2;
            oooOOO0.OooOo = 1;
            if (interfaceC4066oo000oO.OooO00o(oooOOO, oooOOO0) == objOooOO0o) {
                return objOooOO0o;
            }
            c1706OooO0oo = c1706OooO0oo2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1706OooO0oo = (C1702gl.C1706OooO0oo) oooOOO0.OooOo0O;
            C1301an.OooOOO(obj);
        }
        return c1706OooO0oo.OooOOoo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        C4125OooOOo0 c4125OooOOo0;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        if (interfaceC3787oOo00OOO instanceof C4125OooOOo0) {
            c4125OooOOo0 = (C4125OooOOo0) interfaceC3787oOo00OOO;
            int i = c4125OooOOo0.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4125OooOOo0.OooOo = i - Integer.MIN_VALUE;
            } else {
                c4125OooOOo0 = new C4125OooOOo0(interfaceC3787oOo00OOO);
            }
        } else {
            c4125OooOOo0 = new C4125OooOOo0(interfaceC3787oOo00OOO);
        }
        Object obj = c4125OooOOo0.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = c4125OooOOo0.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            c1706OooO0oo2.OooOOoo = (T) C0650Ia.OooO00o;
            InterfaceC4070oo000oo0<? super Object> c4124OooOOo = new C4124OooOOo<>(c1706OooO0oo2);
            c4125OooOOo0.OooOo0O = c1706OooO0oo2;
            c4125OooOOo0.OooOo = 1;
            if (interfaceC4066oo000oO.OooO00o(c4124OooOOo, c4125OooOOo0) == objOooOO0o) {
                return objOooOO0o;
            }
            c1706OooO0oo = c1706OooO0oo2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1706OooO0oo = (C1702gl.C1706OooO0oo) c4125OooOOo0.OooOo0O;
            C1301an.OooOOO(obj);
        }
        T t = c1706OooO0oo.OooOOoo;
        if (t != C0650Ia.OooO00o) {
            return t;
        }
        throw new NoSuchElementException("Flow is empty");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooOO0O(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        OooOo00 oooOo00;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        C0873OooOOOo e;
        InterfaceC4070oo000oo0<? super Object> interfaceC4070oo000oo0;
        if (interfaceC3787oOo00OOO instanceof OooOo00) {
            oooOo00 = (OooOo00) interfaceC3787oOo00OOO;
            int i = oooOo00.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooOo00.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                oooOo00 = new OooOo00(interfaceC3787oOo00OOO);
            }
        } else {
            oooOo00 = new OooOo00(interfaceC3787oOo00OOO);
        }
        Object obj = oooOo00.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooOo00.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            c1706OooO0oo2.OooOOoo = (T) C0650Ia.OooO00o;
            InterfaceC4070oo000oo0<? super Object> c4126OooOOoo = new C4126OooOOoo<>(c1706OooO0oo2);
            try {
                oooOo00.OooOo0O = c1706OooO0oo2;
                oooOo00.OooOo0o = c4126OooOOoo;
                oooOo00.OooOoO0 = 1;
                if (interfaceC4066oo000oO.OooO00o(c4126OooOOoo, oooOo00) == objOooOO0o) {
                    return objOooOO0o;
                }
                c1706OooO0oo = c1706OooO0oo2;
            } catch (C0873OooOOOo e2) {
                c1706OooO0oo = c1706OooO0oo2;
                e = e2;
                interfaceC4070oo000oo0 = c4126OooOOoo;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4070oo000oo0 = (C4126OooOOoo) oooOo00.OooOo0o;
            c1706OooO0oo = (C1702gl.C1706OooO0oo) oooOo00.OooOo0O;
            try {
                C1301an.OooOOO(obj);
            } catch (C0873OooOOOo e3) {
                e = e3;
                C4036oo00.OooO0O0(e, interfaceC4070oo000oo0);
            }
        }
        T t = c1706OooO0oo.OooOOoo;
        if (t == C0650Ia.OooO00o) {
            return null;
        }
        return t;
    }
}
