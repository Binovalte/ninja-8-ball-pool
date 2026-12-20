package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ninja.engine.o0o0000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2875o0o0000o {

    @InterfaceC1485da
    public final Rect OooO00o;
    public final ColorStateList OooO0O0;
    public final ColorStateList OooO0OO;
    public final ColorStateList OooO0Oo;
    public final C0668Iq OooO0o;
    public final int OooO0o0;

    public C2875o0o0000o(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, C0668Iq c0668Iq, @InterfaceC1485da Rect rect) {
        C1827ih.OooO(rect.left);
        C1827ih.OooO(rect.top);
        C1827ih.OooO(rect.right);
        C1827ih.OooO(rect.bottom);
        this.OooO00o = rect;
        this.OooO0O0 = colorStateList2;
        this.OooO0OO = colorStateList;
        this.OooO0Oo = colorStateList3;
        this.OooO0o0 = i;
        this.OooO0o = c0668Iq;
    }

    @InterfaceC1485da
    public static C2875o0o0000o OooO00o(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
        C1827ih.OooO0O0(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C1293ak.OooOOOO.oOO0ooO0);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0ooOO, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0ooo0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0ooOo, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0ooo, 0));
        ColorStateList colorStateListOooO00o = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOO0oooO);
        ColorStateList colorStateListOooO00o2 = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOOOoO);
        ColorStateList colorStateListOooO00o3 = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOOO000);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOOO000o, 0);
        C0668Iq c0668IqOooOOO0 = C0668Iq.OooO0O0(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO0oooo, 0), typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO, 0)).OooOOO0();
        typedArrayObtainStyledAttributes.recycle();
        return new C2875o0o0000o(colorStateListOooO00o, colorStateListOooO00o2, colorStateListOooO00o3, dimensionPixelSize, c0668IqOooOOO0, rect);
    }

    public int OooO0O0() {
        return this.OooO00o.bottom;
    }

    public int OooO0OO() {
        return this.OooO00o.left;
    }

    public int OooO0Oo() {
        return this.OooO00o.right;
    }

    public void OooO0o(@InterfaceC1485da TextView textView) {
        OooO0oO(textView, null, null);
    }

    public int OooO0o0() {
        return this.OooO00o.top;
    }

    public void OooO0oO(@InterfaceC1485da TextView textView, @InterfaceC0711Ka ColorStateList colorStateList, @InterfaceC0711Ka ColorStateList colorStateList2) {
        C1851j5 c1851j5 = new C1851j5();
        C1851j5 c1851j6 = new C1851j5();
        c1851j5.setShapeAppearanceModel(this.OooO0o);
        c1851j6.setShapeAppearanceModel(this.OooO0o);
        if (colorStateList == null) {
            colorStateList = this.OooO0OO;
        }
        c1851j5.o00o0O(colorStateList);
        c1851j5.o000000o(this.OooO0o0, this.OooO0Oo);
        if (colorStateList2 == null) {
            colorStateList2 = this.OooO0O0;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.OooO0O0.withAlpha(30), c1851j5, c1851j6);
        Rect rect = this.OooO00o;
        C1864jG.o000OoOo(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
