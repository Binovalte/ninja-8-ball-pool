package com.ninja.engine;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.oo0o000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4301oo0o000O {
    @InterfaceC0711Ka
    public static InterfaceC4293oo0Oooo OooO00o(@InterfaceC1485da View view, @InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka Matrix matrix) {
        return Build.VERSION.SDK_INT == 28 ? C4300oo0o0000.OooO0O0(view, viewGroup, matrix) : C4299oo0o000.OooO0O0(view, viewGroup, matrix);
    }

    public static void OooO0O0(View view) {
        if (Build.VERSION.SDK_INT == 28) {
            C4300oo0o0000.OooO0o(view);
        } else {
            C4299oo0o000.OooO0o(view);
        }
    }
}
