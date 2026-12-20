package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.sz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5200sz {

    /* JADX INFO: renamed from: com.ninja.engine.sz$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 1, 1, 2, 2}, l = {106, AbstractC2443o00OoO0o.Oooo0o0, AbstractC2443o00OoO0o.Oooo0o}, m = "fixedDelayTicker", n = {"channel", "delayMillis", "channel", "delayMillis", "channel", "delayMillis"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public long OooOo0O;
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
            return C5200sz.OooO0OO(0L, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sz$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {84, 88, 94, 96}, m = "fixedPeriodTicker", n = {"channel", "delayMillis", "deadline", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
    public static final class OooO0O0 extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public long OooOo0O;
        public long OooOo0o;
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
            return C5200sz.OooO0Oo(0L, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sz$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", f = "TickerChannels.kt", i = {}, l = {72, 73}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0OO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super C1736hE>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ long OooOoO;
        public final /* synthetic */ EnumC5258tz OooOoO0;
        public final /* synthetic */ long OooOoOO;

        /* JADX INFO: renamed from: com.ninja.engine.sz$OooO0OO$OooO00o */
        public /* synthetic */ class OooO00o {
            public static final /* synthetic */ int[] OooO00o;

            static {
                int[] iArr = new int[EnumC5258tz.values().length];
                iArr[EnumC5258tz.FIXED_PERIOD.ordinal()] = 1;
                iArr[EnumC5258tz.FIXED_DELAY.ordinal()] = 2;
                OooO00o = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(EnumC5258tz enumC5258tz, long j, long j2, InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = enumC5258tz;
            this.OooOoO = j;
            this.OooOoOO = j2;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0OO oooO0OO = new OooO0OO(this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            oooO0OO.OooOo = obj;
            return oooO0OO;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super C1736hE> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0OO) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC0950Ph interfaceC0950Ph = (InterfaceC0950Ph) this.OooOo;
                int i2 = OooO00o.OooO00o[this.OooOoO0.ordinal()];
                if (i2 == 1) {
                    long j = this.OooOoO;
                    long j2 = this.OooOoOO;
                    InterfaceC1157Wp interfaceC1157WpOooO0oo = interfaceC0950Ph.OooO0oo();
                    this.OooOo0o = 1;
                    if (C5200sz.OooO0Oo(j, j2, interfaceC1157WpOooO0oo, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else if (i2 == 2) {
                    long j3 = this.OooOoO;
                    long j4 = this.OooOoOO;
                    InterfaceC1157Wp interfaceC1157WpOooO0oo2 = interfaceC0950Ph.OooO0oo();
                    this.OooOo0o = 2;
                    if (C5200sz.OooO0OO(j3, j4, interfaceC1157WpOooO0oo2, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007d -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object OooO0OO(long r6, long r8, com.ninja.engine.InterfaceC1157Wp<? super com.ninja.engine.C1736hE> r10, com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r11) {
        /*
            boolean r0 = r11 instanceof com.ninja.engine.C5200sz.OooO00o
            if (r0 == 0) goto L13
            r0 = r11
            com.ninja.engine.sz$OooO00o r0 = (com.ninja.engine.C5200sz.OooO00o) r0
            int r1 = r0.OooOoO0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooOoO0 = r1
            goto L18
        L13:
            com.ninja.engine.sz$OooO00o r0 = new com.ninja.engine.sz$OooO00o
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.OooOo
            java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
            int r2 = r0.OooOoO0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L53
            if (r2 == r5) goto L48
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            long r6 = r0.OooOo0O
            java.lang.Object r8 = r0.OooOo0o
            com.ninja.engine.Wp r8 = (com.ninja.engine.InterfaceC1157Wp) r8
            com.ninja.engine.C1301an.OooOOO(r11)
        L34:
            r10 = r8
            goto L63
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            long r6 = r0.OooOo0O
            java.lang.Object r8 = r0.OooOo0o
            com.ninja.engine.Wp r8 = (com.ninja.engine.InterfaceC1157Wp) r8
            com.ninja.engine.C1301an.OooOOO(r11)
            goto L73
        L48:
            long r6 = r0.OooOo0O
            java.lang.Object r8 = r0.OooOo0o
            r10 = r8
            com.ninja.engine.Wp r10 = (com.ninja.engine.InterfaceC1157Wp) r10
            com.ninja.engine.C1301an.OooOOO(r11)
            goto L63
        L53:
            com.ninja.engine.C1301an.OooOOO(r11)
            r0.OooOo0o = r10
            r0.OooOo0O = r6
            r0.OooOoO0 = r5
            java.lang.Object r8 = com.ninja.engine.C3492oOO0O00o.OooO0O0(r8, r0)
            if (r8 != r1) goto L63
            return r1
        L63:
            com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o
            r0.OooOo0o = r10
            r0.OooOo0O = r6
            r0.OooOoO0 = r4
            java.lang.Object r8 = r10.OoooOOo(r8, r0)
            if (r8 != r1) goto L72
            return r1
        L72:
            r8 = r10
        L73:
            r0.OooOo0o = r8
            r0.OooOo0O = r6
            r0.OooOoO0 = r3
            java.lang.Object r9 = com.ninja.engine.C3492oOO0O00o.OooO0O0(r6, r0)
            if (r9 != r1) goto L34
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C5200sz.OooO0OO(long, long, com.ninja.engine.Wp, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f3 -> B:18:0x0052). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x010c -> B:18:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:33:0x00b6
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object OooO0Oo(long r18, long r20, com.ninja.engine.InterfaceC1157Wp<? super com.ninja.engine.C1736hE> r22, com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r23) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C5200sz.OooO0Oo(long, long, com.ninja.engine.Wp, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    public static /* synthetic */ InterfaceC1132Vk OooO0o(long j, long j2, InterfaceC3333oO0OoO interfaceC3333oO0OoO, EnumC5258tz enumC5258tz, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        if ((i & 4) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        if ((i & 8) != 0) {
            enumC5258tz = EnumC5258tz.FIXED_PERIOD;
        }
        return OooO0o0(j, j2, interfaceC3333oO0OoO, enumC5258tz);
    }

    @InterfaceC1993ka
    @InterfaceC5546yb
    public static final InterfaceC1132Vk<C1736hE> OooO0o0(long j, long j2, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka EnumC5258tz enumC5258tz) {
        if (j < 0) {
            throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
        }
        if (j2 >= 0) {
            return C0805Nh.OooO0o0(C4335oo0o0ooO.OooOOoo, C3564oOOO00Oo.OooO0oO().OoooOO0(interfaceC3333oO0OoO), 0, new OooO0OO(enumC5258tz, j, j2, null));
        }
        throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j2 + " ms").toString());
    }
}
