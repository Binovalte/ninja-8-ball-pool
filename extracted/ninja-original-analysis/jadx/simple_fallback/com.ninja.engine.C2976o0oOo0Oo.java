package com.ninja.engine;

import java.util.List;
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

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOoO0 = r2;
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

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOoO0 = r2;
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

        public OooO0OO(InterfaceC3787oOo00OOO<? super OooO0OO> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOoO = r2;
            this.OooOoOO |= Integer.MIN_VALUE;
            return C2973o0oOo0O.Oooooo0(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "Deprecated in the favour of 'receiveCatching'", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
    public static final <E> Object OooO(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> r1) {
        return r0.OooOooO(r1);
    }

    @InterfaceC5299ui
    public static final void OooO00o(@InterfaceC1993ka InterfaceC1132Vk<?> r2, @InterfaceC0687Ja Throwable r3) {
        CancellationException r0 = null;
        if (r3 != null) goto L5;
    L9:
        r2.OooO0Oo(r0);
        return;
    L5:
        if ((r3 instanceof CancellationException) == false) goto L7;
        r0 = (CancellationException) r3;
    L7:
        if (r0 != null) goto L9;
        r0 = C3842oOoOOO0o.OooO00o("Channel was consumed, consumer had failed", r3);
        goto L9
    }

    @InterfaceC5546yb
    public static final <E, R> R OooO0O0(@InterfaceC1993ka InterfaceC2792o0Oo0OOO<E> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC1132Vk<? extends E>, ? extends R> r3) {
        InterfaceC1132Vk<E> r4 = r2.Oooo0o0();
        R r5 = r3.OooOoO(r4);     // Catch: Throwable -> L6
        C4631ooOoO000.OooO0Oo(1);
        InterfaceC1132Vk.OooO00o.OooO0O0(r4, null, 1, null);
        C4631ooOoO000.OooO0OO(1);
        return r5;
    L6:
        th = move-exception;
        C4631ooOoO000.OooO0Oo(1);
        InterfaceC1132Vk.OooO00o.OooO0O0(r4, null, 1, null);
        C4631ooOoO000.OooO0OO(1);
        throw th;
    }

    public static final <E, R> R OooO0OO(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC1132Vk<? extends E>, ? extends R> r3) {
        R r4 = r3.OooOoO(r2);     // Catch: Throwable -> L6
        C4631ooOoO000.OooO0Oo(1);
        C2973o0oOo0O.OooO0O0(r2, null);
        C4631ooOoO000.OooO0OO(1);
        return r4;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        C4631ooOoO000.OooO0Oo(1);
        C2973o0oOo0O.OooO0O0(r2, th);
        C4631ooOoO000.OooO0OO(1);
        throw th;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0061 -> B:14:0x0038). Please report as a decompilation issue!!! */
    @InterfaceC5546yb
    @InterfaceC0687Ja
    public static final <E> Object OooO0Oo(@InterfaceC1993ka InterfaceC2792o0Oo0OOO<E> r6, @InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r8) {
        if ((r8 instanceof OooO0O0) == false) goto L7;
        OooO0O0 r0 = (OooO0O0) r8;
        int r1 = r0.OooOoO;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOoO = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.OooOoO0;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOoO;
        if (r3 == 0) goto L19;
        if (r3 != 1) goto L18;
        InterfaceC2967o0oOOooo r10 = (InterfaceC2967o0oOOooo) r0.OooOo;
        InterfaceC1132Vk<E> r11 = (InterfaceC1132Vk) r0.OooOo0o;
        InterfaceC4234oo0OO00<? super E, C1736hE> r4 = (InterfaceC4234oo0OO00) r0.OooOo0O;
        C1301an.OooOOO(r9);     // Catch: Throwable -> L15
        OooO0O0 r5 = r0;
        InterfaceC1132Vk<E> r12 = r11;
        r7 = r4;
    L14:
        OooO0O0 r13 = r5;
    L29:
        Throwable th = th;
        r11 = r12;
    L38:
        C4631ooOoO000.OooO0Oo(1);
        InterfaceC1132Vk.OooO00o.OooO0O0(r11, null, 1, null);
        C4631ooOoO000.OooO0OO(1);
        throw th;
    L27:
        if (((Boolean) r9).booleanValue() == false) goto L31;
        r7.OooOoO((Object) r10.next());     // Catch: Throwable -> L29
        InterfaceC1132Vk<E> r14 = r12;
        r0 = r13;
    L40:
        r0.OooOo0O = r7;     // Catch: Throwable -> L34
        r0.OooOo0o = r14;     // Catch: Throwable -> L34
        r0.OooOo = r10;     // Catch: Throwable -> L34
        r0.OooOoO = 1;     // Catch: Throwable -> L34
        Object r15 = r10.OooO00o(r0);     // Catch: Throwable -> L34
        if (r15 != r2) goto L25;
        return r2;
    L25:
        r5 = r0;
        r12 = r14;
        r9 = r15;
    L34:
        th = th;
        r11 = r14;
        goto L38
    L31:
        C1736hE r16 = C1736hE.OooO00o;     // Catch: Throwable -> L29
        C4631ooOoO000.OooO0Oo(1);
        InterfaceC1132Vk.OooO00o.OooO0O0(r12, null, 1, null);
        C4631ooOoO000.OooO0OO(1);
        return r16;
    L15:
        th = th;
        goto L38
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        C1301an.OooOOO(r9);
        InterfaceC1132Vk<E> r17 = r6.Oooo0o0();
        r14 = r17;
        r10 = r17.iterator();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        r11 = r17;
        th = th;
    L7:
        r0 = new OooO0O0(r8);
        goto L8
    }

    @InterfaceC5546yb
    public static final <E> Object OooO0o(InterfaceC2792o0Oo0OOO<E> r3, InterfaceC4234oo0OO00<? super E, C1736hE> r4, InterfaceC3787oOo00OOO<? super C1736hE> r5) {
        InterfaceC1132Vk<E> r6 = r3.Oooo0o0();
        InterfaceC2967o0oOOooo<E> r1 = r6.iterator();     // Catch: Throwable -> L7
    L4:
        C4631ooOoO000.OooO0o0(3);     // Catch: Throwable -> L7
        C4631ooOoO000.OooO0o0(0);     // Catch: Throwable -> L7
        Object r2 = r1.OooO00o(null);     // Catch: Throwable -> L7
        C4631ooOoO000.OooO0o0(1);     // Catch: Throwable -> L7
        if (((Boolean) r2).booleanValue() == false) goto L9;
        r4.OooOoO(r1.next());     // Catch: Throwable -> L7
        goto L4
    L9:
        C1736hE r7 = C1736hE.OooO00o;     // Catch: Throwable -> L7
        C4631ooOoO000.OooO0Oo(1);
        InterfaceC1132Vk.OooO00o.OooO0O0(r6, null, 1, null);
        C4631ooOoO000.OooO0OO(1);
        return r7;
    L7:
        th = move-exception;
        C4631ooOoO000.OooO0Oo(1);
        InterfaceC1132Vk.OooO00o.OooO0O0(r6, null, 1, null);
        C4631ooOoO000.OooO0OO(1);
        throw th;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @InterfaceC0687Ja
    public static final <E> Object OooO0o0(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
        if ((r7 instanceof OooO00o) == false) goto L7;
        OooO00o r0 = (OooO00o) r7;
        int r1 = r0.OooOoO;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOoO = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.OooOoO0;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOoO;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        InterfaceC2967o0oOOooo r9 = (InterfaceC2967o0oOOooo) r0.OooOo;
        InterfaceC1132Vk<? extends E> r10 = (InterfaceC1132Vk) r0.OooOo0o;
        InterfaceC4234oo0OO00<? super E, C1736hE> r4 = (InterfaceC4234oo0OO00) r0.OooOo0O;
        C1301an.OooOOO(r8);     // Catch: Throwable -> L14
    L26:
        if (((Boolean) r8).booleanValue() == false) goto L28;
        r4.OooOoO((Object) r9.next());     // Catch: Throwable -> L14
        InterfaceC4234oo0OO00<? super E, C1736hE> r11 = r4;
    L21:
        r0.OooOo0O = r11;     // Catch: Throwable -> L14
        r0.OooOo0o = r10;     // Catch: Throwable -> L14
        r0.OooOo = r9;     // Catch: Throwable -> L14
        r0.OooOoO = 1;     // Catch: Throwable -> L14
        Object r12 = r9.OooO00o(r0);     // Catch: Throwable -> L14
        if (r12 != r2) goto L24;
        return r2;
    L24:
        r4 = r11;
        r8 = r12;
        goto L26
    L28:
        C1736hE r13 = C1736hE.OooO00o;     // Catch: Throwable -> L14
        C4631ooOoO000.OooO0Oo(1);
        C2973o0oOo0O.OooO0O0(r10, null);
        C4631ooOoO000.OooO0OO(1);
        return r13;
    L14:
        Throwable th = th;
    L41:
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        C4631ooOoO000.OooO0Oo(1);
        C2973o0oOo0O.OooO0O0(r10, th);
        C4631ooOoO000.OooO0OO(1);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        C1301an.OooOOO(r8);
        r10 = r5;
        r9 = r5.iterator();     // Catch: Throwable -> L31
        r11 = r6;
    L31:
        th = move-exception;
        r10 = r5;
        th = th;
    L7:
        r0 = new OooO00o(r7);
        goto L8
    }

    public static final <E> Object OooO0oO(InterfaceC1132Vk<? extends E> r3, InterfaceC4234oo0OO00<? super E, C1736hE> r4, InterfaceC3787oOo00OOO<? super C1736hE> r5) {
        InterfaceC2967o0oOOooo<? extends E> r0 = r3.iterator();     // Catch: Throwable -> L7
    L4:
        C4631ooOoO000.OooO0o0(3);     // Catch: Throwable -> L7
        C4631ooOoO000.OooO0o0(0);     // Catch: Throwable -> L7
        Object r2 = r0.OooO00o(null);     // Catch: Throwable -> L7
        C4631ooOoO000.OooO0o0(1);     // Catch: Throwable -> L7
        if (((Boolean) r2).booleanValue() == false) goto L9;
        r4.OooOoO(r0.next());     // Catch: Throwable -> L7
        goto L4
    L9:
        C1736hE r6 = C1736hE.OooO00o;     // Catch: Throwable -> L7
        C4631ooOoO000.OooO0Oo(1);
        C2973o0oOo0O.OooO0O0(r3, null);
        C4631ooOoO000.OooO0OO(1);
        return r6;
    L7:
        th = move-exception;
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        C4631ooOoO000.OooO0Oo(1);
        C2973o0oOo0O.OooO0O0(r3, th);
        C4631ooOoO000.OooO0OO(1);
        throw th;
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "Deprecated in the favour of 'onReceiveCatching'")
    public static final <E> InterfaceC0727Kp<E> OooO0oo(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r0) {
        return r0.OooOo0o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    @InterfaceC0687Ja
    public static final <E> Object OooOO0(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super List<? extends E>> r8) {
        if ((r8 instanceof OooO0OO) == false) goto L7;
        OooO0OO r0 = (OooO0OO) r8;
        int r1 = r0.OooOoOO;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOoOO = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.OooOoO;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOoOO;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        InterfaceC2967o0oOOooo r10 = (InterfaceC2967o0oOOooo) r0.OooOoO0;
        InterfaceC1132Vk<? extends E> r4 = (InterfaceC1132Vk) r0.OooOo;
        List r5 = (List) r0.OooOo0o;
        List r6 = (List) r0.OooOo0O;
        C1301an.OooOOO(r9);     // Catch: Throwable -> L14
        ?? r11 = r5;
        List r12 = r6;
    L26:
        if (((Boolean) r9).booleanValue() == false) goto L28;
        r11.add(r10.next());     // Catch: Throwable -> L14
        InterfaceC1132Vk<? extends E> r13 = r4;
        ?? r14 = r11;
        List r15 = r12;
    L39:
        r0.OooOo0O = r15;     // Catch: Throwable -> L31
        r0.OooOo0o = r14;     // Catch: Throwable -> L31
        r0.OooOo = r13;     // Catch: Throwable -> L31
        r0.OooOoO0 = r10;     // Catch: Throwable -> L31
        r0.OooOoOO = 1;     // Catch: Throwable -> L31
        Object r16 = r10.OooO00o(r0);     // Catch: Throwable -> L31
        if (r16 != r2) goto L24;
        return r2;
    L24:
        r4 = r13;
        r9 = r16;
        r11 = r14;
        r12 = r15;
    L31:
        Throwable th = th;
    L45:
        throw th;     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        C2973o0oOo0O.OooO0O0(r13, th);
        throw th;
    L28:
        C1736hE r17 = C1736hE.OooO00o;     // Catch: Throwable -> L14
        C2973o0oOo0O.OooO0O0(r4, null);
        return C3113o0oooOo0.OooO00o(r12);
    L14:
        th = th;
        r13 = r4;
        goto L45
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        C1301an.OooOOO(r9);
        List r18 = C3113o0oooOo0.OooO();
        List r19 = r18;
        r15 = r19;
        r13 = r7;
        r10 = r7.iterator();     // Catch: Throwable -> L33
        r14 = r19;
    L33:
        th = move-exception;
        r13 = r7;
        th = th;
    L7:
        r0 = new OooO0OO(r8);
        goto L8
    }
}
