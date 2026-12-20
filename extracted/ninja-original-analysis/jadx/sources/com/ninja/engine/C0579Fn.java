package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0579Fn {

    /* JADX INFO: renamed from: com.ninja.engine.Fn$OooO00o */
    public static final class OooO00o implements Runnable {
        public final /* synthetic */ InterfaceC4236oo0OO00o<C1736hE> OooOOoo;

        public OooO00o(InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
            this.OooOOoo = interfaceC4236oo0OO00o;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.OooOOoo.OooOO0O();
        }
    }

    @InterfaceC1993ka
    public static final Runnable OooO00o(@InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        return new OooO00o(interfaceC4236oo0OO00o);
    }
}
