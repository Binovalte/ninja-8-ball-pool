package com.ninja.engine;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.ninja.engine.oOoOo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3870oOoOo000 {

    @InterfaceC1485da
    public final View OooO00o;
    public boolean OooO0O0 = false;

    @InterfaceC4558ooOOOoO
    public int OooO0OO = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C3870oOoOo000(InterfaceC3866oOoOOooo interfaceC3866oOoOOooo) {
        this.OooO00o = (View) interfaceC3866oOoOOooo;
    }

    public final void OooO00o() {
        ViewParent parent = this.OooO00o.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).OooOO0O(this.OooO00o);
        }
    }

    @InterfaceC4558ooOOOoO
    public int OooO0O0() {
        return this.OooO0OO;
    }

    public boolean OooO0OO() {
        return this.OooO0O0;
    }

    public void OooO0Oo(@InterfaceC1485da Bundle bundle) {
        this.OooO0O0 = bundle.getBoolean("expanded", false);
        this.OooO0OO = bundle.getInt("expandedComponentIdHint", 0);
        if (this.OooO0O0) {
            OooO00o();
        }
    }

    public boolean OooO0o(boolean z) {
        if (this.OooO0O0 == z) {
            return false;
        }
        this.OooO0O0 = z;
        OooO00o();
        return true;
    }

    @InterfaceC1485da
    public Bundle OooO0o0() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.OooO0O0);
        bundle.putInt("expandedComponentIdHint", this.OooO0OO);
        return bundle;
    }

    public void OooO0oO(@InterfaceC4558ooOOOoO int i) {
        this.OooO0OO = i;
    }
}
