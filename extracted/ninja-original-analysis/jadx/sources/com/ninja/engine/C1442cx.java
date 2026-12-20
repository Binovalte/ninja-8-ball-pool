package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: renamed from: com.ninja.engine.cx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1442cx extends C1311ax {
    public boolean o0OOO0o;

    @InterfaceC1485da
    public final C3734oOOoo00o o0ooOO0;

    @InterfaceC0711Ka
    public ColorStateList o0ooOOo;

    @InterfaceC0711Ka
    public ColorStateList o0ooOoO;
    public static final int o0Oo0oo = C1293ak.OooOOO.oO0OooO;
    public static final int[][] o0OO00O = {new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    public C1442cx(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.o0ooOOo == null) {
            int iOooO0Oo = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OoOO);
            int iOooO0Oo2 = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OO0O);
            float dimension = getResources().getDimension(C1293ak.OooO0o.o0oOooo0);
            if (this.o0ooOO0.OooOO0o()) {
                dimension += C5013qH.OooOOOo(this);
            }
            int iOooO0o0 = this.o0ooOO0.OooO0o0(iOooO0Oo, dimension);
            int[][] iArr = o0OO00O;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = H1.OooOo00(iOooO0Oo, iOooO0Oo2, 1.0f);
            iArr2[1] = iOooO0o0;
            iArr2[2] = H1.OooOo00(iOooO0Oo, iOooO0Oo2, 0.38f);
            iArr2[3] = iOooO0o0;
            this.o0ooOOo = new ColorStateList(iArr, iArr2);
        }
        return this.o0ooOOo;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.o0ooOoO == null) {
            int[][] iArr = o0OO00O;
            int[] iArr2 = new int[iArr.length];
            int iOooO0Oo = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OoOO);
            int iOooO0Oo2 = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OO0O);
            int iOooO0Oo3 = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OOOoO);
            iArr2[0] = H1.OooOo00(iOooO0Oo, iOooO0Oo2, 0.54f);
            iArr2[1] = H1.OooOo00(iOooO0Oo, iOooO0Oo3, 0.32f);
            iArr2[2] = H1.OooOo00(iOooO0Oo, iOooO0Oo2, 0.12f);
            iArr2[3] = H1.OooOo00(iOooO0Oo, iOooO0Oo3, 0.12f);
            this.o0ooOoO = new ColorStateList(iArr, iArr2);
        }
        return this.o0ooOoO;
    }

    public boolean OooOOo() {
        return this.o0OOO0o;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.o0OOO0o && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.o0OOO0o && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        ColorStateList materialThemeColorsTrackTintList;
        this.o0OOO0o = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            materialThemeColorsTrackTintList = getMaterialThemeColorsTrackTintList();
        } else {
            materialThemeColorsTrackTintList = null;
            setThumbTintList(null);
        }
        setTrackTintList(materialThemeColorsTrackTintList);
    }

    public C1442cx(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.oO00oOOo);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1442cx(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = o0Oo0oo;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.o0ooOO0 = new C3734oOOoo00o(context2);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oo00OOOO, i, i2, new int[0]);
        this.o0OOO0o = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oo00OOOo, false);
        typedArrayOooOO0O.recycle();
    }
}
