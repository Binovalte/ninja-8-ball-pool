package com.ninja.engine;

import android.annotation.TargetApi;
import android.os.Parcelable;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ZF<V extends View> extends CoordinatorLayout.OooO0OO<V> {
    public int OooOOoo = 0;
    public int OooOo00 = 0;
    public int OooOo0 = 0;
    public int OooOo0O = 0;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public C2109mJ OooOOO(CoordinatorLayout coordinatorLayout, V v, C2109mJ c2109mJ) {
        return super.OooOOO(coordinatorLayout, v, c2109mJ);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOo(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        int i3;
        super.OooOo(coordinatorLayout, v, view, i, i2, iArr);
        if (i2 <= 0 || this.OooOo00 >= 0) {
            if (i2 < 0 && this.OooOo00 > 0) {
                this.OooOo00 = 0;
                i3 = -1;
            }
            this.OooOo00 += i2;
            Oooo();
        }
        this.OooOo00 = 0;
        i3 = 1;
        this.OooOo0O = i3;
        this.OooOo00 += i2;
        Oooo();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo0O(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2, boolean z) {
        super.OooOo0O(coordinatorLayout, v, view, f, f2, z);
        this.OooOo0O = f2 > 0.0f ? 1 : -1;
        return OoooO00();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo0o(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        return super.OooOo0o(coordinatorLayout, v, view, f, f2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOoO(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        int i5;
        super.OooOoO(coordinatorLayout, v, view, i, i2, i3, i4);
        if (i4 <= 0 || this.OooOOoo >= 0) {
            if (i4 < 0 && this.OooOOoo > 0) {
                this.OooOOoo = 0;
                i5 = -1;
            }
            this.OooOOoo += i4;
            OoooO0();
        }
        this.OooOOoo = 0;
        i5 = 1;
        this.OooOo0 = i5;
        this.OooOOoo += i4;
        OoooO0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOoo(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        super.OooOoo(coordinatorLayout, v, view, view2, i);
    }

    public abstract void Oooo();

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public Parcelable Oooo00O(CoordinatorLayout coordinatorLayout, V v) {
        return super.Oooo00O(coordinatorLayout, v);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    @TargetApi(21)
    public boolean Oooo00o(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        return (i & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void Oooo0O0(CoordinatorLayout coordinatorLayout, V v, View view) {
        super.Oooo0O0(coordinatorLayout, v, view);
    }

    public int Oooo0oO() {
        return this.OooOo0;
    }

    public int Oooo0oo() {
        return this.OooOo0O;
    }

    public abstract void OoooO0();

    public abstract boolean OoooO00();
}
