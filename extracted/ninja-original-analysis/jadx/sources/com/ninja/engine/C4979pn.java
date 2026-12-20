package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: renamed from: com.ninja.engine.pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4979pn extends AbstractC5434wr {
    public final SideSheetBehavior<? extends View> OooO00o;

    public C4979pn(@InterfaceC1485da SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.OooO00o = sideSheetBehavior;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO(@InterfaceC1485da CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO00o(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public float OooO0O0(int i) {
        float fOooO0o0 = OooO0o0();
        return (fOooO0o0 - i) / (fOooO0o0 - OooO0Oo());
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0OO(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0Oo() {
        return Math.max(0, (OooO0o0() - this.OooO00o.o00O0O()) - this.OooO00o.o00oO0O());
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0o() {
        return this.OooO00o.o0OOO0o();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0o0() {
        return this.OooO00o.o0OOO0o();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooO0oO() {
        return OooO0Oo();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public <V extends View> int OooO0oo(@InterfaceC1485da V v) {
        return v.getLeft() - this.OooO00o.o00oO0O();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public int OooOO0() {
        return 0;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public boolean OooOO0O(float f) {
        return f < 0.0f;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public boolean OooOO0o(@InterfaceC1485da View view) {
        return view.getLeft() > (OooO0o0() + OooO0Oo()) / 2;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public boolean OooOOO(@InterfaceC1485da View view, float f) {
        return Math.abs(((float) view.getRight()) + (f * this.OooO00o.oo000o())) > this.OooO00o.o00oO0o();
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public boolean OooOOO0(float f, float f2) {
        return C5629zr.OooO00o(f, f2) && Math.abs(f) > ((float) this.OooO00o.o0Oo0oo());
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public void OooOOOO(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.rightMargin = i;
    }

    @Override // com.ninja.engine.AbstractC5434wr
    public void OooOOOo(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        int iO0OOO0o = this.OooO00o.o0OOO0o();
        if (i <= iO0OOO0o) {
            marginLayoutParams.rightMargin = iO0OOO0o - i;
        }
    }
}
