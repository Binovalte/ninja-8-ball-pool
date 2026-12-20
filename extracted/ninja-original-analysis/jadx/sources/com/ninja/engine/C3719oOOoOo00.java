package com.ninja.engine;

import android.view.View;
import android.view.Window;

/* JADX INFO: renamed from: com.ninja.engine.oOOoOo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(29)
public final class C3719oOOoOo00 implements InterfaceC3721oOOoOo0o {
    @Override // com.ninja.engine.InterfaceC3721oOOoOo0o
    @InterfaceC3578oOOO0o0
    public void OooO00o(@InterfaceC1993ka C1934jx c1934jx, @InterfaceC1993ka C1934jx c1934jx2, @InterfaceC1993ka Window window, @InterfaceC1993ka View view, boolean z, boolean z2) {
        C4897ooooo0.OooOOOo(c1934jx, "statusBarStyle");
        C4897ooooo0.OooOOOo(c1934jx2, "navigationBarStyle");
        C4897ooooo0.OooOOOo(window, "window");
        C4897ooooo0.OooOOOo(view, "view");
        HI.OooO0OO(window, false);
        window.setStatusBarColor(c1934jx.OooO0oo(z));
        window.setNavigationBarColor(c1934jx2.OooO0oo(z2));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(c1934jx2.OooO0o() == 0);
        QJ qj = new QJ(window, view);
        qj.OooO(!z);
        qj.OooO0oo(true ^ z2);
    }
}
