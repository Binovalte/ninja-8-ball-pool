package com.ninja.engine;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3918oOoo0O0O extends Ex {
    public static final float OooO0O0 = 0.5f;

    @Override // com.ninja.engine.Ex
    public void OooO0Oo(Gx gx, View view, View view2, float f, @InterfaceC1485da Drawable drawable) {
        if (f >= 0.5f) {
            view = view2;
        }
        RectF rectFOooO00o = Ex.OooO00o(gx, view);
        float fOooO0O0 = f < 0.5f ? C2399o00O0oOo.OooO0O0(1.0f, 0.0f, 0.0f, 0.5f, f) : C2399o00O0oOo.OooO0O0(0.0f, 1.0f, 0.5f, 1.0f, f);
        drawable.setBounds((int) rectFOooO00o.left, drawable.getBounds().top, (int) rectFOooO00o.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (fOooO0O0 * 255.0f));
    }
}
