package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3048o0oo0OOo extends o0OO0OoO {

    @InterfaceC5553yi
    public int OooO;

    @InterfaceC5553yi
    public int OooO0oo;
    public int OooOO0;

    public C3048o0oo0OOo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o00O0O0O);
    }

    public int OooO0o() {
        int i = this.OooO0oO;
        if (i == 0) {
            return 0;
        }
        return (int) Math.round(360.0d / ((((double) ((this.OooO0oo - (this.OooO * 2)) - this.OooO00o)) * 3.141592653589793d) / ((double) (i + this.OooO0O0))));
    }

    public C3048o0oo0OOo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i) {
        this(context, attributeSet, i, com.google.android.material.progressindicator.OooO0O0.OoooO0);
    }

    public C3048o0oo0OOo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oOOoOo);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0o0OoOO);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.o0O0Ooo0, i, i2, new int[0]);
        this.OooO0oo = Math.max(C1795i5.OooO0Oo(context, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0o000, dimensionPixelSize), this.OooO00o * 2);
        this.OooO = C1795i5.OooO0Oo(context, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0OooO, dimensionPixelSize2);
        this.OooOO0 = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o0O0Ooo, 0);
        typedArrayOooOO0O.recycle();
        OooO0o0();
    }
}
