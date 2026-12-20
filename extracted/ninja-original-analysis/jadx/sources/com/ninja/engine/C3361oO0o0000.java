package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3361oO0o0000 {

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0000$OooO00o */
    public static final class OooO00o extends OooOo implements InterfaceC3347oO0OooO {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3333oO0OoO, Throwable, C1736hE> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4244oo0OO0oo<? super InterfaceC3333oO0OoO, ? super Throwable, C1736hE> interfaceC4244oo0OO0oo, InterfaceC3347oO0OooO.OooO0O0 oooO0O0) {
            super(oooO0O0);
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC3347oO0OooO
        public void OoooOOO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Throwable th) {
            this.OooOo00.Ooooo00(interfaceC3333oO0OoO, th);
        }
    }

    @InterfaceC1993ka
    public static final InterfaceC3347oO0OooO OooO00o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3333oO0OoO, ? super Throwable, C1736hE> interfaceC4244oo0OO0oo) {
        return new OooO00o(interfaceC4244oo0OO0oo, InterfaceC3347oO0OooO.OooOO0);
    }

    @InterfaceC4717oooO0000
    public static final void OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Throwable th) {
        try {
            InterfaceC3347oO0OooO interfaceC3347oO0OooO = (InterfaceC3347oO0OooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC3347oO0OooO.OooOO0);
            if (interfaceC3347oO0OooO != null) {
                interfaceC3347oO0OooO.OoooOOO(interfaceC3333oO0OoO, th);
            } else {
                C3351oO0Oooo.OooO00o(interfaceC3333oO0OoO, th);
            }
        } catch (Throwable th2) {
            C3351oO0Oooo.OooO00o(interfaceC3333oO0OoO, OooO0OO(th, th2));
        }
    }

    @InterfaceC1993ka
    public static final Throwable OooO0OO(@InterfaceC1993ka Throwable th, @InterfaceC1993ka Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        C3844oOoOOOO0.OooO00o(runtimeException, th);
        return runtimeException;
    }
}
