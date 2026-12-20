package com.ninja.engine;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.zo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5626zo {
    public Context OooO00o;
    public int OooO0O0;
    public ViewGroup OooO0OO;
    public View OooO0Oo;
    public Runnable OooO0o;
    public Runnable OooO0o0;

    public C5626zo(@InterfaceC1485da ViewGroup viewGroup) {
        this.OooO0O0 = -1;
        this.OooO0OO = viewGroup;
    }

    @InterfaceC0711Ka
    public static C5626zo OooO0OO(@InterfaceC1485da ViewGroup viewGroup) {
        return (C5626zo) viewGroup.getTag(C0749Lj.OooO00o.OooO0oO);
    }

    @InterfaceC1485da
    public static C5626zo OooO0Oo(@InterfaceC1485da ViewGroup viewGroup, @O00O00OO int i, @InterfaceC1485da Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(C0749Lj.OooO00o.OooOO0o);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(C0749Lj.OooO00o.OooOO0o, sparseArray);
        }
        C5626zo c5626zo = (C5626zo) sparseArray.get(i);
        if (c5626zo != null) {
            return c5626zo;
        }
        C5626zo c5626zo2 = new C5626zo(viewGroup, i, context);
        sparseArray.put(i, c5626zo2);
        return c5626zo2;
    }

    public static void OooO0oO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka C5626zo c5626zo) {
        viewGroup.setTag(C0749Lj.OooO00o.OooO0oO, c5626zo);
    }

    public void OooO(@InterfaceC0711Ka Runnable runnable) {
        this.OooO0o = runnable;
    }

    public void OooO00o() {
        if (this.OooO0O0 > 0 || this.OooO0Oo != null) {
            OooO0o0().removeAllViews();
            if (this.OooO0O0 > 0) {
                LayoutInflater.from(this.OooO00o).inflate(this.OooO0O0, this.OooO0OO);
            } else {
                this.OooO0OO.addView(this.OooO0Oo);
            }
        }
        Runnable runnable = this.OooO0o0;
        if (runnable != null) {
            runnable.run();
        }
        OooO0oO(this.OooO0OO, this);
    }

    public void OooO0O0() {
        Runnable runnable;
        if (OooO0OO(this.OooO0OO) != this || (runnable = this.OooO0o) == null) {
            return;
        }
        runnable.run();
    }

    public boolean OooO0o() {
        return this.OooO0O0 > 0;
    }

    @InterfaceC1485da
    public ViewGroup OooO0o0() {
        return this.OooO0OO;
    }

    public void OooO0oo(@InterfaceC0711Ka Runnable runnable) {
        this.OooO0o0 = runnable;
    }

    public C5626zo(ViewGroup viewGroup, int i, Context context) {
        this.OooO00o = context;
        this.OooO0OO = viewGroup;
        this.OooO0O0 = i;
    }

    public C5626zo(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view) {
        this.OooO0O0 = -1;
        this.OooO0OO = viewGroup;
        this.OooO0Oo = view;
    }
}
