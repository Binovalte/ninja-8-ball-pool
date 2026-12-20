package com.ninja.engine;

import android.os.Handler;

/* JADX INFO: renamed from: com.ninja.engine.ooO00o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4419ooO00o00 {

    /* JADX INFO: renamed from: com.ninja.engine.ooO00o00$OooO00o */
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

    /* JADX INFO: renamed from: com.ninja.engine.ooO00o00$OooO0O0 */
    public static final class OooO0O0 implements Runnable {
        public final /* synthetic */ InterfaceC4236oo0OO00o<C1736hE> OooOOoo;

        public OooO0O0(InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
            this.OooOOoo = interfaceC4236oo0OO00o;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.OooOOoo.OooOO0O();
        }
    }

    @InterfaceC1993ka
    public static final Runnable OooO00o(@InterfaceC1993ka Handler handler, long j, @InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        OooO00o oooO00o = new OooO00o(interfaceC4236oo0OO00o);
        handler.postAtTime(oooO00o, obj, j);
        return oooO00o;
    }

    public static /* synthetic */ Runnable OooO0O0(Handler handler, long j, Object obj, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        OooO00o oooO00o = new OooO00o(interfaceC4236oo0OO00o);
        handler.postAtTime(oooO00o, obj, j);
        return oooO00o;
    }

    @InterfaceC1993ka
    public static final Runnable OooO0OO(@InterfaceC1993ka Handler handler, long j, @InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        OooO0O0 oooO0O0 = new OooO0O0(interfaceC4236oo0OO00o);
        if (obj == null) {
            handler.postDelayed(oooO0O0, j);
        } else {
            C4608ooOo00O0.OooO0Oo(handler, oooO0O0, obj, j);
        }
        return oooO0O0;
    }

    public static /* synthetic */ Runnable OooO0Oo(Handler handler, long j, Object obj, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        OooO0O0 oooO0O0 = new OooO0O0(interfaceC4236oo0OO00o);
        if (obj == null) {
            handler.postDelayed(oooO0O0, j);
        } else {
            C4608ooOo00O0.OooO0Oo(handler, oooO0O0, obj, j);
        }
        return oooO0O0;
    }
}
