package com.ninja.engine;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class Ex {

    @InterfaceC3525oOO0oO00(unit = 0)
    public static final int OooO00o = 24;

    public static RectF OooO00o(Gx gx, @InterfaceC0711Ka View view) {
        if (view == null) {
            return new RectF();
        }
        return (gx.Oooo00o() || !(view instanceof Gx.OooOOO)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : OooO0O0((Gx.OooOOO) view, 24);
    }

    public static RectF OooO0O0(@InterfaceC1485da Gx.OooOOO oooOOO, @InterfaceC3525oOO0oO00(unit = 0) int i) {
        int contentWidth = oooOOO.getContentWidth();
        int contentHeight = oooOOO.getContentHeight();
        int iOooO = (int) C5013qH.OooO(oooOOO.getContext(), i);
        if (contentWidth < iOooO) {
            contentWidth = iOooO;
        }
        int left = (oooOOO.getLeft() + oooOOO.getRight()) / 2;
        int top = (oooOOO.getTop() + oooOOO.getBottom()) / 2;
        int i2 = contentWidth / 2;
        return new RectF(left - i2, top - (contentHeight / 2), i2 + left, top + (left / 2));
    }

    public void OooO0OO(Gx gx, View view, @InterfaceC1485da Drawable drawable) {
        RectF rectFOooO00o = OooO00o(gx, view);
        drawable.setBounds((int) rectFOooO00o.left, drawable.getBounds().top, (int) rectFOooO00o.right, drawable.getBounds().bottom);
    }

    public void OooO0Oo(Gx gx, View view, View view2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC1485da Drawable drawable) {
        RectF rectFOooO00o = OooO00o(gx, view);
        RectF rectFOooO00o2 = OooO00o(gx, view2);
        drawable.setBounds(C2399o00O0oOo.OooO0OO((int) rectFOooO00o.left, (int) rectFOooO00o2.left, f), drawable.getBounds().top, C2399o00O0oOo.OooO0OO((int) rectFOooO00o.right, (int) rectFOooO00o2.right, f), drawable.getBounds().bottom);
    }
}
