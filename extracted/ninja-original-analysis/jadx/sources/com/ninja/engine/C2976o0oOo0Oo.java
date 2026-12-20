package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.o0oOo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2976o0oOo0Oo {

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0Oo$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", i = {0, 0}, l = {Oo0OoOO.OooOO0O}, m = "consumeEach", n = {"action", "$this$consume$iv"}, s = {"L$0", "L$1"})
    public static final class OooO00o<E> extends AbstractC3293oO0O0ooO {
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
            return C2976o0oOo0Oo.OooO0o0(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0Oo$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", i = {0, 0}, l = {129}, m = "consumeEach", n = {"action", "channel$iv"}, s = {"L$0", "L$1"})
    public static final class OooO0O0<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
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
            return C2976o0oOo0Oo.OooO0Oo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0Oo$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", i = {0, 0}, l = {148}, m = "toList", n = {"$this$toList_u24lambda_u2d3", "$this$consume$iv$iv"}, s = {"L$1", "L$2"})
    public static final class OooO0OO<E> extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public Object OooOoO0;
        public int OooOoOO;

        public OooO0OO(InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO = obj;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C2973o0oOo0O.Oooooo0(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'receiveCatching'", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
    public static final <E> Object OooO(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO) {
        return interfaceC1132Vk.OooOooO(interfaceC3787oOo00OOO);
    }

    @InterfaceC5299ui
    public static final void OooO00o(@InterfaceC1993ka InterfaceC1132Vk<?> interfaceC1132Vk, @InterfaceC0687Ja Throwable th) {
        CancellationException cancellationExceptionOooO00o = null;
        if (th != null) {
            cancellationExceptionOooO00o = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionOooO00o == null) {
                cancellationExceptionOooO00o = C3842oOoOOO0o.OooO00o("Channel was consumed, consumer had failed", th);
            }
        }
        interfaceC1132Vk.OooO0Oo(cancellationExceptionOooO00o);
    }

    @InterfaceC5546yb
    public static final <E, R> R OooO0O0(@InterfaceC1993ka InterfaceC2792o0Oo0OOO<E> interfaceC2792o0Oo0OOO, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC1132Vk<? extends E>, ? extends R> interfaceC4234oo0OO00) {
        InterfaceC1132Vk<E> interfaceC1132VkOooo0o0 = interfaceC2792o0Oo0OOO.Oooo0o0();
        try {
            return interfaceC4234oo0OO00.OooOoO(interfaceC1132VkOooo0o0);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            InterfaceC1132Vk.OooO00o.OooO0O0(interfaceC1132VkOooo0o0, null, 1, null);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final <E, R> R OooO0OO(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC1132Vk<? extends E>, ? extends R> interfaceC4234oo0OO00) {
        try {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(interfaceC1132Vk);
            C4631ooOoO000.OooO0Oo(1);
            C2973o0oOo0O.OooO0O0(interfaceC1132Vk, null);
            C4631ooOoO000.OooO0OO(1);
            return rOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                C2973o0oOo0O.OooO0O0(interfaceC1132Vk, th);
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:26:0x0065, B:28:0x006d, B:31:0x007a), top: B:42:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0061 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC5546yb
    @com.ninja.engine.InterfaceC0687Ja
    public static final <E> java.lang.Object OooO0Oo(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC2792o0Oo0OOO<E> r6, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4234oo0OO00<? super E, com.ninja.engine.C1736hE> r7, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r8) {
        /*
            boolean r0 = r8 instanceof com.ninja.engine.C2976o0oOo0Oo.OooO0O0
            if (r0 == 0) goto L13
            r0 = r8
            com.ninja.engine.o0oOo0Oo$OooO0O0 r0 = (com.ninja.engine.C2976o0oOo0Oo.OooO0O0) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0Oo$OooO0O0 r0 = new com.ninja.engine.o0oOo0Oo$OooO0O0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 != r4) goto L3c
            java.lang.Object r6 = r0.OooOo
            com.ninja.engine.o0oOOooo r6 = (com.ninja.engine.InterfaceC2967o0oOOooo) r6
            java.lang.Object r7 = r0.OooOo0o
            com.ninja.engine.Vk r7 = (com.ninja.engine.InterfaceC1132Vk) r7
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.oo0OO00 r2 = (com.ninja.engine.InterfaceC4234oo0OO00) r2
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L3a
            r5 = r0
            r0 = r7
            r7 = r2
        L38:
            r2 = r5
            goto L65
        L3a:
            r6 = move-exception
            goto L8d
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            com.ninja.engine.C1301an.OooOOO(r8)
            com.ninja.engine.Vk r6 = r6.Oooo0o0()
            com.ninja.engine.o0oOOooo r8 = r6.iterator()     // Catch: java.lang.Throwable -> L89
            r5 = r8
            r8 = r6
            r6 = r5
        L52:
            r0.OooOo0O = r7     // Catch: java.lang.Throwable -> L86
            r0.OooOo0o = r8     // Catch: java.lang.Throwable -> L86
            r0.OooOo = r6     // Catch: java.lang.Throwable -> L86
            r0.OooOoO = r4     // Catch: java.lang.Throwable -> L86
            java.lang.Object r2 = r6.OooO00o(r0)     // Catch: java.lang.Throwable -> L86
            if (r2 != r1) goto L61
            return r1
        L61:
            r5 = r0
            r0 = r8
            r8 = r2
            goto L38
        L65:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L77
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L77
            if (r8 == 0) goto L7a
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L77
            r7.OooOoO(r8)     // Catch: java.lang.Throwable -> L77
            r8 = r0
            r0 = r2
            goto L52
        L77:
            r6 = move-exception
            r7 = r0
            goto L8d
        L7a:
            com.ninja.engine.hE r6 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L77
            com.ninja.engine.C4631ooOoO000.OooO0Oo(r4)
            com.ninja.engine.InterfaceC1132Vk.OooO00o.OooO0O0(r0, r3, r4, r3)
            com.ninja.engine.C4631ooOoO000.OooO0OO(r4)
            return r6
        L86:
            r6 = move-exception
            r7 = r8
            goto L8d
        L89:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L8d:
            com.ninja.engine.C4631ooOoO000.OooO0Oo(r4)
            com.ninja.engine.InterfaceC1132Vk.OooO00o.OooO0O0(r7, r3, r4, r3)
            com.ninja.engine.C4631ooOoO000.OooO0OO(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2976o0oOo0Oo.OooO0Oo(com.ninja.engine.o0Oo0OOO, com.ninja.engine.oo0OO00, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @InterfaceC5546yb
    public static final <E> Object OooO0o(InterfaceC2792o0Oo0OOO<E> interfaceC2792o0Oo0OOO, InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        InterfaceC1132Vk<E> interfaceC1132VkOooo0o0 = interfaceC2792o0Oo0OOO.Oooo0o0();
        try {
            InterfaceC2967o0oOOooo<E> it = interfaceC1132VkOooo0o0.iterator();
            while (true) {
                C4631ooOoO000.OooO0o0(3);
                C4631ooOoO000.OooO0o0(0);
                Object objOooO00o = it.OooO00o(null);
                C4631ooOoO000.OooO0o0(1);
                if (!((Boolean) objOooO00o).booleanValue()) {
                    return C1736hE.OooO00o;
                }
                interfaceC4234oo0OO00.OooOoO(it.next());
            }
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            InterfaceC1132Vk.OooO00o.OooO0O0(interfaceC1132VkOooo0o0, null, 1, null);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:37:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC0687Ja
    public static final <E> java.lang.Object OooO0o0(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC1132Vk<? extends E> r5, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4234oo0OO00<? super E, com.ninja.engine.C1736hE> r6, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r7) {
        /*
            boolean r0 = r7 instanceof com.ninja.engine.C2976o0oOo0Oo.OooO00o
            if (r0 == 0) goto L13
            r0 = r7
            com.ninja.engine.o0oOo0Oo$OooO00o r0 = (com.ninja.engine.C2976o0oOo0Oo.OooO00o) r0
            int r1 = r0.OooOoO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0Oo$OooO00o r0 = new com.ninja.engine.o0oOo0Oo$OooO00o
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.OooOoO0
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.OooOo
            com.ninja.engine.o0oOOooo r5 = (com.ninja.engine.InterfaceC2967o0oOOooo) r5
            java.lang.Object r6 = r0.OooOo0o
            com.ninja.engine.Vk r6 = (com.ninja.engine.InterfaceC1132Vk) r6
            java.lang.Object r2 = r0.OooOo0O
            com.ninja.engine.oo0OO00 r2 = (com.ninja.engine.InterfaceC4234oo0OO00) r2
            com.ninja.engine.C1301an.OooOOO(r7)     // Catch: java.lang.Throwable -> L35
            goto L5c
        L35:
            r5 = move-exception
            goto L7e
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            com.ninja.engine.C1301an.OooOOO(r7)
            com.ninja.engine.o0oOOooo r7 = r5.iterator()     // Catch: java.lang.Throwable -> L7a
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L4a:
            r0.OooOo0O = r7     // Catch: java.lang.Throwable -> L35
            r0.OooOo0o = r6     // Catch: java.lang.Throwable -> L35
            r0.OooOo = r5     // Catch: java.lang.Throwable -> L35
            r0.OooOoO = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r5.OooO00o(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L59
            return r1
        L59:
            r4 = r2
            r2 = r7
            r7 = r4
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L35
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L35
            r2.OooOoO(r7)     // Catch: java.lang.Throwable -> L35
            r7 = r2
            goto L4a
        L6d:
            com.ninja.engine.hE r5 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L35
            com.ninja.engine.C4631ooOoO000.OooO0Oo(r3)
            r7 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r7)
            com.ninja.engine.C4631ooOoO000.OooO0OO(r3)
            return r5
        L7a:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L7e:
            throw r5     // Catch: java.lang.Throwable -> L7f
        L7f:
            r7 = move-exception
            com.ninja.engine.C4631ooOoO000.OooO0Oo(r3)
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r6, r5)
            com.ninja.engine.C4631ooOoO000.OooO0OO(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2976o0oOo0Oo.OooO0o0(com.ninja.engine.Vk, com.ninja.engine.oo0OO00, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    public static final <E> Object OooO0oO(InterfaceC1132Vk<? extends E> interfaceC1132Vk, InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        try {
            InterfaceC2967o0oOOooo<? extends E> it = interfaceC1132Vk.iterator();
            while (true) {
                C4631ooOoO000.OooO0o0(3);
                C4631ooOoO000.OooO0o0(0);
                Object objOooO00o = it.OooO00o(null);
                C4631ooOoO000.OooO0o0(1);
                if (!((Boolean) objOooO00o).booleanValue()) {
                    C1736hE c1736hE = C1736hE.OooO00o;
                    C4631ooOoO000.OooO0Oo(1);
                    C2973o0oOo0O.OooO0O0(interfaceC1132Vk, null);
                    C4631ooOoO000.OooO0OO(1);
                    return c1736hE;
                }
                interfaceC4234oo0OO00.OooOoO(it.next());
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                C2973o0oOo0O.OooO0O0(interfaceC1132Vk, th);
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'onReceiveCatching'")
    public static final <E> InterfaceC0727Kp<E> OooO0oo(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk) {
        return interfaceC1132Vk.OooOo0o();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0067, B:27:0x006f, B:28:0x0078), top: B:43:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @com.ninja.engine.InterfaceC0687Ja
    public static final <E> java.lang.Object OooOO0(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC1132Vk<? extends E> r7, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super java.util.List<? extends E>> r8) {
        /*
            boolean r0 = r8 instanceof com.ninja.engine.C2976o0oOo0Oo.OooO0OO
            if (r0 == 0) goto L13
            r0 = r8
            com.ninja.engine.o0oOo0Oo$OooO0OO r0 = (com.ninja.engine.C2976o0oOo0Oo.OooO0OO) r0
            int r1 = r0.OooOoOO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoOO = r1
            goto L18
        L13:
            com.ninja.engine.o0oOo0Oo$OooO0OO r0 = new com.ninja.engine.o0oOo0Oo$OooO0OO
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.OooOoO
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoOO
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r7 = r0.OooOoO0
            com.ninja.engine.o0oOOooo r7 = (com.ninja.engine.InterfaceC2967o0oOOooo) r7
            java.lang.Object r2 = r0.OooOo
            com.ninja.engine.Vk r2 = (com.ninja.engine.InterfaceC1132Vk) r2
            java.lang.Object r4 = r0.OooOo0o
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r0.OooOo0O
            java.util.List r5 = (java.util.List) r5
            com.ninja.engine.C1301an.OooOOO(r8)     // Catch: java.lang.Throwable -> L39
            goto L67
        L39:
            r7 = move-exception
            r8 = r2
            goto L89
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            com.ninja.engine.C1301an.OooOOO(r8)
            java.util.List r8 = com.ninja.engine.C3113o0oooOo0.OooO()
            com.ninja.engine.o0oOOooo r2 = r7.iterator()     // Catch: java.lang.Throwable -> L85
            r4 = r8
            r5 = r4
            r8 = r7
            r7 = r2
        L53:
            r0.OooOo0O = r5     // Catch: java.lang.Throwable -> L83
            r0.OooOo0o = r4     // Catch: java.lang.Throwable -> L83
            r0.OooOo = r8     // Catch: java.lang.Throwable -> L83
            r0.OooOoO0 = r7     // Catch: java.lang.Throwable -> L83
            r0.OooOoOO = r3     // Catch: java.lang.Throwable -> L83
            java.lang.Object r2 = r7.OooO00o(r0)     // Catch: java.lang.Throwable -> L83
            if (r2 != r1) goto L64
            return r1
        L64:
            r6 = r2
            r2 = r8
            r8 = r6
        L67:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L39
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L39
            if (r8 == 0) goto L78
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Throwable -> L39
            r4.add(r8)     // Catch: java.lang.Throwable -> L39
            r8 = r2
            goto L53
        L78:
            com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o     // Catch: java.lang.Throwable -> L39
            r7 = 0
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r2, r7)
            java.util.List r7 = com.ninja.engine.C3113o0oooOo0.OooO00o(r5)
            return r7
        L83:
            r7 = move-exception
            goto L89
        L85:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L89:
            throw r7     // Catch: java.lang.Throwable -> L8a
        L8a:
            r0 = move-exception
            com.ninja.engine.C2973o0oOo0O.OooO0O0(r8, r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2976o0oOo0Oo.OooOO0(com.ninja.engine.Vk, com.ninja.engine.oOo00OOO):java.lang.Object");
    }
}
