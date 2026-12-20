package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: renamed from: com.ninja.engine.g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1659g5 extends C2499o00o0OoO {
    public boolean OooOo;

    @InterfaceC0711Ka
    public ColorStateList OooOo0o;
    public static final int OooOoO0 = C1293ak.OooOOO.oO0Ooo;
    public static final int[][] OooOoO = {new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    public C1659g5(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.OooOo0o == null) {
            int iOooO0Oo = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OO0O);
            int iOooO0Oo2 = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OOOoO);
            int iOooO0Oo3 = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OoOO);
            int[][] iArr = OooOoO;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = H1.OooOo00(iOooO0Oo3, iOooO0Oo, 1.0f);
            iArr2[1] = H1.OooOo00(iOooO0Oo3, iOooO0Oo2, 0.54f);
            iArr2[2] = H1.OooOo00(iOooO0Oo3, iOooO0Oo2, 0.38f);
            iArr2[3] = H1.OooOo00(iOooO0Oo3, iOooO0Oo2, 0.38f);
            this.OooOo0o = new ColorStateList(iArr, iArr2);
        }
        return this.OooOo0o;
    }

    public boolean OooO00o() {
        return this.OooOo;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.OooOo && C3220oO00o000.OooO0O0(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.OooOo = z;
        C3220oO00o000.OooO0Oo(this, z ? getMaterialThemeColorsTintList() : null);
    }

    public C1659g5(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.oO0Ooooo);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1659g5(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = OooOoO0;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oOOOO0O0, i, i2, new int[0]);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOOOO0O)) {
            C3220oO00o000.OooO0Oo(this, C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oOOOO0O));
        }
        this.OooOo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOOOO0Oo, false);
        typedArrayOooOO0O.recycle();
    }
}
