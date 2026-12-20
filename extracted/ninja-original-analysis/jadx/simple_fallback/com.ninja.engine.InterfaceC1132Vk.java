package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.Vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1132Vk<E> {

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

                /* JADX WARN: Multi-variable type inference failed */
                public C0076OooO00o(InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r1, InterfaceC3787oOo00OOO<? super C0076OooO00o> r2) {
                    this.OooOoO0 = r1;
                    super(2, r2);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                    C0076OooO00o r0 = new C0076OooO00o(this.OooOoO0, r4);
                    r0.OooOo = r3;
                    return r0;
                }

                @InterfaceC0687Ja
                public final Object Oooo(@InterfaceC1993ka Object r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super R> r2) {
                    return ((C0076OooO00o) OooOooo(C2969o0oOo0.OooO0O0(r1), r2)).Oooo00O(C1736hE.OooO00o);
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
                    java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o();
                    int r1 = r3.OooOo0o;
                    if (r1 == 0) goto L8;
                    if (r1 != 1) goto L6;
                    com.ninja.engine.C1301an.OooOOO(r4);
                L13:
                    return r4;
                L6:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw r4;
                L8:
                    com.ninja.engine.C1301an.OooOOO(r4);
                    java.lang.Object r4 = r3.OooOo;
                    com.ninja.engine.C2969o0oOo0 r4 = (com.ninja.engine.C2969o0oOo0) r4;
                    java.lang.Object r4 = r4.OooOOOO();
                    java.lang.Throwable r1 = com.ninja.engine.C2969o0oOo0.OooO0o(r4);
                    if (r1 != null) goto L14;
                    com.ninja.engine.InterfaceC4244oo0OO0oo<E, com.ninja.engine.InterfaceC3787oOo00OOO<? super R>, java.lang.Object> r1 = r3.OooOoO0;
                    java.lang.Object r4 = com.ninja.engine.C2969o0oOo0.OooO0oo(r4);
                    r3.OooOo0o = 1;
                    E r4 = (E) r4;
                    java.lang.Object r3 = (com.ninja.engine.InterfaceC3787oOo00OOO<? super R>) r3;
                    r4 = r1.Ooooo00(r4, r3);
                    if (r4 != r0) goto L13;
                    return r0;
                L14:
                    throw r1;
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, Object r2) {
                    return Oooo(((C2969o0oOo0) r1).OooOOOO(), (InterfaceC3787oOo00OOO) r2);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0075OooO00o(InterfaceC1132Vk<? extends E> r1) {
                this.OooOOoo = r1;
            }

            @Override // com.ninja.engine.InterfaceC0727Kp
            @InterfaceC4717oooO0000
            public <R> void OooOooo(@InterfaceC1993ka InterfaceC0787Mp<? super R> r4, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r5) {
                this.OooOOoo.OooOo0().OooOooo(r4, new C0076OooO00o(r5, null));
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.Vk$OooO00o$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ReceiveChannel$DefaultImpls", f = "Channel.kt", i = {}, l = {354}, m = "receiveOrNull", n = {}, s = {})
        public static final class OooO0O0<E> extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> r1) {
                super(r1);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r2) {
                this.OooOo0O = r2;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO00o.OooO(null, this);
            }
        }

        @G
        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
        public static <E> Object OooO(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> r5) {
            if ((r5 instanceof OooO0O0) == false) goto L7;
            OooO0O0 r0 = (OooO0O0) r5;
            int r1 = r0.OooOo0o;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.OooOo0o = r1 - Integer.MIN_VALUE;
        L8:
            Object r6 = r0.OooOo0O;
            Object r2 = C4886ooooOo.OooOO0o();
            int r3 = r0.OooOo0o;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            C1301an.OooOOO(r6);
            Object r7 = ((C2969o0oOo0) r6).OooOOOO();
        L18:
            return C2969o0oOo0.OooO0oo(r7);
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            C1301an.OooOOO(r6);
            r0.OooOo0o = 1;
            r7 = r4.OooOoo(r0);
            if (r7 != r2) goto L18;
            return r2;
        L7:
            r0 = new OooO0O0(r5);
            goto L8
        }

        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo0, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
        public static /* synthetic */ void OooO00o(InterfaceC1132Vk r1) {
            r1.OooO0Oo(null);
        }

        public static /* synthetic */ void OooO0O0(InterfaceC1132Vk r0, CancellationException r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.OooO0Oo(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }

        public static /* synthetic */ boolean OooO0OO(InterfaceC1132Vk r0, Throwable r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L7;
            r1 = null;
        L7:
            return r0.OooO0OO(r1);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }

        @InterfaceC1993ka
        public static <E> InterfaceC0727Kp<E> OooO0Oo(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r1) {
            return new C0075OooO00o(r1);
        }

        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC0661Il(expression = "tryReceive().getOrNull()", imports = {}))
        public static <E> E OooO0oo(@InterfaceC1993ka InterfaceC1132Vk<? extends E> r1) {
            Object r2 = r1.OooOoO();
            if (C2969o0oOo0.OooOOO0(r2) == true) goto L5;
            Throwable r3 = C2969o0oOo0.OooO0o(r2);
            if (r3 != null) goto L11;
            return null;
        L11:
            throw Qu.OooOOOo(r3);
        L5:
            return (E) C2969o0oOo0.OooO(r2);
        }

        @InterfaceC3872oOoOo0O
        public static /* synthetic */ void OooO0o() {
        }

        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "Deprecated in favor of onReceiveCatching extension", replaceWith = @InterfaceC0661Il(expression = "onReceiveCatching", imports = {}))
        public static /* synthetic */ void OooO0o0() {
        }

        @InterfaceC3872oOoOo0O
        public static /* synthetic */ void OooO0oO() {
        }
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo0, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean OooO0OO(Throwable r1);

    void OooO0Oo(@InterfaceC0687Ja CancellationException r1);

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
    Object OooOoo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C2969o0oOo0<? extends E>> r1);

    @G
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
    Object OooOooO(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> r1);

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC0661Il(expression = "tryReceive().getOrNull()", imports = {}))
    E Oooo0oO();

    @InterfaceC0687Ja
    Object OoooO00(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> r1);

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo0, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    boolean isEmpty();

    @InterfaceC1993ka
    InterfaceC2967o0oOOooo<E> iterator();
}
