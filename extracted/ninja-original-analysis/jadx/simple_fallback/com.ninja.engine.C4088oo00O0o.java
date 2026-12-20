package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4088oo00O0o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0}, l = {113, 114}, m = "collect", n = {"this", "$this$catch_u24lambda_u2d0"}, s = {"L$0", "L$1"})
        public static final class C0119OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO00o OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public C0119OooO00o(OooO00o r1, InterfaceC3787oOo00OOO r2) {
                this.OooOo = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0O = r2;
                this.OooOo0o |= Integer.MIN_VALUE;
                return this.OooOo.OooO00o(null, this);
            }
        }

        public OooO00o(InterfaceC4066oo000oO r1, InterfaceC4245oo0OOO00 r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof C0119OooO00o) == false) goto L7;
            C0119OooO00o r0 = (C0119OooO00o) r7;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r8 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L16;
            if (r3 == 1) goto L15;
            if (r3 != 2) goto L14;
            C1301an.OooOOO(r8);
        L26:
            return C1736hE.OooO00o;
        L14:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L15:
            r6 = (InterfaceC4070oo000oo0) r0.OooOoO;
            OooO00o<T> r4 = (OooO00o) r0.OooOoO0;
            C1301an.OooOOO(r8);
        L20:
            Throwable r9 = (Throwable) r8;
            if (r9 == null) goto L26;
            InterfaceC4245oo0OOO00 r5 = r4.OooOo00;
            r0.OooOoO0 = null;
            r0.OooOoO = null;
            r0.OooOo0o = 2;
            C4631ooOoO000.OooO0o0(6);
            Object r10 = r5.OooOo0o(r6, r9, r0);
            C4631ooOoO000.OooO0o0(7);
            if (r10 != r2) goto L26;
            return r2;
        L16:
            C1301an.OooOOO(r8);
            InterfaceC4066oo000oO r11 = this.OooOOoo;
            r0.OooOoO0 = this;
            r0.OooOoO = r6;
            r0.OooOo0o = 1;
            r8 = C4081oo00O00o.OooOo0O(r11, r6, r0);
            if (r8 != r2) goto L19;
            return r2;
        L19:
            r4 = this;
        L7:
            r0 = new C0119OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", i = {0}, l = {156}, m = "catchImpl", n = {"fromDownstream"}, s = {"L$0"})
    public static final class OooO0O0<T> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> r1) {
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOo0o = r2;
            this.OooOo |= Integer.MIN_VALUE;
            return C4081oo00O00o.OooOo0O(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0OO */
    public static final class OooO0OO<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOOoo;
        public final /* synthetic */ C1702gl.C1706OooO0oo<Throwable> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0OO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", i = {0}, l = {158}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0OO<T> OooOo;
            public Object OooOo0O;
            public /* synthetic */ Object OooOo0o;
            public int OooOoO0;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(OooO0OO<? super T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
                this.OooOo = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0o = r2;
                this.OooOoO0 |= Integer.MIN_VALUE;
                return this.OooOo.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4070oo000oo0<? super T> r1, C1702gl.C1706OooO0oo<Throwable> r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r6) {
            if ((r6 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r6;
            int r1 = r0.OooOoO0;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOoO0 = r1 - Integer.MIN_VALUE;
        L8:
            Object r7 = r0.OooOo0o;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOoO0;
            if (r3 == 0) goto L18;
            if (r3 != 1) goto L17;
            OooO0OO<T> r8 = (OooO0OO) r0.OooOo0O;
            C1301an.OooOOO(r7);     // Catch: Throwable -> L14
        L23:
            return C1736hE.OooO00o;
        L14:
            th = move-exception;
            r6 = (T) th;
        L26:
            T r9 = (T) r6;
            r8.OooOo00.OooOOoo = r9;
            throw ((Throwable) r6);
        L17:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L18:
            C1301an.OooOOO(r7);
            InterfaceC4070oo000oo0<T> r10 = this.OooOOoo;     // Catch: Throwable -> L24
            r0.OooOo0O = this;     // Catch: Throwable -> L24
            r0.OooOoO0 = 1;     // Catch: Throwable -> L24
            if (r10.OooO0Oo(r5, r0) != r2) goto L23;
            return r2;
        L24:
            th = move-exception;
            r6 = (T) th;
            r8 = this;
        L7:
            r0 = new OooO00o(this, r6);
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$1", f = "Errors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4089OooO0Oo extends Zw implements InterfaceC4244oo0OO0oo<Throwable, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
        public int OooOo0o;

        public C4089OooO0Oo(InterfaceC3787oOo00OOO<? super C4089OooO0Oo> r2) {
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r1, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r2) {
            return new C4089OooO0Oo(r2);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka Throwable r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> r2) {
            return ((C4089OooO0Oo) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            C4886ooooOo.OooOO0o();
            if (this.OooOo0o != 0) goto L7;
            C1301an.OooOOO(r2);
            return C2971o0oOo000.OooO00o(true);
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Throwable r1, InterfaceC3787oOo00OOO<? super Boolean> r2) {
            return Oooo(r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0o */
    public static final class OooO0o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0o$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {AbstractC2704o0OO0o00.o0000OoO, 119}, m = "collect", n = {"this", "$this$retryWhen_u24lambda_u2d2", "attempt", "shallRetry", "this", "$this$retryWhen_u24lambda_u2d2", "cause", "attempt"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0o OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public Object OooOoOO;
            public int OooOoo;
            public long OooOoo0;

            public OooO00o(OooO0o r1, InterfaceC3787oOo00OOO r2) {
                this.OooOo = r1;
                super(r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0O = r2;
                this.OooOo0o |= Integer.MIN_VALUE;
                return this.OooOo.OooO00o(null, this);
            }
        }

        public OooO0o(InterfaceC4066oo000oO r1, InterfaceC4247oo0OOOo r2) {
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x0099). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a8 -> B:32:0x00a9). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r12, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r13) {
            if ((r13 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r13;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r14 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L16;
            if (r3 == 1) goto L15;
            if (r3 != 2) goto L14;
            long r5 = r0.OooOoo0;
            Throwable r15 = (Throwable) r0.OooOoOO;
            InterfaceC4070oo000oo0<? super T> r4 = (InterfaceC4070oo000oo0) r0.OooOoO;
            OooO0o<T> r7 = (OooO0o) r0.OooOoO0;
            C1301an.OooOOO(r14);
        L28:
            if (((Boolean) r14).booleanValue() == false) goto L30;
            r5 = r5 + 1;
            OooO0o<T> r16 = r7;
            int r17 = 1;
        L32:
            if (r17 == 0) goto L34;
            r12 = r4;
        L17:
            InterfaceC4066oo000oO r6 = r16.OooOOoo;
            r0.OooOoO0 = r16;
            r0.OooOoO = r12;
            r0.OooOoOO = null;
            r0.OooOoo0 = r5;
            r0.OooOoo = 0;
            r0.OooOo0o = 1;
            Object r8 = C4081oo00O00o.OooOo0O(r6, r12, r0);
            if (r8 != r2) goto L20;
            return r2;
        L20:
            r7 = r16;
            r14 = r8;
            r4 = r12;
            r17 = 0;
        L21:
            Throwable r18 = (Throwable) r14;
            if (r18 == null) goto L31;
            InterfaceC4247oo0OOOo r19 = r7.OooOo00;
            Long r9 = C2971o0oOo000.OooO0oO(r5);
            r0.OooOoO0 = r7;
            r0.OooOoO = r4;
            r0.OooOoOO = r18;
            r0.OooOoo0 = r5;
            r0.OooOo0o = 2;
            C4631ooOoO000.OooO0o0(6);
            Object r110 = r19.Oooo0o0(r4, r18, r9, r0);
            C4631ooOoO000.OooO0o0(7);
            if (r110 != r2) goto L26;
            return r2;
        L26:
            r14 = r110;
            r15 = r18;
            goto L28
        L31:
            r16 = r7;
            goto L32
        L34:
            return C1736hE.OooO00o;
        L30:
            throw r15;
        L14:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L15:
            r17 = r0.OooOoo;
            r5 = r0.OooOoo0;
            r4 = (InterfaceC4070oo000oo0) r0.OooOoO;
            r7 = (OooO0o) r0.OooOoO0;
            C1301an.OooOOO(r14);
            goto L21
        L16:
            C1301an.OooOOO(r14);
            r5 = 0;
            r16 = this;
        L7:
            r0 = new OooO00o(this, r13);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O0o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", f = "Errors.kt", i = {}, l = {androidx.constraintlayout.widget.OooO0o.o000OoOo}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4090OooO0o0<T> extends Zw implements InterfaceC4247oo0OOOo<InterfaceC4070oo000oo0<? super T>, Throwable, Long, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ long OooOoO;
        public /* synthetic */ long OooOoO0;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Throwable, InterfaceC3787oOo00OOO<? super Boolean>, Object> OooOoOO;

        /* JADX WARN: Multi-variable type inference failed */
        public C4090OooO0o0(long r1, InterfaceC4244oo0OO0oo<? super Throwable, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r3, InterfaceC3787oOo00OOO<? super C4090OooO0o0> r4) {
            this.OooOoO = r1;
            this.OooOoOO = r3;
            super(4, r4);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r4, @InterfaceC1993ka Throwable r5, long r6, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> r8) {
            C4090OooO0o0 r7 = new C4090OooO0o0(this.OooOoO, this.OooOoOO, r8);
            r7.OooOo = r5;
            r7.OooOoO0 = r6;
            return r7.Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r8) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            boolean r2 = true;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            C1301an.OooOOO(r8);
        L14:
            if (((Boolean) r8).booleanValue() == true) goto L18;
        L16:
            r2 = false;
        L18:
            return C2971o0oOo000.OooO00o(r2);
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            C1301an.OooOOO(r8);
            Throwable r9 = (Throwable) this.OooOo;
            if (this.OooOoO0 >= this.OooOoO) goto L16;
            InterfaceC4244oo0OO0oo<Throwable, InterfaceC3787oOo00OOO<? super Boolean>, Object> r3 = this.OooOoOO;
            this.OooOo0o = 1;
            r8 = r3.Ooooo00(r9, this);
            if (r8 != r0) goto L14;
            return r0;
        }

        @Override // com.ninja.engine.InterfaceC4247oo0OOOo
        public /* bridge */ /* synthetic */ Object Oooo0o0(Object r7, Throwable r8, Long r9, InterfaceC3787oOo00OOO<? super Boolean> r10) {
            return Oooo((InterfaceC4070oo000oo0) r7, r8, r9.longValue(), r10);
        }
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r2) {
        return new OooO00o(r1, r2);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r4, @InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super Throwable> r6) {
        if ((r6 instanceof OooO0O0) == false) goto L7;
        OooO0O0 r0 = (OooO0O0) r6;
        int r1 = r0.OooOo;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOo = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.OooOo0o;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOo;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        C1702gl.C1706OooO0oo r8 = (C1702gl.C1706OooO0oo) r0.OooOo0O;
        C1301an.OooOOO(r7);     // Catch: Throwable -> L14
        return null;
    L14:
        th = th;
    L26:
        Throwable r9 = (Throwable) r8.OooOOoo;
        if (OooO0Oo(th, r9) == false) goto L29;
    L38:
        throw th;
    L29:
        if (OooO0OO(th, r0.OooO()) == true) goto L38;
        if (r9 != null) goto L33;
        return th;
    L33:
        if ((th instanceof CancellationException) == false) goto L36;
        C3835oOoOOO.OooO00o(r9, th);
        throw r9;
    L36:
        C3835oOoOOO.OooO00o(th, r9);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        C1301an.OooOOO(r7);
        C1702gl.C1706OooO0oo r10 = new C1702gl.C1706OooO0oo();
        InterfaceC4070oo000oo0<? super Object> r11 = new OooO0OO(r5, r10);     // Catch: Throwable -> L24
        r0.OooOo0O = r10;     // Catch: Throwable -> L24
        r0.OooOo = 1;     // Catch: Throwable -> L24
        if (r4.OooO00o(r11, r0) != r2) goto L22;
        return r2;
    L22:
        return null;
    L24:
        th = th;
        r8 = r10;
    L7:
        r0 = new OooO0O0(r6);
        goto L8
    }

    public static final boolean OooO0OO(Throwable r1, InterfaceC3333oO0OoO r2) {
        InterfaceC4709oooO r3 = (InterfaceC4709oooO) r2.OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isCancelled() == true) goto L8;
        return false;
    L8:
        return OooO0Oo(r1, r3.OoooO0O());
    }

    public static final boolean OooO0Oo(Throwable r0, Throwable r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (C4897ooooo0.OooO0oO(r1, r0) == false) goto L6;
        return true;
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooO0o(InterfaceC4066oo000oO r0, long r1, InterfaceC4244oo0OO0oo r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = Long.MAX_VALUE;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r3 = new C4089OooO0Oo(null);
    L9:
        return C4081oo00O00o.o000O00O(r0, r1, r3);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r3, long r4, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Throwable, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r6) {
        if (r4 <= 0) goto L7;
        return C4081oo00O00o.o000O0Oo(r3, new C4090OooO0o0(r4, r6, null));
    L7:
        throw new IllegalArgumentException(("Expected positive amount of retries, but had " + r4).toString());
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> r1, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super Long, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> r2) {
        return new OooO0o(r1, r2);
    }
}
