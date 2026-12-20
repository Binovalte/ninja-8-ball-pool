package com.ninja.engine;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(22)
public class BH extends C5597zH {
    public static boolean OooOO0o = true;

    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(View view, int i, int i2, int i3, int i4) {
            view.setLeftTopRightBottom(i, i2, i3, i4);
        }
    }

    @Override // com.ninja.engine.C5343vH
    @SuppressLint({"NewApi"})
    public void OooO0o(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        if (OooOO0o) {
            try {
                OooO00o.OooO00o(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                OooOO0o = false;
            }
        }
    }
}
