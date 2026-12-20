package com.ninja.engine;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class IG {
    public final View OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o0;
    public boolean OooO0o = true;
    public boolean OooO0oO = true;

    public IG(View view) {
        this.OooO00o = view;
    }

    public void OooO(boolean z) {
        this.OooO0oO = z;
    }

    public void OooO00o() {
        View view = this.OooO00o;
        C1864jG.o0000oOO(view, this.OooO0Oo - (view.getTop() - this.OooO0O0));
        View view2 = this.OooO00o;
        C1864jG.o0000oO0(view2, this.OooO0o0 - (view2.getLeft() - this.OooO0OO));
    }

    public int OooO0O0() {
        return this.OooO0OO;
    }

    public int OooO0OO() {
        return this.OooO0O0;
    }

    public int OooO0Oo() {
        return this.OooO0o0;
    }

    public boolean OooO0o() {
        return this.OooO0oO;
    }

    public int OooO0o0() {
        return this.OooO0Oo;
    }

    public boolean OooO0oO() {
        return this.OooO0o;
    }

    public void OooO0oo() {
        this.OooO0O0 = this.OooO00o.getTop();
        this.OooO0OO = this.OooO00o.getLeft();
    }

    public boolean OooOO0(int i) {
        if (!this.OooO0oO || this.OooO0o0 == i) {
            return false;
        }
        this.OooO0o0 = i;
        OooO00o();
        return true;
    }

    public boolean OooOO0O(int i) {
        if (!this.OooO0o || this.OooO0Oo == i) {
            return false;
        }
        this.OooO0Oo = i;
        OooO00o();
        return true;
    }

    public void OooOO0o(boolean z) {
        this.OooO0o = z;
    }
}
