package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;

/* JADX INFO: renamed from: com.ninja.engine.i5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1795i5 {
    public static final float OooO00o = 1.3f;
    public static final float OooO0O0 = 2.0f;

    public static int OooO(@InterfaceC1485da Context context, @InterfaceC5439ww int i, int i2) {
        if (i == 0) {
            return i2;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C1293ak.OooOOOO.oo00oo);
        TypedValue typedValue = new TypedValue();
        boolean value = typedArrayObtainStyledAttributes.getValue(C1293ak.OooOOOO.oo00ooO0, typedValue);
        typedArrayObtainStyledAttributes.recycle();
        if (value) {
            return OooO0OO(typedValue) == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return i2;
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i) {
        int resourceId;
        ColorStateList colorStateListOooO00o;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListOooO00o = C2503o00o0o0O.OooO00o(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListOooO00o;
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da Sz sz, @InterfaceC5575yw int i) {
        int iOooOo0;
        ColorStateList colorStateListOooO00o;
        return (!sz.OooOoo(i) || (iOooOo0 = sz.OooOo0(i, 0)) == 0 || (colorStateListOooO00o = C2503o00o0o0O.OooO00o(context, iOooOo0)) == null) ? sz.OooO0Oo(i) : colorStateListOooO00o;
    }

    public static int OooO0OO(TypedValue typedValue) {
        return Build.VERSION.SDK_INT >= 22 ? typedValue.getComplexUnit() : typedValue.data & 15;
    }

    public static int OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static float OooO0o(@InterfaceC1485da Context context) {
        return context.getResources().getConfiguration().fontScale;
    }

    @InterfaceC0711Ka
    public static Drawable OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i) {
        int resourceId;
        Drawable drawableOooO0O0;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawableOooO0O0 = C2503o00o0o0O.OooO0O0(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawableOooO0O0;
    }

    @InterfaceC5575yw
    public static int OooO0oO(@InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, @InterfaceC5575yw int i2) {
        return typedArray.hasValue(i) ? i : i2;
    }

    @InterfaceC0711Ka
    public static C4991py OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new C4991py(context, resourceId);
    }

    public static boolean OooOO0(@InterfaceC1485da Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean OooOO0O(@InterfaceC1485da Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
