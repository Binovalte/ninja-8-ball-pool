package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4230oo0O0ooO {

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0ooO$OooO00o */
    @InterfaceC1585eu({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporterKt$reportWhenComplete$1\n*L\n1#1,190:1\n*E\n"})
    @InterfaceC3445oO0oooO0(c = "androidx.activity.FullyDrawnReporterKt", f = "FullyDrawnReporter.kt", i = {0}, l = {185}, m = "reportWhenComplete", n = {"$this$reportWhenComplete"}, s = {"L$0"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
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
            return C4230oo0O0ooO.OooO00o(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.ninja.engine.hE, java.lang.Object] */
    @InterfaceC0687Ja
    public static final Object OooO00o(@InterfaceC1993ka C4228oo0O0oo c4228oo0O0oo, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        C4228oo0O0oo c4228oo0O0oo2;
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
                c4228oo0O0oo.OooO0OO();
                if (c4228oo0O0oo.OooO0o0()) {
                    return C1736hE.OooO00o;
                }
                oooO00o.OooOo0O = c4228oo0O0oo;
                oooO00o.OooOo = 1;
                c4228oo0O0oo2 = c4228oo0O0oo;
                if (interfaceC4234oo0OO00.OooOoO(oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C4228oo0O0oo c4228oo0O0oo3 = (C4228oo0O0oo) oooO00o.OooOo0O;
                C1301an.OooOOO(obj);
                c4228oo0O0oo2 = c4228oo0O0oo3;
            }
            C4631ooOoO000.OooO0Oo(1);
            c4228oo0O0oo2.OooO0oo();
            C4631ooOoO000.OooO0OO(1);
            c4228oo0O0oo = C1736hE.OooO00o;
            return c4228oo0O0oo;
        } catch (Throwable th) {
            C4631ooOoO000.OooO0Oo(1);
            c4228oo0O0oo.OooO0oo();
            C4631ooOoO000.OooO0OO(1);
            throw th;
        }
    }

    public static final Object OooO0O0(C4228oo0O0oo c4228oo0O0oo, InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4234oo0OO00, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        c4228oo0O0oo.OooO0OO();
        if (c4228oo0O0oo.OooO0o0()) {
            return C1736hE.OooO00o;
        }
        try {
            interfaceC4234oo0OO00.OooOoO(interfaceC3787oOo00OOO);
            return C1736hE.OooO00o;
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            c4228oo0O0oo.OooO0oo();
            C4631ooOoO000.OooO0OO(1);
        }
    }
}
