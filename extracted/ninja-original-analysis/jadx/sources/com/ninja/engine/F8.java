package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class F8 {

    @InterfaceC1993ka
    public static final C1514dx OooO00o = new C1514dx("LOCK_FAIL");

    @InterfaceC1993ka
    public static final C1514dx OooO0O0 = new C1514dx("UNLOCK_FAIL");

    @InterfaceC1993ka
    public static final C1514dx OooO0OO;

    @InterfaceC1993ka
    public static final C1514dx OooO0Oo;

    @InterfaceC1993ka
    public static final C3748oOOooOOO OooO0o;

    @InterfaceC1993ka
    public static final C3748oOOooOOO OooO0o0;

    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.sync.MutexKt", f = "Mutex.kt", i = {0, 0, 0}, l = {C2517o00oO00O.OooOOOO}, m = "withLock", n = {"$this$withLock", "owner", "action"}, s = {"L$0", "L$1", "L$2"})
    public static final class OooO00o<T> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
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
            return F8.OooOOOO(null, null, null, this);
        }
    }

    static {
        C1514dx c1514dx = new C1514dx("LOCKED");
        OooO0OO = c1514dx;
        C1514dx c1514dx2 = new C1514dx("UNLOCKED");
        OooO0Oo = c1514dx2;
        OooO0o0 = new C3748oOOooOOO(c1514dx);
        OooO0o = new C3748oOOooOOO(c1514dx2);
    }

    @InterfaceC1993ka
    public static final D8 OooO00o(boolean z) {
        return new E8(z);
    }

    public static /* synthetic */ D8 OooO0O0(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return OooO00o(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooOOOO(@InterfaceC1993ka D8 d8, @InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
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
        Object obj2 = oooO00o.OooOoO0;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOoO;
        if (i2 == 0) {
            C1301an.OooOOO(obj2);
            oooO00o.OooOo0O = d8;
            oooO00o.OooOo0o = obj;
            oooO00o.OooOo = interfaceC4236oo0OO00o;
            oooO00o.OooOoO = 1;
            if (d8.OooO0O0(obj, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4236oo0OO00o = (InterfaceC4236oo0OO00o) oooO00o.OooOo;
            obj = oooO00o.OooOo0o;
            d8 = (D8) oooO00o.OooOo0O;
            C1301an.OooOOO(obj2);
        }
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            d8.OooO0Oo(obj);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final <T> Object OooOOOo(D8 d8, Object obj, InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        C4631ooOoO000.OooO0o0(0);
        d8.OooO0O0(obj, interfaceC3787oOo00OOO);
        C4631ooOoO000.OooO0o0(1);
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            d8.OooO0Oo(obj);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ Object OooOOo0(D8 d8, Object obj, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        C4631ooOoO000.OooO0o0(0);
        d8.OooO0O0(obj, interfaceC3787oOo00OOO);
        C4631ooOoO000.OooO0o0(1);
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            d8.OooO0Oo(obj);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ void OooO() {
    }

    public static /* synthetic */ void OooOO0() {
    }

    public static /* synthetic */ void OooOO0O() {
    }

    public static /* synthetic */ void OooOO0o() {
    }

    public static /* synthetic */ void OooOOO() {
    }

    public static /* synthetic */ void OooOOO0() {
    }
}
