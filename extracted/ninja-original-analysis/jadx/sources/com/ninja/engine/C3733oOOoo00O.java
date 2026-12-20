package com.ninja.engine;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOOoo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3733oOOoo00O extends Ex {
    public static float OooO0o(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        return (float) Math.sin((((double) f) * 3.141592653589793d) / 2.0d);
    }

    public static float OooO0o0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        return (float) (1.0d - Math.cos((((double) f) * 3.141592653589793d) / 2.0d));
    }

    @Override // com.ninja.engine.Ex
    public void OooO0Oo(Gx gx, View view, View view2, float f, @InterfaceC1485da Drawable drawable) {
        float fOooO0o;
        float fOooO0o0;
        RectF rectFOooO00o = Ex.OooO00o(gx, view);
        RectF rectFOooO00o2 = Ex.OooO00o(gx, view2);
        if (rectFOooO00o.left < rectFOooO00o2.left) {
            fOooO0o = OooO0o0(f);
            fOooO0o0 = OooO0o(f);
        } else {
            fOooO0o = OooO0o(f);
            fOooO0o0 = OooO0o0(f);
        }
        drawable.setBounds(C2399o00O0oOo.OooO0OO((int) rectFOooO00o.left, (int) rectFOooO00o2.left, fOooO0o), drawable.getBounds().top, C2399o00O0oOo.OooO0OO((int) rectFOooO00o.right, (int) rectFOooO00o2.right, fOooO0o0), drawable.getBounds().bottom);
    }
}
