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

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r7) {
            this.OooOo = r7;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C5200sz.OooO00o(0, 0, null, this);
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

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r7) {
            this.OooOoO0 = r7;
            this.OooOoO |= Integer.MIN_VALUE;
            return C5200sz.OooO0O0(0, 0, null, this);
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
            public static final /* synthetic */ int[] OooO00o = null;

            static {
                int[] r0 = new int[EnumC5258tz.values().length];
                r0[EnumC5258tz.OooOOoo.ordinal()] = 1;
                r0[EnumC5258tz.OooOo00.ordinal()] = 2;
                OooO00o = r0;
            }
        }

        public OooO0OO(EnumC5258tz r1, long r2, long r4, InterfaceC3787oOo00OOO<? super OooO0OO> r6) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            this.OooOoOO = r4;
            super(2, r6);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r9, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r10) {
            OooO0OO r7 = new OooO0OO(this.OooOoO0, this.OooOoO, this.OooOoOO, r10);
            r7.OooOo = r9;
            return r7;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC0950Ph<? super C1736hE> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO0OO) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r11) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L9;
            if (r1 == 1) goto L6;
            if (r1 == 2) goto L6;
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L6:
            C1301an.OooOOO(r11);
        L20:
            return C1736hE.OooO00o;
        L9:
            C1301an.OooOOO(r11);
            InterfaceC0950Ph r12 = (InterfaceC0950Ph) this.OooOo;
            EnumC5258tz r2 = this.OooOoO0;
            int r3 = OooO00o.OooO00o[r2.ordinal()];
            if (r3 == 1) goto L16;
            if (r3 != 2) goto L20;
            long r4 = this.OooOoO;
            long r6 = this.OooOoOO;
            InterfaceC1157Wp r8 = r12.OooO0oo();
            this.OooOo0o = 2;
            if (C5200sz.OooO00o(r4, r6, r8, this) != r0) goto L20;
            return r0;
        L16:
            long r5 = this.OooOoO;
            long r7 = this.OooOoOO;
            InterfaceC1157Wp r13 = r12.OooO0oo();
            this.OooOo0o = 1;
            if (C5200sz.OooO0O0(r5, r7, r13, this) != r0) goto L20;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(InterfaceC0950Ph<? super C1736hE> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo(r1, r2);
        }
    }

    public static final /* synthetic */ Object OooO00o(long r0, long r2, InterfaceC1157Wp r4, InterfaceC3787oOo00OOO r5) {
        return OooO0OO(r0, r2, r4, r5);
    }

    public static final /* synthetic */ Object OooO0O0(long r0, long r2, InterfaceC1157Wp r4, InterfaceC3787oOo00OOO r5) {
        return OooO0Oo(r0, r2, r4, r5);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007d -> B:14:0x0034). Please report as a decompilation issue!!! */
    public static final Object OooO0OO(long r6, long r8, InterfaceC1157Wp<? super C1736hE> r10, InterfaceC3787oOo00OOO<? super C1736hE> r11) {
        if ((r11 instanceof OooO00o) == false) goto L7;
        OooO00o r0 = (OooO00o) r11;
        int r1 = r0.OooOoO0;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOoO0 = r1 - Integer.MIN_VALUE;
    L8:
        Object r12 = r0.OooOo;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOoO0;
        if (r3 == 0) goto L19;
        if (r3 == 1) goto L18;
        if (r3 == 2) goto L17;
        if (r3 != 3) goto L16;
        r6 = r0.OooOo0O;
        InterfaceC1157Wp<? super C1736hE> r9 = (InterfaceC1157Wp) r0.OooOo0o;
        C1301an.OooOOO(r12);
    L14:
        r10 = r9;
    L22:
        C1736hE r13 = C1736hE.OooO00o;
        r0.OooOo0o = r10;
        r0.OooOo0O = r6;
        r0.OooOoO0 = 2;
        if (r10.OoooOOo(r13, r0) != r2) goto L25;
        return r2;
    L25:
        r9 = r10;
    L26:
        r0.OooOo0o = r9;
        r0.OooOo0O = r6;
        r0.OooOoO0 = 3;
        if (C3492oOO0O00o.OooO0O0(r6, r0) != r2) goto L14;
        return r2;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r6 = r0.OooOo0O;
        r9 = (InterfaceC1157Wp) r0.OooOo0o;
        C1301an.OooOOO(r12);
        goto L26
    L18:
        r6 = r0.OooOo0O;
        r10 = (InterfaceC1157Wp) r0.OooOo0o;
        C1301an.OooOOO(r12);
        goto L22
    L19:
        C1301an.OooOOO(r12);
        r0.OooOo0o = r10;
        r0.OooOo0O = r6;
        r0.OooOoO0 = 1;
        if (C3492oOO0O00o.OooO0O0(r8, r0) != r2) goto L22;
        return r2;
    L7:
        r0 = new OooO00o(r11);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f3 -> B:18:0x0052). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x010c -> B:18:0x0052). Please report as a decompilation issue!!! */
    public static final Object OooO0Oo(long r18, long r20, InterfaceC1157Wp<? super C1736hE> r22, InterfaceC3787oOo00OOO<? super C1736hE> r23) {
        if ((r23 instanceof OooO0O0) == false) goto L7;
        OooO0O0 r1 = (OooO0O0) r23;
        int r2 = r1.OooOoO;
        if ((r2 & Integer.MIN_VALUE) == 0) goto L7;
        r1.OooOoO = r2 - Integer.MIN_VALUE;
    L8:
        Object r0 = r1.OooOoO0;
        Object r3 = C4886ooooOo.OooOO0o();
        int r4 = r1.OooOoO;
        if (r4 == 0) goto L21;
        if (r4 == 1) goto L20;
        if (r4 == 2) goto L19;
        if (r4 == 3) goto L17;
        if (r4 != 4) goto L16;
        long r7 = r1.OooOo0o;
        long r9 = r1.OooOo0O;
        InterfaceC1157Wp r5 = (InterfaceC1157Wp) r1.OooOo;
        C1301an.OooOOO(r0);
    L18:
        long r16 = r7;
        long r8 = r9;
        long r10 = r16;
        InterfaceC1157Wp r6 = r5;
    L30:
        long r11 = r8 + r10;
        C1736hE r12 = C1736hE.OooO00o;
        r1.OooOo = r6;
        r1.OooOo0O = r11;
        r1.OooOo0o = r10;
        r1.OooOoO = 2;
        if (r6.OoooOOo(r12, r1) != r3) goto L33;
        return r3;
    L33:
        r5 = r6;
        r7 = r10;
        r9 = r11;
    L34:
        AbstractC0915OoooO0O r13 = C0912OoooO.OooO0O0();
        if (r13 == null) goto L37;
        long r14 = r13.OooO0O0();
    L38:
        long r15 = C0501Ck.OooOo0O(r9 - r14, 0);
        if (r15 == 0) goto L41;
    L46:
        long r17 = C3827oOoOO00o.OooO0OO(r15);
        r1.OooOo = r5;
        r1.OooOo0O = r9;
        r1.OooOo0o = r7;
        r1.OooOoO = 4;
        if (C3492oOO0O00o.OooO0O0(r17, r1) != r3) goto L18;
        return r3;
    L41:
        if (r7 == 0) goto L46;
        long r19 = r7 - ((r14 - r9) % r7);
        r9 = r14 + r19;
        long r21 = C3827oOoOO00o.OooO0OO(r19);
        r1.OooOo = r5;
        r1.OooOo0O = r9;
        r1.OooOo0o = r7;
        r1.OooOoO = 3;
        if (C3492oOO0O00o.OooO0O0(r21, r1) != r3) goto L18;
        return r3;
    L37:
        r14 = System.nanoTime();
        goto L38
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r7 = r1.OooOo0o;
        r9 = r1.OooOo0O;
        r5 = (InterfaceC1157Wp) r1.OooOo;
        C1301an.OooOOO(r0);
        goto L18
    L19:
        r7 = r1.OooOo0o;
        r9 = r1.OooOo0O;
        r5 = (InterfaceC1157Wp) r1.OooOo;
        C1301an.OooOOO(r0);
        goto L34
    L20:
        r8 = r1.OooOo0o;
        long r24 = r1.OooOo0O;
        InterfaceC1157Wp r25 = (InterfaceC1157Wp) r1.OooOo;
        C1301an.OooOOO(r0);
        r6 = r25;
        long r110 = r24;
    L29:
        r10 = C3827oOoOO00o.OooO0Oo(r110);
        goto L30
    L21:
        C1301an.OooOOO(r0);
        AbstractC0915OoooO0O r26 = C0912OoooO.OooO0O0();
        if (r26 == null) goto L24;
        long r27 = r26.OooO0O0();
    L25:
        long r28 = r27 + C3827oOoOO00o.OooO0Oo(r20);
        r6 = r22;
        r1.OooOo = r6;
        r110 = r18;
        r1.OooOo0O = r110;
        r1.OooOo0o = r28;
        r1.OooOoO = 1;
        if (C3492oOO0O00o.OooO0O0(r20, r1) != r3) goto L28;
        return r3;
    L28:
        r8 = r28;
        goto L29
    L24:
        r27 = System.nanoTime();
    L7:
        r1 = new OooO0O0(r23);
        goto L8
    }

    public static /* synthetic */ InterfaceC1132Vk OooO0o(long r0, long r2, InterfaceC3333oO0OoO r4, EnumC5258tz r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r2 = r0;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = C3750oOOooOo.OooOOoo;
    L9:
        if ((r6 & 8) == 0) goto L12;
        r5 = EnumC5258tz.OooOOoo;
    L12:
        return OooO0o0(r0, r2, r4, r5);
    }

    @InterfaceC1993ka
    @InterfaceC5546yb
    public static final InterfaceC1132Vk<C1736hE> OooO0o0(long r9, long r11, @InterfaceC1993ka InterfaceC3333oO0OoO r13, @InterfaceC1993ka EnumC5258tz r14) {
        if (r9 < 0) goto L11;
        if (r11 < 0) goto L9;
        return C0805Nh.OooO0o0(C4335oo0o0ooO.OooOOoo, C3564oOOO00Oo.OooO0oO().OoooOO0(r13), 0, new OooO0OO(r14, r9, r11, null));
    L9:
        throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + r11 + " ms").toString());
    L11:
        throw new IllegalArgumentException(("Expected non-negative delay, but has " + r9 + " ms").toString());
    }
}
