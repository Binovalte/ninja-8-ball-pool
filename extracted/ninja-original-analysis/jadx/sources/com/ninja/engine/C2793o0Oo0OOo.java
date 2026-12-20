package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2793o0Oo0OOo {

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOo$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ InterfaceC1132Vk<E> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC1132Vk<? extends E> interfaceC1132Vk) {
            super(1);
            this.OooOo00 = interfaceC1132Vk;
        }

        public final void OooO0OO(@InterfaceC0687Ja Throwable th) {
            C2973o0oOo0O.OooO0O0(this.OooOo00, th);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC1132Vk<? extends E> interfaceC1132Vk, InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC1132Vk;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0OO oooO0OO = new OooO0OO(this.OooOoO, interfaceC3787oOo00OOO);
            oooO0OO.OooOoO0 = obj;
            return oooO0OO;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super E> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0OO) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0048 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0049  */
        /* JADX WARN: Code duplicated, block: B:18:0x0054  */
        /* JADX WARN: Code duplicated, block: B:20:0x0064 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0065  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0062 -> B:7:0x0019). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r6.OooOo
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r6.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r4 = r6.OooOoO0
                com.ninja.engine.Ph r4 = (com.ninja.engine.InterfaceC0950Ph) r4
                com.ninja.engine.C1301an.OooOOO(r7)
            L19:
                r7 = r4
                goto L3c
            L1b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L23:
                java.lang.Object r1 = r6.OooOo0o
                com.ninja.engine.o0oOOooo r1 = (com.ninja.engine.InterfaceC2967o0oOOooo) r1
                java.lang.Object r4 = r6.OooOoO0
                com.ninja.engine.Ph r4 = (com.ninja.engine.InterfaceC0950Ph) r4
                com.ninja.engine.C1301an.OooOOO(r7)
                goto L4c
            L2f:
                com.ninja.engine.C1301an.OooOOO(r7)
                java.lang.Object r7 = r6.OooOoO0
                com.ninja.engine.Ph r7 = (com.ninja.engine.InterfaceC0950Ph) r7
                com.ninja.engine.Vk<E> r1 = r6.OooOoO
                com.ninja.engine.o0oOOooo r1 = r1.iterator()
            L3c:
                r6.OooOoO0 = r7
                r6.OooOo0o = r1
                r6.OooOo = r3
                java.lang.Object r4 = r1.OooO00o(r6)
                if (r4 != r0) goto L49
                return r0
            L49:
                r5 = r4
                r4 = r7
                r7 = r5
            L4c:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L65
                java.lang.Object r7 = r1.next()
                r6.OooOoO0 = r4
                r6.OooOo0o = r1
                r6.OooOo = r2
                java.lang.Object r7 = r4.OoooOOo(r7, r6)
                if (r7 != r0) goto L19
                return r0
            L65:
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2793o0Oo0OOo.OooO0OO.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    @InterfaceC1993ka
    @InterfaceC5546yb
    public static final <E> InterfaceC2792o0Oo0OOO<E> OooO00o(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC3371oO0o0OO0 enumC3371oO0o0OO0, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super E>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO0o0 = C3344oO0Ooo0.OooO0o0(interfaceC3366oO0o0O0, interfaceC3333oO0OoO);
        InterfaceC2792o0Oo0OOO interfaceC2792o0Oo0OOOOooO00o = C3003o0oOo0o0.OooO00o(i);
        C3017o0oOoo00 o00O0oO = enumC3371oO0o0OO0.OooO0o() ? new O00O0oO(interfaceC3333oO0OoOOooO0o0, interfaceC2792o0Oo0OOOOooO00o, interfaceC4244oo0OO0oo) : new C3017o0oOoo00(interfaceC3333oO0OoOOooO0o0, interfaceC2792o0Oo0OOOOooO00o, true);
        if (interfaceC4234oo0OO00 != null) {
            ((C4779oooOOO0O) o00O0oO).OoooOo0(interfaceC4234oo0OO00);
        }
        ((AbstractC0884OooOo0o) o00O0oO).o000Oo0O(enumC3371oO0o0OO0, o00O0oO, interfaceC4244oo0OO0oo);
        return (InterfaceC2792o0Oo0OOO<E>) o00O0oO;
    }

    @InterfaceC1993ka
    @InterfaceC5546yb
    public static final <E> InterfaceC2792o0Oo0OOO<E> OooO0O0(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, int i, @InterfaceC1993ka EnumC3371oO0o0OO0 enumC3371oO0o0OO0) {
        return OooO0OO(C3368oO0o0O0O.OooOOO0(C3368oO0o0O0O.OooOOO0(C4335oo0o0ooO.OooOOoo, C3564oOOO00Oo.OooO0oO()), new OooO00o(InterfaceC3347oO0OooO.OooOO0)), null, i, enumC3371oO0o0OO0, new OooO0O0(interfaceC1132Vk), new OooO0OO(interfaceC1132Vk, null), 1, null);
    }

    public static /* synthetic */ InterfaceC2792o0Oo0OOO OooO0OO(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC3371oO0o0OO0 enumC3371oO0o0OO0, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        InterfaceC3333oO0OoO interfaceC3333oO0OoO2 = interfaceC3333oO0OoO;
        int i3 = (i2 & 2) != 0 ? 1 : i;
        if ((i2 & 4) != 0) {
            enumC3371oO0o0OO0 = EnumC3371oO0o0OO0.LAZY;
        }
        EnumC3371oO0o0OO0 enumC3371oO0o0OO1 = enumC3371oO0o0OO0;
        if ((i2 & 8) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return OooO00o(interfaceC3366oO0o0O0, interfaceC3333oO0OoO2, i3, enumC3371oO0o0OO1, interfaceC4234oo0OO00, interfaceC4244oo0OO0oo);
    }

    public static /* synthetic */ InterfaceC2792o0Oo0OOO OooO0Oo(InterfaceC1132Vk interfaceC1132Vk, int i, EnumC3371oO0o0OO0 enumC3371oO0o0OO0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        if ((i2 & 2) != 0) {
            enumC3371oO0o0OO0 = EnumC3371oO0o0OO0.LAZY;
        }
        return OooO0O0(interfaceC1132Vk, i, enumC3371oO0o0OO0);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOo$OooO00o */
    public static final class OooO00o extends OooOo implements InterfaceC3347oO0OooO {
        public OooO00o(InterfaceC3347oO0OooO.OooO0O0 oooO0O0) {
            super(oooO0O0);
        }

        @Override // com.ninja.engine.InterfaceC3347oO0OooO
        public void OoooOOO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Throwable th) {
        }
    }
}
