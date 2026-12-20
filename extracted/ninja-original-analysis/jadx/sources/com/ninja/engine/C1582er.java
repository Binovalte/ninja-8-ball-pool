package com.ninja.engine;

import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.er, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1582er extends AbstractC1506dr {
    @Override // com.ninja.engine.AbstractC1506dr
    public void OooO0O0(@InterfaceC1485da View view) {
        if (this.OooO0OO == null || this.OooO0Oo.isEmpty() || !OooOO0()) {
            return;
        }
        view.invalidate();
    }

    @Override // com.ninja.engine.AbstractC1506dr
    public boolean OooOO0() {
        return true;
    }
}
