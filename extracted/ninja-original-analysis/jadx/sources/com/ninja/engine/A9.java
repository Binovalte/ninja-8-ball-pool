package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class A9 {
    public int OooO00o;
    public int OooO0O0;

    public A9(@InterfaceC1485da ViewGroup viewGroup) {
    }

    public int OooO00o() {
        return this.OooO00o | this.OooO0O0;
    }

    public void OooO0O0(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i) {
        OooO0OO(view, view2, i, 0);
    }

    public void OooO0OO(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        if (i2 == 1) {
            this.OooO0O0 = i;
        } else {
            this.OooO00o = i;
        }
    }

    public void OooO0Oo(@InterfaceC1485da View view) {
        OooO0o0(view, 0);
    }

    public void OooO0o0(@InterfaceC1485da View view, int i) {
        if (i == 1) {
            this.OooO0O0 = 0;
        } else {
            this.OooO00o = 0;
        }
    }
}
