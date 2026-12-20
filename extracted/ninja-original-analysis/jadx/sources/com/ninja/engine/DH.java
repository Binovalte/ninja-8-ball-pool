package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(23)
public class DH extends BH {
    public static boolean OooOOO0 = true;

    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(View view, int i) {
            view.setTransitionVisibility(i);
        }
    }

    @Override // com.ninja.engine.C5343vH
    @SuppressLint({"NewApi"})
    public void OooO0oo(@InterfaceC1485da View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.OooO0oo(view, i);
        } else if (OooOOO0) {
            try {
                OooO00o.OooO00o(view, i);
            } catch (NoSuchMethodError unused) {
                OooOOO0 = false;
            }
        }
    }
}
