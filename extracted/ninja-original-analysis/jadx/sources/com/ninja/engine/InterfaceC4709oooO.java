package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4709oooO extends InterfaceC3333oO0OoO.OooO0O0 {

    @InterfaceC1993ka
    public static final OooO0O0 OooOO0O = OooO0O0.OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.oooO$OooO0O0 */
    public static final class OooO0O0 implements InterfaceC3333oO0OoO.OooO0OO<InterfaceC4709oooO> {
        public static final /* synthetic */ OooO0O0 OooOOoo = new OooO0O0();
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean OooO0OO(Throwable th);

    void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException);

    boolean OooO0o0();

    boolean OooOOO0();

    @InterfaceC1993ka
    InterfaceC1367bq<InterfaceC4709oooO> OooOoOO();

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    oOOO0OO0 Oooo0O0(boolean z, boolean z2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00);

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    CancellationException OoooO0O();

    @InterfaceC1993ka
    oOOO0OO0 OoooOo0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00);

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    InterfaceC4709oooO OooooOo(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO);

    @InterfaceC0687Ja
    Object Oooooo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    boolean isCancelled();

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    InterfaceC3030o0oo00O o00o0O(@InterfaceC1993ka InterfaceC3033o0oo00Oo interfaceC3033o0oo00Oo);

    @InterfaceC1993ka
    InterfaceC0702Jp o0Oo0oo();

    boolean start();

    /* JADX INFO: renamed from: com.ninja.engine.oooO$OooO00o */
    public static final class OooO00o {
        public static /* synthetic */ void OooO0O0(InterfaceC4709oooO interfaceC4709oooO, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            interfaceC4709oooO.OooO0Oo(cancellationException);
        }

        public static /* synthetic */ boolean OooO0OO(InterfaceC4709oooO interfaceC4709oooO, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return interfaceC4709oooO.OooO0OO(th);
        }

        public static <R> R OooO0Oo(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
            return (R) InterfaceC3333oO0OoO.OooO0O0.OooO00o.OooO00o(interfaceC4709oooO, r, interfaceC4244oo0OO0oo);
        }

        public static /* synthetic */ oOOO0OO0 OooO0o(InterfaceC4709oooO interfaceC4709oooO, boolean z, boolean z2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return interfaceC4709oooO.Oooo0O0(z, z2, interfaceC4234oo0OO00);
        }

        @InterfaceC0687Ja
        public static <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0o0(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
            return (E) InterfaceC3333oO0OoO.OooO0O0.OooO00o.OooO0O0(interfaceC4709oooO, oooO0OO);
        }

        @InterfaceC1993ka
        public static InterfaceC3333oO0OoO OooO0oO(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
            return InterfaceC3333oO0OoO.OooO0O0.OooO00o.OooO0OO(interfaceC4709oooO, oooO0OO);
        }

        @InterfaceC1993ka
        public static InterfaceC3333oO0OoO OooO0oo(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
            return InterfaceC3333oO0OoO.OooO0O0.OooO00o.OooO0Oo(interfaceC4709oooO, interfaceC3333oO0OoO);
        }

        @InterfaceC1993ka
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        public static InterfaceC4709oooO OooO(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, @InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO2) {
            return interfaceC4709oooO2;
        }
    }
}
