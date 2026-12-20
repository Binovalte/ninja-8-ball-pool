package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.yg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5551yg {

    @InterfaceC1993ka
    public final ArrayList<InterfaceC5485xg> OooO00o = new ArrayList<>();

    public final void OooO00o(@InterfaceC1993ka InterfaceC5485xg interfaceC5485xg) {
        C4897ooooo0.OooOOOo(interfaceC5485xg, "listener");
        this.OooO00o.add(interfaceC5485xg);
    }

    public final void OooO0O0() {
        for (int iOooo0O0 = C3114o0oooOoO.Oooo0O0(this.OooO00o); -1 < iOooo0O0; iOooo0O0--) {
            this.OooO00o.get(iOooo0O0).OooO00o();
        }
    }

    public final void OooO0OO(@InterfaceC1993ka InterfaceC5485xg interfaceC5485xg) {
        C4897ooooo0.OooOOOo(interfaceC5485xg, "listener");
        this.OooO00o.remove(interfaceC5485xg);
    }
}
