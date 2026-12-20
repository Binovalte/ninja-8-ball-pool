package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0OO0OoO {

    @InterfaceC5553yi
    public int OooO00o;

    @InterfaceC5553yi
    public int OooO0O0;

    @InterfaceC1485da
    public int[] OooO0OO = new int[0];

    @InterfaceC3158oO0000O
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;

    @InterfaceC5553yi
    public int OooO0oO;

    public o0OO0OoO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oOo00O);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.o00o00, i, i2, new int[0]);
        this.OooO00o = C1795i5.OooO0Oo(context, typedArrayOooOO0O, C1293ak.OooOOOO.o00o0O0O, dimensionPixelSize);
        this.OooO0O0 = Math.min(C1795i5.OooO0Oo(context, typedArrayOooOO0O, C1293ak.OooOOOO.o00o0O0, 0), this.OooO00o / 2);
        this.OooO0o0 = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o00o00oo, 0);
        this.OooO0o = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o00o00Oo, 0);
        this.OooO0oO = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o00o00o, 0);
        OooO0OO(context, typedArrayOooOO0O);
        OooO0Oo(context, typedArrayOooOO0O);
        typedArrayOooOO0O.recycle();
    }

    public boolean OooO00o() {
        return this.OooO0o != 0;
    }

    public boolean OooO0O0() {
        return this.OooO0o0 != 0;
    }

    public final void OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da TypedArray typedArray) {
        if (!typedArray.hasValue(C1293ak.OooOOOO.o00o00o0)) {
            this.OooO0OO = new int[]{H1.OooO0O0(context, C1293ak.OooO0OO.o00Oo0O, -1)};
            return;
        }
        if (typedArray.peekValue(C1293ak.OooOOOO.o00o00o0).type != 1) {
            this.OooO0OO = new int[]{typedArray.getColor(C1293ak.OooOOOO.o00o00o0, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(C1293ak.OooOOOO.o00o00o0, -1));
        this.OooO0OO = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    public final void OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da TypedArray typedArray) {
        int iOooO00o;
        if (typedArray.hasValue(C1293ak.OooOOOO.o00o0O00)) {
            iOooO00o = typedArray.getColor(C1293ak.OooOOOO.o00o0O00, -1);
        } else {
            this.OooO0Oo = this.OooO0OO[0];
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes.recycle();
            iOooO00o = H1.OooO00o(this.OooO0Oo, (int) (f * 255.0f));
        }
        this.OooO0Oo = iOooO00o;
    }

    @InterfaceC2877o0o000O0
    public void OooO0o0() {
        if (this.OooO0oO < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
