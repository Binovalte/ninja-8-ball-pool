package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.Vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1132Vk<E> {
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean OooO0OO(Throwable th);

    void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException);

    boolean OooO0oO();

    @InterfaceC1993ka
    InterfaceC0727Kp<E> OooOOo0();

    @InterfaceC1993ka
    InterfaceC0727Kp<C2969o0oOo0<E>> OooOo0();

    @InterfaceC1993ka
    InterfaceC0727Kp<E> OooOo0o();

    @InterfaceC1993ka
    Object OooOoO();

    @InterfaceC0687Ja
    Object OooOoo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C2969o0oOo0<? extends E>> interfaceC3787oOo00OOO);

    @G
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
    Object OooOooO(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO);

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC0661Il(expression = "tryReceive().getOrNull()", imports = {}))
    E Oooo0oO();

    @InterfaceC0687Ja
    Object OoooO00(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO);

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    boolean isEmpty();

    @InterfaceC1993ka
    InterfaceC2967o0oOOooo<E> iterator();

    /* JADX INFO: renamed from: com.ninja.engine.Vk$OooO00o */
    public static final class OooO00o {

        /* JADX INFO: renamed from: com.ninja.engine.Vk$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0075OooO00o implements InterfaceC0727Kp<E> {
            public final /* synthetic */ InterfaceC1132Vk<E> OooOOoo;

            /* JADX INFO: Add missing generic type declarations: [R] */
            /* JADX INFO: renamed from: com.ninja.engine.Vk$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1", f = "Channel.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0076OooO00o<R> extends Zw implements InterfaceC4244oo0OO0oo<C2969o0oOo0<? extends E>, InterfaceC3787oOo00OOO<? super R>, Object> {
                public /* synthetic */ Object OooOo;
                public int OooOo0o;
                public final /* synthetic */ InterfaceC4244oo0OO0oo<E, InterfaceC3787oOo00OOO<? super R>, Object> OooOoO0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0076OooO00o(InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C0076OooO00o> interfaceC3787oOo00OOO) {
                    super(2, interfaceC3787oOo00OOO);
                    this.OooOoO0 = interfaceC4244oo0OO0oo;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                    C0076OooO00o c0076OooO00o = new C0076OooO00o(this.OooOoO0, interfaceC3787oOo00OOO);
                    c0076OooO00o.OooOo = obj;
                    return c0076OooO00o;
                }

                @InterfaceC0687Ja
                public final Object Oooo(@InterfaceC1993ka Object obj, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
                    return ((C0076OooO00o) OooOooo(C2969o0oOo0.OooO0O0(obj), interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                }

                /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.Vk$OooO00o$OooO00o$OooO00o<R> for r3v1 'this'  java.lang.Object
                    	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                    	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                    	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                    	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                    	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                    */
                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @com.ninja.engine.InterfaceC0687Ja
                public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r4) {
                    /*
                        r3 = this;
                        java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                        int r1 = r3.OooOo0o
                        r2 = 1
                        if (r1 == 0) goto L17
                        if (r1 != r2) goto Lf
                        com.ninja.engine.C1301an.OooOOO(r4)
                        goto L37
                    Lf:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r0)
                        throw r4
                    L17:
                        com.ninja.engine.C1301an.OooOOO(r4)
                        java.lang.Object r4 = r3.OooOo
                        com.ninja.engine.o0oOo0 r4 = (com.ninja.engine.C2969o0oOo0) r4
                        java.lang.Object r4 = r4.OooOOOO()
                        java.lang.Throwable r1 = com.ninja.engine.C2969o0oOo0.OooO0o(r4)
                        if (r1 != 0) goto L38
                        com.ninja.engine.oo0OO0oo<E, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r1 = r3.OooOoO0
                        java.lang.Object r4 = com.ninja.engine.C2969o0oOo0.OooO0oo(r4)
                        r3.OooOo0o = r2
                        java.lang.Object r4 = r1.Ooooo00(r4, r3)
                        if (r4 != r0) goto L37
                        return r0
                    L37:
                        return r4
                    L38:
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.InterfaceC1132Vk.OooO00o.C0075OooO00o.C0076OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                public /* bridge */ /* synthetic */ Object Ooooo00(Object obj, Object obj2) {
                    return Oooo(((C2969o0oOo0) obj).OooOOOO(), (InterfaceC3787oOo00OOO) obj2);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0075OooO00o(InterfaceC1132Vk<? extends E> interfaceC1132Vk) {
                this.OooOOoo = interfaceC1132Vk;
            }

            @Override // com.ninja.engine.InterfaceC0727Kp
            @InterfaceC4717oooO0000
            public <R> void OooOooo(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
                this.OooOOoo.OooOo0().OooOooo(interfaceC0787Mp, new C0076OooO00o(interfaceC4244oo0OO0oo, null));
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.Vk$OooO00o$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ReceiveChannel$DefaultImpls", f = "Channel.kt", i = {}, l = {354}, m = "receiveOrNull", n = {}, s = {})
        public static final class OooO0O0<E> extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO00o.OooO(null, this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @G
        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
        public static <E> Object OooO(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO) {
            OooO0O0 oooO0O0;
            Object objOooOoo;
            if (interfaceC3787oOo00OOO instanceof OooO0O0) {
                oooO0O0 = (OooO0O0) interfaceC3787oOo00OOO;
                int i = oooO0O0.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO0O0.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO0O0 = new OooO0O0(interfaceC3787oOo00OOO);
                }
            } else {
                oooO0O0 = new OooO0O0(interfaceC3787oOo00OOO);
            }
            Object obj = oooO0O0.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO0O0.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                oooO0O0.OooOo0o = 1;
                objOooOoo = interfaceC1132Vk.OooOoo(oooO0O0);
                if (objOooOoo == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
                objOooOoo = ((C2969o0oOo0) obj).OooOOOO();
            }
            return C2969o0oOo0.OooO0oo(objOooOoo);
        }

        public static /* synthetic */ void OooO0O0(InterfaceC1132Vk interfaceC1132Vk, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            interfaceC1132Vk.OooO0Oo(cancellationException);
        }

        public static /* synthetic */ boolean OooO0OO(InterfaceC1132Vk interfaceC1132Vk, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return interfaceC1132Vk.OooO0OO(th);
        }

        @InterfaceC1993ka
        public static <E> InterfaceC0727Kp<E> OooO0Oo(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk) {
            return new C0075OooO00o(interfaceC1132Vk);
        }

        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC0661Il(expression = "tryReceive().getOrNull()", imports = {}))
        public static <E> E OooO0oo(@InterfaceC1993ka InterfaceC1132Vk<? extends E> interfaceC1132Vk) throws Throwable {
            Object objOooOoO = interfaceC1132Vk.OooOoO();
            if (C2969o0oOo0.OooOOO0(objOooOoO)) {
                return (E) C2969o0oOo0.OooO(objOooOoO);
            }
            Throwable thOooO0o = C2969o0oOo0.OooO0o(objOooOoO);
            if (thOooO0o == null) {
                return null;
            }
            throw Qu.OooOOOo(thOooO0o);
        }

        @InterfaceC3872oOoOo0O
        public static /* synthetic */ void OooO0o() {
        }

        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in favor of onReceiveCatching extension", replaceWith = @InterfaceC0661Il(expression = "onReceiveCatching", imports = {}))
        public static /* synthetic */ void OooO0o0() {
        }

        @InterfaceC3872oOoOo0O
        public static /* synthetic */ void OooO0oO() {
        }
    }
}
