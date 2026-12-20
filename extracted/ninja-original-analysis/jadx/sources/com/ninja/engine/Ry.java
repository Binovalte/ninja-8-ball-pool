package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class Ry {
    public static final String OooO0O0 = "Theme.AppCompat";
    public static final String OooO0Oo = "Theme.MaterialComponents";
    public static final int[] OooO00o = {C1293ak.OooO0OO.o00Oo0O};
    public static final int[] OooO0OO = {C1293ak.OooO0OO.o00Oo};

    public static boolean OooO(@InterfaceC1485da Context context) {
        return OooOO0(context, OooO0OO);
    }

    public static void OooO00o(@InterfaceC1485da Context context) {
        OooO0o0(context, OooO00o, OooO0O0);
    }

    public static void OooO0O0(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oo0OoO0o, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oo0OoOOO, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C1293ak.OooO0OO.o0OOo0Oo, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                OooO0OO(context);
            }
        }
        OooO00o(context);
    }

    public static void OooO0OO(@InterfaceC1485da Context context) {
        OooO0o0(context, OooO0OO, OooO0Oo);
    }

    public static void OooO0Oo(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC1485da @InterfaceC5575yw int[] iArr, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2, @InterfaceC5575yw @InterfaceC0711Ka int... iArr2) {
        boolean zOooO0oO;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oo0OoO0o, i, i2);
        if (!typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oo0OoOOo, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zOooO0oO = typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oo0OoOO, -1) != -1;
        } else {
            zOooO0oO = OooO0oO(context, attributeSet, iArr, i, i2, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zOooO0oO) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    public static boolean OooO0o(@InterfaceC1485da Context context) {
        return OooOO0(context, OooO00o);
    }

    public static void OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da int[] iArr, String str) {
        if (OooOO0(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    public static boolean OooO0oO(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC1485da @InterfaceC5575yw int[] iArr, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2, @InterfaceC1485da @InterfaceC5575yw int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        for (int i3 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i3, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    public static boolean OooO0oo(@InterfaceC1485da Context context) {
        return C2086m1.OooO0O0(context, C1293ak.OooO0OO.o0OOo0OO, false);
    }

    public static boolean OooOO0(@InterfaceC1485da Context context, @InterfaceC1485da int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    @InterfaceC1485da
    public static TypedArray OooOO0O(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC1485da @InterfaceC5575yw int[] iArr, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2, @InterfaceC5575yw int... iArr2) {
        OooO0O0(context, attributeSet, i, i2);
        OooO0Oo(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    public static Sz OooOO0o(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC1485da @InterfaceC5575yw int[] iArr, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2, @InterfaceC5575yw int... iArr2) {
        OooO0O0(context, attributeSet, i, i2);
        OooO0Oo(context, attributeSet, iArr, i, i2, iArr2);
        return Sz.Oooo00O(context, attributeSet, iArr, i, i2);
    }
}
