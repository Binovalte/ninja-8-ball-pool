package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: renamed from: com.ninja.engine.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5063r5 extends C2515o00oO000 {
    public C5063r5(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static boolean OooO(Context context) {
        return C2086m1.OooO0O0(context, C1293ak.OooO0OO.oO0OO0Oo, true);
    }

    public static int OooOO0(@InterfaceC1485da Resources.Theme theme, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oOOOOoo0, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOOOOoo, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int OooOO0o(@InterfaceC1485da Context context, @InterfaceC1485da TypedArray typedArray, @InterfaceC1485da @InterfaceC5575yw int... iArr) {
        int iOooO0Oo = -1;
        for (int i = 0; i < iArr.length && iOooO0Oo < 0; i++) {
            iOooO0Oo = C1795i5.OooO0Oo(context, typedArray, iArr[i], -1);
        }
        return iOooO0Oo;
    }

    public static boolean OooOOO0(@InterfaceC1485da Context context, @InterfaceC1485da Resources.Theme theme, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oOOOOoo0, i, i2);
        int iOooOO0o = OooOO0o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOOOOooO, C1293ak.OooOOOO.oOOOOooo);
        typedArrayObtainStyledAttributes.recycle();
        return iOooOO0o != -1;
    }

    public final void OooO0oo(@InterfaceC1485da Resources.Theme theme, int i) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i, C1293ak.OooOOOO.oOOOOo);
        int iOooOO0o = OooOO0o(getContext(), typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOOOOoO, C1293ak.OooOOOO.oOOOOoOO);
        typedArrayObtainStyledAttributes.recycle();
        if (iOooOO0o >= 0) {
            setLineHeight(iOooOO0o);
        }
    }

    public final void OooOO0O(@InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        int iOooOO0;
        Context context = getContext();
        if (OooO(context)) {
            Resources.Theme theme = context.getTheme();
            if (OooOOO0(context, theme, attributeSet, i, i2) || (iOooOO0 = OooOO0(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            OooO0oo(theme, iOooOO0);
        }
    }

    @Override // com.ninja.engine.C2515o00oO000, android.widget.TextView
    public void setTextAppearance(@InterfaceC1485da Context context, int i) {
        super.setTextAppearance(context, i);
        if (OooO(context)) {
            OooO0oo(context.getTheme(), i);
        }
    }

    public C5063r5(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    public C5063r5(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(C5144s5.OooO0OO(context, attributeSet, i, 0), attributeSet, i);
        OooOO0O(attributeSet, i, 0);
    }

    @Deprecated
    public C5063r5(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        OooOO0O(attributeSet, i, i2);
    }
}
