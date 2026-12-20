package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2793o0Oo0OOo {

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOo$OooO00o */
    public static final class OooO00o extends OooOo implements InterfaceC3347oO0OooO {
        public OooO00o(InterfaceC3347oO0OooO.OooO0O0 r1) {
            super(r1);
        }

        @Override // com.ninja.engine.InterfaceC3347oO0OooO
        public void OoooOOO(@InterfaceC1993ka InterfaceC3333oO0OoO r1, @InterfaceC1993ka Throwable r2) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOo$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ InterfaceC1132Vk<E> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC1132Vk<? extends E> r1) {
            this.OooOo00 = r1;
            super(1);
        }

        public final void OooO0OO(@InterfaceC0687Ja Throwable r2) {
            C2973o0oOo0O.OooO0O0(this.OooOo00, r2);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable r1) {
            OooO0OO(r1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOo$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$2", f = "Broadcast.kt", i = {0, 1}, l = {53, 54}, m = "invokeSuspend", n = {"$this$broadcast", "$this$broadcast"}, s = {"L$0", "L$0"})
    public static final class OooO0OO<E> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super E>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0o;
        public final /* synthetic */ InterfaceC1132Vk<E> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC1132Vk<? extends E> r1, InterfaceC3787oOo00OOO<? super OooO0OO> r2) {
            this.OooOoO = r1;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
            OooO0OO r0 = new OooO0OO(this.OooOoO, r4);
            r0.OooOoO0 = r3;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC0950Ph<? super E> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooO0OO) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0062 -> B:7:0x0019). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r7) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo;
            if (r1 == 0) goto L11;
            if (r1 == 1) goto L10;
            if (r1 != 2) goto L9;
            InterfaceC2967o0oOOooo<E> r2 = (InterfaceC2967o0oOOooo) this.OooOo0o;
            InterfaceC0950Ph r4 = (InterfaceC0950Ph) this.OooOoO0;
            C1301an.OooOOO(r7);
        L7:
            InterfaceC0950Ph r8 = r4;
        L12:
            this.OooOoO0 = r8;
            this.OooOo0o = r2;
            this.OooOo = 1;
            Object r5 = r2.OooO00o(this);
            if (r5 != r0) goto L15;
            return r0;
        L15:
            r4 = r8;
            r7 = r5;
        L17:
            if (((Boolean) r7).booleanValue() == false) goto L22;
            E r9 = r2.next();
            this.OooOoO0 = r4;
            this.OooOo0o = r2;
            this.OooOo = 2;
            if (r4.OoooOOo(r9, this) != r0) goto L7;
            return r0;
        L22:
            return C1736hE.OooO00o;
        L9:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            r2 = (InterfaceC2967o0oOOooo) this.OooOo0o;
            r4 = (InterfaceC0950Ph) this.OooOoO0;
            C1301an.OooOOO(r7);
            goto L17
        L11:
            C1301an.OooOOO(r7);
            r8 = (InterfaceC0950Ph) this.OooOoO0;
            r2 = this.OooOoO.iterator();
            goto L12
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo((InterfaceC0950Ph) r1, r2);
        }
    }

    @InterfaceC1993ka
    @InterfaceC5546yb
    public static final <E> InterfaceC2792o0Oo0OOO<E> OooO00o(@InterfaceC1993ka InterfaceC3366oO0o0O0 r1, @InterfaceC1993ka InterfaceC3333oO0OoO r2, int r3, @InterfaceC1993ka EnumC3371oO0o0OO0 r4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> r5, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super E>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> r6) {
        InterfaceC3333oO0OoO r7 = C3344oO0Ooo0.OooO0o0(r1, r2);
        InterfaceC2792o0Oo0OOO r8 = C3003o0oOo0o0.OooO00o(r3);
        if (r4.OooO0o() == false) goto L5;
        C3017o0oOoo00 r9 = new O00O0oO(r7, r8, r6);
    L6:
        if (r5 == null) goto L8;
        ((C4779oooOOO0O) r9).OoooOo0(r5);
    L8:
        ((AbstractC0884OooOo0o) r9).o000Oo0O(r4, r9, r6);
        return (InterfaceC2792o0Oo0OOO<E>) r9;
    L5:
        r9 = new C3017o0oOoo00(r7, r8, true);
        goto L6
    }

    @InterfaceC1993ka
    @InterfaceC5546yb
    public static final <E> InterfaceC2792o0Oo0OOO<E> OooO0O0(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r11, int r12, @InterfaceC1993ka EnumC3371oO0o0OO0 r13) {
        return OooO0OO(C3368oO0o0O0O.OooOOO0(C3368oO0o0O0O.OooOOO0(C4335oo0o0ooO.OooOOoo, C3564oOOO00Oo.OooO0oO()), new OooO00o(InterfaceC3347oO0OooO.OooOO0)), null, r12, r13, new OooO0O0(r11), new OooO0OO(r11, null), 1, null);
    }

    public static /* synthetic */ InterfaceC2792o0Oo0OOO OooO0OO(InterfaceC3366oO0o0O0 r6, InterfaceC3333oO0OoO r7, int r8, EnumC3371oO0o0OO0 r9, InterfaceC4234oo0OO00 r10, InterfaceC4244oo0OO0oo r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L5;
        r7 = C3750oOOooOo.OooOOoo;
    L5:
        InterfaceC3333oO0OoO r1 = r7;
        if ((r12 & 2) == 0) goto L8;
        int r2 = 1;
    L10:
        if ((r12 & 4) == 0) goto L12;
        r9 = EnumC3371oO0o0OO0.OooOo00;
    L12:
        EnumC3371oO0o0OO0 r3 = r9;
        if ((r12 & 8) == 0) goto L16;
        r10 = null;
    L16:
        return OooO00o(r6, r1, r2, r3, r10, r11);
    L8:
        r2 = r8;
        goto L10
    }

    public static /* synthetic */ InterfaceC2792o0Oo0OOO OooO0Oo(InterfaceC1132Vk r0, int r1, EnumC3371oO0o0OO0 r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 1;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = EnumC3371oO0o0OO0.OooOo00;
    L9:
        return OooO0O0(r0, r1, r2);
    }
}
