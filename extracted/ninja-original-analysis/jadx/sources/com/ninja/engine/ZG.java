package com.ninja.engine;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ZG {
    public float OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o0;

    public void OooO00o(View view) {
        this.OooO0O0 = view.getLeft();
        this.OooO0OO = view.getTop();
        this.OooO0Oo = view.getRight();
        this.OooO0o0 = view.getBottom();
        this.OooO00o = view.getRotation();
    }

    public int OooO0O0() {
        return this.OooO0o0 - this.OooO0OO;
    }

    public int OooO0OO() {
        return this.OooO0Oo - this.OooO0O0;
    }
}
