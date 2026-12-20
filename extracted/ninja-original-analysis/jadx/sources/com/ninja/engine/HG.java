package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class HG<V extends View> extends CoordinatorLayout.OooO0OO<V> {
    public IG OooOOoo;
    public int OooOo0;
    public int OooOo00;

    public HG() {
        this.OooOo00 = 0;
        this.OooOo0 = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i) {
        OoooO0(coordinatorLayout, v, i);
        if (this.OooOOoo == null) {
            this.OooOOoo = new IG(v);
        }
        this.OooOOoo.OooO0oo();
        this.OooOOoo.OooO00o();
        int i2 = this.OooOo00;
        if (i2 != 0) {
            this.OooOOoo.OooOO0O(i2);
            this.OooOo00 = 0;
        }
        int i3 = this.OooOo0;
        if (i3 == 0) {
            return true;
        }
        this.OooOOoo.OooOO0(i3);
        this.OooOo0 = 0;
        return true;
    }

    public boolean Oooo() {
        IG ig = this.OooOOoo;
        return ig != null && ig.OooO0o();
    }

    public int Oooo0oO() {
        IG ig = this.OooOOoo;
        if (ig != null) {
            return ig.OooO0Oo();
        }
        return 0;
    }

    public int Oooo0oo() {
        IG ig = this.OooOOoo;
        if (ig != null) {
            return ig.OooO0o0();
        }
        return 0;
    }

    public boolean OoooO(int i) {
        IG ig = this.OooOOoo;
        if (ig != null) {
            return ig.OooOO0(i);
        }
        this.OooOo0 = i;
        return false;
    }

    public void OoooO0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i) {
        coordinatorLayout.Oooo0oO(v, i);
    }

    public boolean OoooO00() {
        IG ig = this.OooOOoo;
        return ig != null && ig.OooO0oO();
    }

    public void OoooO0O(boolean z) {
        IG ig = this.OooOOoo;
        if (ig != null) {
            ig.OooO(z);
        }
    }

    public boolean OoooOO0(int i) {
        IG ig = this.OooOOoo;
        if (ig != null) {
            return ig.OooOO0O(i);
        }
        this.OooOo00 = i;
        return false;
    }

    public void o000oOoO(boolean z) {
        IG ig = this.OooOOoo;
        if (ig != null) {
            ig.OooOO0o(z);
        }
    }

    public HG(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo00 = 0;
        this.OooOo0 = 0;
    }
}
