package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class M1 {
    @InterfaceC1485da
    public static Rect OooO00o(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, int i2) {
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, null, C1293ak.OooOOOO.ooooO0oo, i, i2, new int[0]);
        int dimensionPixelSize = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOO00oo, context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oOoo00));
        int dimensionPixelSize2 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOO00ooO, context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo0OOo));
        int dimensionPixelSize3 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOO00oOo, context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oOo0o0));
        int dimensionPixelSize4 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOO00oOO, context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo0OOO));
        typedArrayOooOO0O.recycle();
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
    }

    @InterfaceC1485da
    public static InsetDrawable OooO0O0(@InterfaceC0711Ka Drawable drawable, @InterfaceC1485da Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
