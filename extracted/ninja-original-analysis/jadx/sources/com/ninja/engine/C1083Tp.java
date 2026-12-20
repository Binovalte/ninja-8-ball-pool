package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1083Tp {
    public static final int OooO00o = C4990px.OooO0Oo("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    @InterfaceC1993ka
    public static final C1514dx OooO0O0 = new C1514dx("PERMIT");

    @InterfaceC1993ka
    public static final C1514dx OooO0OO = new C1514dx("TAKEN");

    @InterfaceC1993ka
    public static final C1514dx OooO0Oo = new C1514dx("BROKEN");

    @InterfaceC1993ka
    public static final C1514dx OooO0o0 = new C1514dx("CANCELLED");
    public static final int OooO0o = C4990px.OooO0Oo("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: renamed from: com.ninja.engine.Tp$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.sync.SemaphoreKt", f = "Semaphore.kt", i = {0, 0}, l = {85}, m = "withPermit", n = {"$this$withPermit", "action"}, s = {"L$0", "L$1"})
    public static final class OooO00o<T> extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C1083Tp.OooOOo0(null, null, this);
        }
    }

    @InterfaceC1993ka
    public static final InterfaceC1012Rp OooO00o(int i, int i2) {
        return new C1058Sp(i, i2);
    }

    public static /* synthetic */ InterfaceC1012Rp OooO0O0(int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return OooO00o(i, i2);
    }

    public static final C1108Up OooOO0(long j, C1108Up c1108Up) {
        return new C1108Up(j, c1108Up, 0);
    }

    public static final <T> Object OooOOo(InterfaceC1012Rp interfaceC1012Rp, InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        C4631ooOoO000.OooO0o0(0);
        interfaceC1012Rp.OooO0OO(interfaceC3787oOo00OOO);
        C4631ooOoO000.OooO0o0(1);
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            interfaceC1012Rp.OooO00o();
            C4631ooOoO000.OooO0OO(1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T> Object OooOOo0(@InterfaceC1993ka InterfaceC1012Rp interfaceC1012Rp, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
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
        Object obj = oooO00o.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            oooO00o.OooOo0O = interfaceC1012Rp;
            oooO00o.OooOo0o = interfaceC4236oo0OO00o;
            oooO00o.OooOoO0 = 1;
            if (interfaceC1012Rp.OooO0OO(oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4236oo0OO00o = (InterfaceC4236oo0OO00o) oooO00o.OooOo0o;
            interfaceC1012Rp = (InterfaceC1012Rp) oooO00o.OooOo0O;
            C1301an.OooOOO(obj);
        }
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            interfaceC1012Rp.OooO00o();
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ void OooOO0O() {
    }

    public static /* synthetic */ void OooOO0o() {
    }

    public static /* synthetic */ void OooOOO() {
    }

    public static /* synthetic */ void OooOOO0() {
    }

    public static /* synthetic */ void OooOOOO() {
    }

    public static /* synthetic */ void OooOOOo() {
    }
}
