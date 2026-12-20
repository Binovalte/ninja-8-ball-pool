package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class O00ooo0O extends AbstractC5434wr {
    public final SideSheetBehavior<? extends View> OooO00o;

    public O00ooo0O(@InterfaceC1485da SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.OooO00o = sideSheetBehavior;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO(@InterfaceC1485da CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO00o(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public float OooO0O0(int i) {
        float fOooO0o0 = OooO0o0();
        return (i - fOooO0o0) / (OooO0Oo() - fOooO0o0);
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0OO(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0Oo() {
        return Math.max(0, this.OooO00o.o0ooOoO() + this.OooO00o.o00oO0O());
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0o() {
        return this.OooO00o.o00oO0O();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0o0() {
        return (-this.OooO00o.o00O0O()) - this.OooO00o.o00oO0O();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0oO() {
        return -this.OooO00o.o00O0O();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public <V extends View> int OooO0oo(@InterfaceC1485da V v) {
        return v.getRight() + this.OooO00o.o00oO0O();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooOO0() {
        return 1;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public boolean OooOO0O(float f) {
        return f > 0.0f;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public boolean OooOO0o(@InterfaceC1485da View view) {
        return view.getRight() < (OooO0Oo() - OooO0o0()) / 2;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public boolean OooOOO(@InterfaceC1485da View view, float f) {
        return Math.abs(((float) view.getLeft()) + (f * this.OooO00o.oo000o())) > this.OooO00o.o00oO0o();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public boolean OooOOO0(float f, float f2) {
        return C5629zr.OooO00o(f, f2) && Math.abs(f) > ((float) this.OooO00o.o0Oo0oo());
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public void OooOOOO(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.leftMargin = i;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public void OooOOOo(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        if (i <= this.OooO00o.o0OOO0o()) {
            marginLayoutParams.leftMargin = i2;
        }
    }
}
