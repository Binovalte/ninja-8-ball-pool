package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4073oo00O00 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O00$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC2792o0Oo0OOO OooOOoo;

        public OooO00o(InterfaceC2792o0Oo0OOO interfaceC2792o0Oo0OOO) {
            this.OooOOoo = interfaceC2792o0Oo0OOO;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objO00O0O = C4081oo00O00o.o00O0O(interfaceC4070oo000oo0, this.OooOOoo.Oooo0o0(), interfaceC3787oOo00OOO);
            return objO00O0O == C4721oooO00O0.OooOO0o() ? objO00O0O : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O00$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", i = {0, 0, 0, 1, 1, 1}, l = {51, 62}, m = "emitAllImpl$FlowKt__ChannelsKt", n = {"$this$emitAllImpl", "channel", "consume", "$this$emitAllImpl", "channel", "consume"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    public static final class OooO0O0<T> extends AbstractC3293oO0O0ooO {
        public boolean OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public /* synthetic */ Object OooOoO0;

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO0 = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return C4073oo00O00.OooO0o0(null, null, false, this);
        }
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "'BroadcastChannel' is obsolete and all corresponding operators are deprecated in the favour of StateFlow and SharedFlow")
    public static final <T> InterfaceC4066oo000oO<T> OooO0O0(@InterfaceC1993ka InterfaceC2792o0Oo0OOO<T> interfaceC2792o0Oo0OOO) {
        return new OooO00o(interfaceC2792o0Oo0OOO);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC1132Vk<? extends T> interfaceC1132Vk) {
        return new C2946o0o0OoOO(interfaceC1132Vk, true, null, 0, null, 28, null);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0Oo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC1132Vk<? extends T> interfaceC1132Vk, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO0o0 = OooO0o0(interfaceC4070oo000oo0, interfaceC1132Vk, true, interfaceC3787oOo00OOO);
        return objOooO0o0 == C4721oooO00O0.OooOO0o() ? objOooO0o0 : C1736hE.OooO00o;
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC1132Vk<T> OooO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
        return C3021o0oOooOO.OooO0O0(interfaceC4066oo000oO).OooOOOO(interfaceC3366oO0o0O0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:20:0x004d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:20:0x004d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:20:0x004d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.ninja.engine.oo000oo0, com.ninja.engine.oo000oo0<? super T>] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.ninja.engine.oo000oo0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0095 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final <T> java.lang.Object OooO0o0(com.ninja.engine.InterfaceC4070oo000oo0<? super T> r6, com.ninja.engine.InterfaceC1132Vk<? extends T> r7, boolean r8, com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r9) {
        /*
            boolean r0 = r9 instanceof com.ninja.engine.C4073oo00O00.OooO0O0
            if (r0 == 0) goto L13
            r0 = r9
            com.ninja.engine.oo00O00$OooO0O0 r0 = (com.ninja.engine.C4073oo00O00.OooO0O0) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.oo00O00$OooO0O0 r0 = new com.ninja.engine.oo00O00$OooO0O0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L57
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            boolean r6 = r0.OooOo
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.Vk r7 = (com.ninja.engine.InterfaceC1132Vk) r7
            java.lang.Object r8 = r0.OooOo0O
            com.ninja.engine.oo000oo0 r8 = (com.ninja.engine.InterfaceC4070oo000oo0) r8
            com.ninja.engine.C1301an.OooOOO(r9)     // Catch: java.lang.Throwable -> L39
        L35:
            r5 = r8
            r8 = r6
            r6 = r5
            goto L5d
        L39:
            r8 = move-exception
            goto L9c
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            boolean r6 = r0.OooOo
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.Vk r7 = (com.ninja.engine.InterfaceC1132Vk) r7
            java.lang.Object r8 = r0.OooOo0O
            com.ninja.engine.oo000oo0 r8 = (com.ninja.engine.InterfaceC4070oo000oo0) r8
            com.ninja.engine.C1301an.OooOOO(r9)     // Catch: java.lang.Throwable -> L39
            com.ninja.engine.o0oOo0 r9 = (com.ninja.engine.C2969o0oOo0) r9     // Catch: java.lang.Throwable -> L39
            java.lang.Object r9 = r9.OooOOOO()     // Catch: java.lang.Throwable -> L39
            goto L6f
        L57:
            com.ninja.engine.C1301an.OooOOO(r9)
            com.ninja.engine.C4081oo00O00o.o00Ooo(r6)
        L5d:
            r0.OooOo0O = r6     // Catch: java.lang.Throwable -> L98
            r0.OooOo0o = r7     // Catch: java.lang.Throwable -> L98
            r0.OooOo = r8     // Catch: java.lang.Throwable -> L98
            r0.OooOoO = r4     // Catch: java.lang.Throwable -> L98
            java.lang.Object r9 = r7.OooOoo(r0)     // Catch: java.lang.Throwable -> L98
            if (r9 != r1) goto L6c
            return r1
        L6c:
            r5 = r8
            r8 = r6
            r6 = r5
        L6f:
            boolean r2 = com.ninja.engine.C2969o0oOo0.OooOO0O(r9)     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L85
            java.lang.Throwable r8 = com.ninja.engine.C2969o0oOo0.OooO0o(r9)     // Catch: java.lang.Throwable -> L39
            if (r8 != 0) goto L84
            if (r6 == 0) goto L81
            r6 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r7, r6)
        L81:
            com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o
            return r6
        L84:
            throw r8     // Catch: java.lang.Throwable -> L39
        L85:
            java.lang.Object r9 = com.ninja.engine.C2969o0oOo0.OooO(r9)     // Catch: java.lang.Throwable -> L39
            r0.OooOo0O = r8     // Catch: java.lang.Throwable -> L39
            r0.OooOo0o = r7     // Catch: java.lang.Throwable -> L39
            r0.OooOo = r6     // Catch: java.lang.Throwable -> L39
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> L39
            java.lang.Object r9 = r8.OooO0Oo(r9, r0)     // Catch: java.lang.Throwable -> L39
            if (r9 != r1) goto L35
            return r1
        L98:
            r6 = move-exception
            r5 = r8
            r8 = r6
            r6 = r5
        L9c:
            throw r8     // Catch: java.lang.Throwable -> L9d
        L9d:
            r9 = move-exception
            if (r6 == 0) goto La3
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r7, r8)
        La3:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4073oo00O00.OooO0o0(com.ninja.engine.oo000oo0, com.ninja.engine.Vk, boolean, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka InterfaceC1132Vk<? extends T> interfaceC1132Vk) {
        return new C2946o0o0OoOO(interfaceC1132Vk, false, null, 0, null, 28, null);
    }
}
