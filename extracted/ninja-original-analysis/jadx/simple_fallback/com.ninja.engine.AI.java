package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class AI {

    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.selects.WhileSelectKt", f = "WhileSelect.kt", i = {0}, l = {37}, m = "whileSelect", n = {"builder"}, s = {"L$0"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOo0o = r2;
            this.OooOo |= Integer.MIN_VALUE;
            return AI.OooO00o(null, this);
        }
    }

    @InterfaceC3872oOoOo0O
    @InterfaceC0687Ja
    public static final Object OooO00o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC0634Hp<? super Boolean>, C1736hE> r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r5) {
        if ((r5 instanceof OooO00o) == false) goto L7;
        OooO00o r0 = (OooO00o) r5;
        int r1 = r0.OooOo;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOo = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.OooOo0o;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOo;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r4 = (InterfaceC4234oo0OO00) r0.OooOo0O;
        C1301an.OooOOO(r6);
    L26:
        if (((Boolean) r6).booleanValue() == false) goto L28;
    L15:
        r0.OooOo0O = r4;
        r0.OooOo = 1;
        C0665Ip r7 = new C0665Ip(r0);
        r4.OooOoO(r7);     // Catch: Throwable -> L18
    L20:
        r6 = r7.o0000o0();
        if (r6 != C4886ooooOo.OooOO0o()) goto L23;
        C3773oOo000OO.OooO0OO(r0);
    L23:
        if (r6 != r2) goto L26;
        return r2;
    L31:
        if (r6 != r2) goto L26;
    L18:
        th = move-exception;
        r7.o0000o0O(th);
        goto L20
    L28:
        return C1736hE.OooO00o;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        C1301an.OooOOO(r6);
    L7:
        r0 = new OooO00o(r5);
        goto L8
    }

    @InterfaceC3872oOoOo0O
    public static final Object OooO0O0(InterfaceC4234oo0OO00<? super InterfaceC0634Hp<? super Boolean>, C1736hE> r2, InterfaceC3787oOo00OOO<? super C1736hE> r3) {
    L2:
        C4631ooOoO000.OooO0o0(0);
        C0665Ip r0 = new C0665Ip(r3);
        r2.OooOoO(r0);     // Catch: Throwable -> L5
    L7:
        Object r1 = r0.o0000o0();
        if (r1 != C4886ooooOo.OooOO0o()) goto L10;
        C3773oOo000OO.OooO0OO(r3);
    L10:
        C4631ooOoO000.OooO0o0(1);
        if (((Boolean) r1).booleanValue() == true) goto L2;
        return C1736hE.OooO00o;
    L5:
        th = move-exception;
        r0.o0000o0O(th);
        goto L7
    }
}
