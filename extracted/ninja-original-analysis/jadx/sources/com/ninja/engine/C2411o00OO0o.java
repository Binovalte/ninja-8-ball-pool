package com.ninja.engine;

import android.window.BackEvent;

/* JADX INFO: renamed from: com.ninja.engine.o00OO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(34)
public final class C2411o00OO0o {

    @InterfaceC1993ka
    public static final C2411o00OO0o OooO00o = new C2411o00OO0o();

    @InterfaceC1993ka
    @InterfaceC3578oOOO0o0
    public final BackEvent OooO00o(float f, float f2, float f3, int i) {
        return new BackEvent(f, f2, f3, i);
    }

    @InterfaceC3578oOOO0o0
    public final float OooO0O0(@InterfaceC1993ka BackEvent backEvent) {
        C4897ooooo0.OooOOOo(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    @InterfaceC3578oOOO0o0
    public final int OooO0OO(@InterfaceC1993ka BackEvent backEvent) {
        C4897ooooo0.OooOOOo(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    @InterfaceC3578oOOO0o0
    public final float OooO0Oo(@InterfaceC1993ka BackEvent backEvent) {
        C4897ooooo0.OooOOOo(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    @InterfaceC3578oOOO0o0
    public final float OooO0o0(@InterfaceC1993ka BackEvent backEvent) {
        C4897ooooo0.OooOOOo(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
