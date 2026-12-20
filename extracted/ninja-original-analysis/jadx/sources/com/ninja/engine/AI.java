package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class AI {

    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.selects.WhileSelectKt", f = "WhileSelect.kt", i = {0}, l = {37}, m = "whileSelect", n = {"builder"}, s = {"L$0"})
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
            return AI.OooO00o(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0058
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC3872oOoOo0O
    @com.ninja.engine.InterfaceC0687Ja
    public static final java.lang.Object OooO00o(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4234oo0OO00<? super com.ninja.engine.InterfaceC0634Hp<? super java.lang.Boolean>, com.ninja.engine.C1736hE> r4, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r5) {
        /*
            boolean r0 = r5 instanceof com.ninja.engine.AI.OooO00o
            if (r0 == 0) goto L13
            r0 = r5
            com.ninja.engine.AI$OooO00o r0 = (com.ninja.engine.AI.OooO00o) r0
            int r1 = r0.OooOo
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOo = r1
            goto L18
        L13:
            com.ninja.engine.AI$OooO00o r0 = new com.ninja.engine.AI$OooO00o
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.OooOo0o
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOo
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.OooOo0O
            com.ninja.engine.oo0OO00 r4 = (com.ninja.engine.InterfaceC4234oo0OO00) r4
            com.ninja.engine.C1301an.OooOOO(r5)
            goto L59
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            com.ninja.engine.C1301an.OooOOO(r5)
        L38:
            r0.OooOo0O = r4
            r0.OooOo = r3
            com.ninja.engine.Ip r5 = new com.ninja.engine.Ip
            r5.<init>(r0)
            r4.OooOoO(r5)     // Catch: java.lang.Throwable -> L45
            goto L49
        L45:
            r2 = move-exception
            r5.o0000o0O(r2)
        L49:
            java.lang.Object r5 = r5.o0000o0()
            java.lang.Object r2 = com.ninja.engine.C4886ooooOo.OooOO0o()
            if (r5 != r2) goto L56
            com.ninja.engine.C3773oOo000OO.OooO0OO(r0)
        L56:
            if (r5 != r1) goto L59
            return r1
        L59:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L38
            com.ninja.engine.hE r4 = com.ninja.engine.C1736hE.OooO00o
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.AI.OooO00o(com.ninja.engine.oo0OO00, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC3872oOoOo0O
    public static final Object OooO0O0(InterfaceC4234oo0OO00<? super InterfaceC0634Hp<? super Boolean>, C1736hE> interfaceC4234oo0OO00, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objO0000o0;
        do {
            C4631ooOoO000.OooO0o0(0);
            C0665Ip c0665Ip = new C0665Ip(interfaceC3787oOo00OOO);
            try {
                interfaceC4234oo0OO00.OooOoO(c0665Ip);
            } catch (Throwable th) {
                c0665Ip.o0000o0O(th);
            }
            objO0000o0 = c0665Ip.o0000o0();
            if (objO0000o0 == C4721oooO00O0.OooOO0o()) {
                C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
            }
            C4631ooOoO000.OooO0o0(1);
        } while (((Boolean) objO0000o0).booleanValue());
        return C1736hE.OooO00o;
    }
}
