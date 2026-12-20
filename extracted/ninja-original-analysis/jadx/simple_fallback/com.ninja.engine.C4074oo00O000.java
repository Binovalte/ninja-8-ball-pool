package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oo00O000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4074oo00O000 {

    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO */
    public static final class OooO implements InterfaceC4066oo000oO<Long> {
        public final /* synthetic */ long[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8", f = "Builders.kt", i = {0, 0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d15", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public int OooOoOO;
            public int OooOoo0;

            public OooO00o(OooO r1, InterfaceC3787oOo00OOO r2) {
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

        public OooO(long[] r1) {
            this.OooOOoo = r1;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0062). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super Long> r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r9) {
            if ((r9 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r9;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r10 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            int r11 = r0.OooOoo0;
            int r4 = r0.OooOoOO;
            long[] r5 = (long[]) r0.OooOoO;
            InterfaceC4070oo000oo0 r6 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r10);
            InterfaceC4070oo000oo0 r12 = r6;
        L19:
            r4 = r4 + 1;
        L15:
            if (r4 >= r11) goto L21;
            Long r7 = C2971o0oOo000.OooO0oO(r5[r4]);
            r0.OooOoO0 = r12;
            r0.OooOoO = r5;
            r0.OooOoOO = r4;
            r0.OooOoo0 = r11;
            r0.OooOo0o = 1;
            if (r12.OooO0Oo(r7, r0) != r2) goto L19;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r10);
            long[] r13 = this.OooOOoo;
            int r14 = r13.length;
            r5 = r13;
            r12 = r8;
            r11 = r14;
            r4 = 0;
        L7:
            r0 = new OooO00o(this, r9);
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO00o */
    public static final class OooO00o implements InterfaceC4066oo000oO<Long> {
        public final /* synthetic */ OOOOO0O OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d19"}, s = {"L$0"})
        public static final class C0114OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO00o OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public C0114OooO00o(OooO00o r1, InterfaceC3787oOo00OOO r2) {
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

        public OooO00o(OOOOO0O r1) {
            this.OooOOoo = r1;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super Long> r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r9) {
            if ((r9 instanceof C0114OooO00o) == false) goto L7;
            C0114OooO00o r0 = (C0114OooO00o) r9;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r10 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            Iterator<Long> r11 = (Iterator) r0.OooOoO;
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r10);
            InterfaceC4070oo000oo0 r12 = r4;
        L16:
            if (r11.hasNext() == false) goto L21;
            Long r5 = C2971o0oOo000.OooO0oO(((oOOO0O00) r11).OooO0O0());
            r0.OooOoO0 = r12;
            r0.OooOoO = r11;
            r0.OooOo0o = 1;
            if (r12.OooO0Oo(r5, r0) != r2) goto L16;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r10);
            Iterator<Long> r13 = this.OooOOoo.iterator();
            r12 = r8;
            r11 = r13;
        L7:
            r0 = new C0114OooO00o(this, r9);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0O0 */
    public static final class OooO0O0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4236oo0OO00o OooOOoo;

        public OooO0O0(InterfaceC4236oo0OO00o r1) {
            this.OooOOoo = r1;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r2, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            Object r4 = r2.OooO0Oo((Object) this.OooOOoo.OooOO0O(), r3);
            if (r4 != C4886ooooOo.OooOO0o()) goto L6;
            return r4;
        L6:
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0OO */
    public static final class OooO0OO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0OO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2", f = "Builders.kt", i = {}, l = {113, 113}, m = "collect", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0OO OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO0;

            public OooO00o(OooO0OO r1, InterfaceC3787oOo00OOO r2) {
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

        public OooO0OO(InterfaceC4234oo0OO00 r1) {
            this.OooOOoo = r1;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r7;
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
        L23:
            return C1736hE.OooO00o;
        L14:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L15:
            r6 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r8);
        L19:
            r0.OooOoO0 = null;
            r0.OooOo0o = 2;
            if (r6.OooO0Oo(r8, r0) != r2) goto L23;
            return r2;
        L16:
            C1301an.OooOOO(r8);
            InterfaceC4234oo0OO00 r9 = this.OooOOoo;
            r0.OooOoO0 = r6;
            r0.OooOo0o = 1;
            C4631ooOoO000.OooO0o0(6);
            r8 = r9.OooOoO(r0);
            C4631ooOoO000.OooO0o0(7);
            if (r8 != r2) goto L19;
            return r2;
        L7:
            r0 = new OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4075OooO0Oo<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Iterable OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0Oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d3"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4075OooO0Oo OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(C4075OooO0Oo r1, InterfaceC3787oOo00OOO r2) {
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

        public C4075OooO0Oo(Iterable r1) {
            this.OooOOoo = r1;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r7;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r8 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            Iterator<T> r9 = (Iterator) r0.OooOoO;
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r10 = r4;
        L16:
            if (r9.hasNext() == false) goto L21;
            T r5 = r9.next();
            r0.OooOoO0 = r10;
            r0.OooOoO = r9;
            r0.OooOo0o = 1;
            if (r10.OooO0Oo(r5, r0) != r2) goto L16;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r8);
            Iterator<T> r11 = this.OooOOoo.iterator();
            r10 = r6;
            r9 = r11;
        L7:
            r0 = new OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0o */
    public static final class OooO0o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC1367bq OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0o$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d7"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooO0o OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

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

        public OooO0o(InterfaceC1367bq r1) {
            this.OooOOoo = r1;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r7;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r8 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            Iterator<T> r9 = (Iterator) r0.OooOoO;
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r10 = r4;
        L16:
            if (r9.hasNext() == false) goto L21;
            T r5 = r9.next();
            r0.OooOoO0 = r10;
            r0.OooOoO = r9;
            r0.OooOo0o = 1;
            if (r10.OooO0Oo(r5, r0) != r2) goto L16;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r8);
            Iterator<T> r11 = this.OooOOoo.iterator();
            r10 = r6;
            r9 = r11;
        L7:
            r0 = new OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0o0, reason: case insensitive filesystem */
    public static final class C4076OooO0o0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Iterator OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0o0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d5"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4076OooO0o0 OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(C4076OooO0o0 r1, InterfaceC3787oOo00OOO r2) {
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

        public C4076OooO0o0(Iterator r1) {
            this.OooOOoo = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r7;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r8 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            Iterator r9 = (Iterator) r0.OooOoO;
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r10 = r4;
        L16:
            if (r9.hasNext() == false) goto L21;
            Object r5 = r9.next();
            r0.OooOoO0 = r10;
            r0.OooOoO = r9;
            r0.OooOo0o = 1;
            if (r10.OooO0Oo(r5, r0) != r2) goto L16;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r8);
            r10 = r6;
            r9 = this.OooOOoo;
        L7:
            r0 = new OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0oO, reason: case insensitive filesystem */
    public static final class C4077OooO0oO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Object[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0oO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6", f = "Builders.kt", i = {0, 0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d11", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4077OooO0oO OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public int OooOoOO;
            public int OooOoo0;

            public OooO00o(C4077OooO0oO r1, InterfaceC3787oOo00OOO r2) {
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

        public C4077OooO0oO(Object[] r1) {
            this.OooOOoo = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4, types: [com.ninja.engine.oo000oo0, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r8v8 */
        /* JADX WARN: Type inference failed for: r8v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005b -> B:19:0x005e). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r8) {
            if ((r8 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r8;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r9 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            int r10 = r0.OooOoo0;
            int r4 = r0.OooOoOO;
            Object[] r5 = (Object[]) r0.OooOoO;
            InterfaceC4070oo000oo0 r6 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r9);
            ?? r11 = r6;
        L19:
            r4 = r4 + 1;
            ?? r12 = r11;
        L15:
            if (r4 >= r10) goto L21;
            Object r13 = r5[r4];
            r0.OooOoO0 = r12;
            r0.OooOoO = r5;
            r0.OooOoOO = r4;
            r0.OooOoo0 = r10;
            r0.OooOo0o = 1;
            Object r14 = r12.OooO0Oo(r13, r0);
            r11 = r12;
            if (r14 != r2) goto L19;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r9);
            Object[] r15 = this.OooOOoo;
            int r16 = r15.length;
            r5 = r15;
            r12 = r7;
            r10 = r16;
            r4 = 0;
        L7:
            r0 = new OooO00o(this, r8);
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0oo, reason: case insensitive filesystem */
    public static final class C4078OooO0oo implements InterfaceC4066oo000oO<Integer> {
        public final /* synthetic */ int[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7", f = "Builders.kt", i = {0, 0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d13", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ C4078OooO0oo OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public int OooOoOO;
            public int OooOoo0;

            public OooO00o(C4078OooO0oo r1, InterfaceC3787oOo00OOO r2) {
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

        public C4078OooO0oo(int[] r1) {
            this.OooOOoo = r1;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0062). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super Integer> r7, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r8) {
            if ((r8 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r8;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r9 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            int r10 = r0.OooOoo0;
            int r4 = r0.OooOoOO;
            int[] r5 = (int[]) r0.OooOoO;
            InterfaceC4070oo000oo0 r6 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r9);
            InterfaceC4070oo000oo0 r11 = r6;
        L19:
            r4 = r4 + 1;
        L15:
            if (r4 >= r10) goto L21;
            Integer r12 = C2971o0oOo000.OooO0o(r5[r4]);
            r0.OooOoO0 = r11;
            r0.OooOoO = r5;
            r0.OooOoOO = r4;
            r0.OooOoo0 = r10;
            r0.OooOo0o = 1;
            if (r11.OooO0Oo(r12, r0) != r2) goto L19;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r9);
            int[] r13 = this.OooOOoo;
            int r14 = r13.length;
            r5 = r13;
            r11 = r7;
            r10 = r14;
            r4 = 0;
        L7:
            r0 = new OooO00o(this, r8);
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0 */
    public static final class OooOO0 implements InterfaceC4066oo000oO<Integer> {
        public final /* synthetic */ C4661ooOoOoo OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d17"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooOO0 OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(OooOO0 r1, InterfaceC3787oOo00OOO r2) {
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

        public OooOO0(C4661ooOoOoo r1) {
            this.OooOOoo = r1;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super Integer> r6, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r7) {
            if ((r7 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r7;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r8 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            Iterator<Integer> r9 = (Iterator) r0.OooOoO;
            InterfaceC4070oo000oo0 r4 = (InterfaceC4070oo000oo0) r0.OooOoO0;
            C1301an.OooOOO(r8);
            InterfaceC4070oo000oo0 r10 = r4;
        L16:
            if (r9.hasNext() == false) goto L21;
            Integer r5 = C2971o0oOo000.OooO0o(((AbstractC4652ooOoOOoO) r9).OooO0O0());
            r0.OooOoO0 = r10;
            r0.OooOoO = r9;
            r0.OooOo0o = 1;
            if (r10.OooO0Oo(r5, r0) != r2) goto L16;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r8);
            Iterator<Integer> r11 = this.OooOOoo.iterator();
            r10 = r6;
            r9 = r11;
        L7:
            r0 = new OooO00o(this, r7);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0O */
    public static final class OooOO0O<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Object[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0O$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", f = "Builders.kt", i = {0, 0}, l = {114}, m = "collect", n = {"this", "$this$flowOf_u24lambda_u2d8"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public final /* synthetic */ OooOO0O OooOo;
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public int OooOoOO;
            public int OooOoo0;

            public OooO00o(OooOO0O r1, InterfaceC3787oOo00OOO r2) {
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

        public OooOO0O(Object[] r1) {
            this.OooOOoo = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v4 */
        /* JADX WARN: Type inference failed for: r9v5, types: [com.ninja.engine.oo000oo0, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference failed for: r9v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005d -> B:19:0x0060). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r8, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r9) {
            if ((r9 instanceof OooO00o) == false) goto L7;
            OooO00o r0 = (OooO00o) r9;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r10 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            int r11 = r0.OooOoo0;
            int r4 = r0.OooOoOO;
            InterfaceC4070oo000oo0 r5 = (InterfaceC4070oo000oo0) r0.OooOoO;
            OooOO0O<T> r6 = (OooOO0O) r0.OooOoO0;
            C1301an.OooOOO(r10);
            ?? r12 = r5;
        L19:
            r4 = r4 + 1;
            ?? r13 = r12;
        L15:
            if (r4 >= r11) goto L21;
            Object r7 = r6.OooOOoo[r4];
            r0.OooOoO0 = r6;
            r0.OooOoO = r13;
            r0.OooOoOO = r4;
            r0.OooOoo0 = r11;
            r0.OooOo0o = 1;
            Object r14 = r13.OooO0Oo(r7, r0);
            r12 = r13;
            if (r14 != r2) goto L19;
            return r2;
        L21:
            return C1736hE.OooO00o;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r10);
            int r15 = this.OooOOoo.length;
            r4 = 0;
            r6 = this;
            r13 = r8;
            r11 = r15;
        L7:
            r0 = new OooO00o(this, r9);
            goto L8
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0o, reason: case insensitive filesystem */
    public static final class C4079OooOO0o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Object OooOOoo;

        public C4079OooOO0o(Object r1) {
            this.OooOOoo = r1;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r2, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r3) {
            Object r4 = r2.OooO0Oo((Object) this.OooOOoo, r3);
            if (r4 != C4886ooooOo.OooOO0o()) goto L6;
            return r4;
        L6:
            return C1736hE.OooO00o;
        }
    }

    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<Long> OooO(@InterfaceC1993ka long[] r1) {
        return new OooO(r1);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> r1) {
        return new OooO0O0(r1);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0O0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> r1) {
        return new OooO0OO(r1);
    }

    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<Integer> OooO0OO(@InterfaceC1993ka C4661ooOoOoo r1) {
        return new OooOO0(r1);
    }

    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<Long> OooO0Oo(@InterfaceC1993ka OOOOO0O r1) {
        return new OooO00o(r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o(@InterfaceC1993ka Iterable<? extends T> r1) {
        return new C4075OooO0Oo(r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        return new OooO0o(r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka Iterator<? extends T> r1) {
        return new C4076OooO0o0(r1);
    }

    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<Integer> OooO0oo(@InterfaceC1993ka int[] r1) {
        return new C4078OooO0oo(r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOO0(@InterfaceC1993ka T[] r1) {
        return new C4077OooO0oO(r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOO0O(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r8) {
        InterfaceC3333oO0OoO r2 = null;
        int r3 = 0;
        EnumC2803o0Oo0oOo r4 = null;
        return new C2879o0o000Oo(r8, r2, r3, r4, 14, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOO0o(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r8) {
        InterfaceC3333oO0OoO r2 = null;
        int r3 = 0;
        EnumC2803o0Oo0oOo r4 = null;
        return new C2962o0oOOoOO(r8, r2, r3, r4, 14, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOO(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r1) {
        return new C1302ao(r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOO0() {
        return C3752oOOooOoO.OooOOoo;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOOO(T r1) {
        return new C4079OooOO0o(r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOOo(@InterfaceC1993ka T... r1) {
        return new OooOO0O(r1);
    }
}
