package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Lz {

    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.TimeoutKt", f = "Timeout.kt", i = {0, 0, 0}, l = {100}, m = "withTimeoutOrNull", n = {"block", "coroutine", "timeMillis"}, s = {"L$0", "L$1", "J$0"})
    public static final class OooO00o<T> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public long OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return Lz.OooO0o0(0L, null, this);
        }
    }

    @InterfaceC1993ka
    public static final Jz OooO00o(long j, @InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
        return new Jz("Timed out waiting for " + j + " ms", interfaceC4709oooO);
    }

    public static final <U, T extends U> Object OooO0O0(Kz<U, ? super T> kz, InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4775oooOO0oo.OooOoO0(kz, C3492oOO0O00o.OooO0Oo(kz.OooOo0.OooO()).oo0o0Oo(kz.OooOo0O, kz, kz.OooO()));
        return C1464dE.OooO0oO(kz, kz, interfaceC4244oo0OO0oo);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0OO(long j, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        if (j <= 0) {
            throw new Jz("Timed out immediately");
        }
        Object objOooO0O0 = OooO0O0(new Kz(j, interfaceC3787oOo00OOO), interfaceC4244oo0OO0oo);
        if (objOooO0O0 == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooO0O0;
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0Oo(long j, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return OooO0OO(C3492oOO0O00o.OooO0o0(j), interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0o(long j, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return OooO0o0(C3492oOO0O00o.OooO0o0(j), interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.ninja.engine.Kz] */
    @InterfaceC0687Ja
    public static final <T> Object OooO0o0(long j, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        C1702gl.C1706OooO0oo c1706OooO0oo;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOoO;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOoO = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(interfaceC3787oOo00OOO);
        }
        Object obj = oooO00o.OooOoO0;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOoO;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            if (j <= 0) {
                return null;
            }
            C1702gl.C1706OooO0oo c1706OooO0oo2 = new C1702gl.C1706OooO0oo();
            try {
                oooO00o.OooOo0o = interfaceC4244oo0OO0oo;
                oooO00o.OooOo = c1706OooO0oo2;
                oooO00o.OooOo0O = j;
                oooO00o.OooOoO = 1;
                ?? r2 = (T) new Kz(j, oooO00o);
                c1706OooO0oo2.OooOOoo = r2;
                Object objOooO0O0 = OooO0O0(r2, interfaceC4244oo0OO0oo);
                if (objOooO0O0 == C4721oooO00O0.OooOO0o()) {
                    C3773oOo000OO.OooO0OO(oooO00o);
                }
                return objOooO0O0 == objOooOO0o ? objOooOO0o : objOooO0O0;
            } catch (Jz e) {
                e = e;
                c1706OooO0oo = c1706OooO0oo2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1706OooO0oo = (C1702gl.C1706OooO0oo) oooO00o.OooOo;
            try {
                C1301an.OooOOO(obj);
                return obj;
            } catch (Jz e2) {
                e = e2;
            }
        }
        if (e.OooOOoo == c1706OooO0oo.OooOOoo) {
            return null;
        }
        throw e;
    }
}
